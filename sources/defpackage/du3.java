package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Dictation.DictationAsr;
public abstract class du3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        w9c w9cVar;
        synchronized (du3.class) {
            if (a == null) {
                String string = kq7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(true);
                ArrayList arrayList = new ArrayList(readInt32);
                for (int i = 0; i < readInt32; i++) {
                    int readInt322 = serializedData.readInt32(true);
                    if (12676885 != readInt322) {
                        int i2 = w9c.a;
                        w9cVar = null;
                    } else {
                        w9cVar = new w9c();
                    }
                    arrayList.add((w9c) TLObject.TLdeserialize("transcriptionModel", w9cVar, (InputSerializedData) serializedData, readInt322, true));
                }
                serializedData.cleanup();
                a = arrayList;
            }
            return a;
        }
    }

    public static boolean b() {
        bx3 n;
        cx3 q = cx3.q(mfe.k());
        int e = a.e();
        if (e == 1) {
            n = q.p();
        } else if (e == 2) {
            n = q.o();
        } else {
            n = q.n();
        }
        if (n != null && n.g) {
            return true;
        }
        return false;
    }

    public static int c(defpackage.w9c r23, java.io.File r24, boolean r25, defpackage.cu3 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.du3.c(w9c, java.io.File, boolean, cu3):int");
    }

    public static boolean d() {
        long j;
        ArrayList a2 = a();
        long currentTimeMillis = System.currentTimeMillis() - kq7.g1().getLong("speech_models_checked", 0L);
        if (a2 != null) {
            if (a2.isEmpty()) {
                j = 3600000;
            } else {
                j = 86400000;
            }
            if (currentTimeMillis <= j) {
                if (!a2.isEmpty() || b != 0) {
                    if ((a41.c + "/" + DictationAsr.N0()).equals(kq7.g1().getString("speech_models_build", null))) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static synchronized CountDownLatch e() {
        synchronized (du3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = mfe.k();
            if (!mfe.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            ?? tLMethod = new TLMethod();
            tLMethod.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(tLMethod, new sg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static w9c f(ArrayList arrayList, String... strArr) {
        if (arrayList == null) {
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        Arrays.sort(strArr2);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w9c w9cVar = (w9c) obj;
            String[] strArr3 = (String[]) w9cVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return w9cVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.remove("speech_doc_" + file.getName()).apply();
    }

    public static boolean h() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = d;
        if (j == 0 || elapsedRealtime - j > 60000) {
            d = elapsedRealtime;
            if (d()) {
                e();
            }
        }
        ArrayList a2 = a();
        if (a2 != null) {
            int size = a2.size();
            int i = 0;
            while (i < size) {
                Object obj = a2.get(i);
                i++;
                if (j((w9c) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(w9c w9cVar, File file) {
        if (w9cVar != null && file.exists()) {
            SharedPreferences g1 = kq7.g1();
            if (g1.getLong("speech_doc_" + file.getName(), 0L) != w9cVar.document.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean j(w9c w9cVar) {
        if (!w9cVar.languages.isEmpty() && !w9cVar.languages.contains("tinylid") && !w9cVar.languages.contains("silero-vad") && !w9cVar.languages.contains("tinypar")) {
            return true;
        }
        return false;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new au3(e, (byte) 0), "DictationModels").start();
        }
    }

    public static void l(ArrayList arrayList) {
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((w9c) obj).serializeToStream(serializedData);
        }
        SharedPreferences.Editor putLong = kq7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis());
        putLong.putString("speech_models_build", a41.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
