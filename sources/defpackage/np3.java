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
public abstract class np3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        y1d y1dVar;
        synchronized (np3.class) {
            if (a == null) {
                String string = gg7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(true);
                ArrayList arrayList = new ArrayList(readInt32);
                for (int i = 0; i < readInt32; i++) {
                    int readInt322 = serializedData.readInt32(true);
                    if (12676885 != readInt322) {
                        int i2 = y1d.a;
                        y1dVar = null;
                    } else {
                        y1dVar = new y1d();
                    }
                    arrayList.add((y1d) TLObject.TLdeserialize("transcriptionModel", y1dVar, (InputSerializedData) serializedData, readInt322, true));
                }
                serializedData.cleanup();
                a = arrayList;
            }
            return a;
        }
    }

    public static boolean b() {
        ks3 n;
        ls3 q = ls3.q(zhf.k());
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

    public static int c(defpackage.y1d r23, java.io.File r24, boolean r25, defpackage.mp3 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np3.c(y1d, java.io.File, boolean, mp3):int");
    }

    public static boolean d() {
        long j;
        ArrayList a2 = a();
        long currentTimeMillis = System.currentTimeMillis() - gg7.g1().getLong("speech_models_checked", 0L);
        if (a2 != null) {
            if (a2.isEmpty()) {
                j = 3600000;
            } else {
                j = 86400000;
            }
            if (currentTimeMillis <= j) {
                if (!a2.isEmpty() || b != 0) {
                    if ((n21.c + "/" + DictationAsr.N0()).equals(gg7.g1().getString("speech_models_build", null))) {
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
        synchronized (np3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = zhf.k();
            if (!zhf.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            ?? tLMethod = new TLMethod();
            tLMethod.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(tLMethod, new hg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static y1d f(ArrayList arrayList, String... strArr) {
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
            y1d y1dVar = (y1d) obj;
            String[] strArr3 = (String[]) y1dVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return y1dVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        SharedPreferences.Editor edit = gg7.g1().edit();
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
                if (j((y1d) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(y1d y1dVar, File file) {
        if (y1dVar != null && file.exists()) {
            SharedPreferences g1 = gg7.g1();
            if (g1.getLong("speech_doc_" + file.getName(), 0L) != y1dVar.document.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean j(y1d y1dVar) {
        if (!y1dVar.languages.isEmpty() && !y1dVar.languages.contains("tinylid") && !y1dVar.languages.contains("silero-vad") && !y1dVar.languages.contains("tinypar")) {
            return true;
        }
        return false;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new kp3(e, (byte) 0), "DictationModels").start();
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
            ((y1d) obj).serializeToStream(serializedData);
        }
        SharedPreferences.Editor putLong = gg7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis());
        putLong.putString("speech_models_build", n21.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
