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
public abstract class cr3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        xsc xscVar;
        synchronized (cr3.class) {
            if (a == null) {
                String string = gj7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(true);
                ArrayList arrayList = new ArrayList(readInt32);
                for (int i = 0; i < readInt32; i++) {
                    int readInt322 = serializedData.readInt32(true);
                    if (12676885 != readInt322) {
                        int i2 = xsc.a;
                        xscVar = null;
                    } else {
                        xscVar = new xsc();
                    }
                    arrayList.add((xsc) TLObject.TLdeserialize("transcriptionModel", xscVar, (InputSerializedData) serializedData, readInt322, true));
                }
                serializedData.cleanup();
                a = arrayList;
            }
            return a;
        }
    }

    public static boolean b() {
        zt3 n;
        au3 q = au3.q(b6f.k());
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

    public static int c(defpackage.xsc r23, java.io.File r24, boolean r25, defpackage.br3 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr3.c(xsc, java.io.File, boolean, br3):int");
    }

    public static boolean d() {
        long j;
        ArrayList a2 = a();
        long currentTimeMillis = System.currentTimeMillis() - gj7.g1().getLong("speech_models_checked", 0L);
        if (a2 != null) {
            if (a2.isEmpty()) {
                j = 3600000;
            } else {
                j = 86400000;
            }
            if (currentTimeMillis <= j) {
                if (!a2.isEmpty() || b != 0) {
                    if ((y21.c + "/" + DictationAsr.N0()).equals(gj7.g1().getString("speech_models_build", null))) {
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
        synchronized (cr3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = b6f.k();
            if (!b6f.q(k)) {
                return null;
            }
            b = elapsedRealtime;
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            c = countDownLatch2;
            ?? tLMethod = new TLMethod();
            tLMethod.version = DictationAsr.N0();
            ConnectionsManager.getInstance(k).sendRequest(tLMethod, new fg(countDownLatch2, (byte) 20));
            return countDownLatch2;
        }
    }

    public static xsc f(ArrayList arrayList, String... strArr) {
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
            xsc xscVar = (xsc) obj;
            String[] strArr3 = (String[]) xscVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return xscVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        SharedPreferences.Editor edit = gj7.g1().edit();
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
                if (j((xsc) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(xsc xscVar, File file) {
        if (xscVar != null && file.exists()) {
            SharedPreferences g1 = gj7.g1();
            if (g1.getLong("speech_doc_" + file.getName(), 0L) != xscVar.document.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean j(xsc xscVar) {
        if (!xscVar.languages.isEmpty() && !xscVar.languages.contains("tinylid") && !xscVar.languages.contains("silero-vad") && !xscVar.languages.contains("tinypar")) {
            return true;
        }
        return false;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new zq3(e, (byte) 0), "DictationModels").start();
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
            ((xsc) obj).serializeToStream(serializedData);
        }
        SharedPreferences.Editor putLong = gj7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis());
        putLong.putString("speech_models_build", y21.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
