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
public abstract class dr3 {
    public static ArrayList a;
    public static long b;
    public static CountDownLatch c;
    public static long d;

    public static synchronized ArrayList a() {
        pvc pvcVar;
        synchronized (dr3.class) {
            if (a == null) {
                String string = mk7.g1().getString("speech_models", null);
                if (string == null) {
                    return null;
                }
                SerializedData serializedData = new SerializedData(Base64.decode(string, 0));
                int readInt32 = serializedData.readInt32(true);
                ArrayList arrayList = new ArrayList(readInt32);
                for (int i = 0; i < readInt32; i++) {
                    int readInt322 = serializedData.readInt32(true);
                    if (12676885 != readInt322) {
                        int i2 = pvc.a;
                        pvcVar = null;
                    } else {
                        pvcVar = new pvc();
                    }
                    arrayList.add((pvc) TLObject.TLdeserialize("transcriptionModel", pvcVar, (InputSerializedData) serializedData, readInt322, true));
                }
                serializedData.cleanup();
                a = arrayList;
            }
            return a;
        }
    }

    public static boolean b() {
        au3 n;
        bu3 q = bu3.q(t9f.k());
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

    public static int c(defpackage.pvc r23, java.io.File r24, boolean r25, defpackage.cr3 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr3.c(pvc, java.io.File, boolean, cr3):int");
    }

    public static boolean d() {
        long j;
        ArrayList a2 = a();
        long currentTimeMillis = System.currentTimeMillis() - mk7.g1().getLong("speech_models_checked", 0L);
        if (a2 != null) {
            if (a2.isEmpty()) {
                j = 3600000;
            } else {
                j = 86400000;
            }
            if (currentTimeMillis <= j) {
                if (!a2.isEmpty() || b != 0) {
                    if ((z21.c + "/" + DictationAsr.N0()).equals(mk7.g1().getString("speech_models_build", null))) {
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
        synchronized (dr3.class) {
            CountDownLatch countDownLatch = c;
            if (countDownLatch != null) {
                return countDownLatch;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = b;
            if (j != 0 && elapsedRealtime - j < 60000) {
                return null;
            }
            int k = t9f.k();
            if (!t9f.q(k)) {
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

    public static pvc f(ArrayList arrayList, String... strArr) {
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
            pvc pvcVar = (pvc) obj;
            String[] strArr3 = (String[]) pvcVar.languages.toArray(new String[0]);
            Arrays.sort(strArr3);
            if (Arrays.equals(strArr2, strArr3)) {
                return pvcVar;
            }
        }
        return null;
    }

    public static void g(File file) {
        SharedPreferences.Editor edit = mk7.g1().edit();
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
                if (j((pvc) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(pvc pvcVar, File file) {
        if (pvcVar != null && file.exists()) {
            SharedPreferences g1 = mk7.g1();
            if (g1.getLong("speech_doc_" + file.getName(), 0L) != pvcVar.document.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean j(pvc pvcVar) {
        if (!pvcVar.languages.isEmpty() && !pvcVar.languages.contains("tinylid") && !pvcVar.languages.contains("silero-vad") && !pvcVar.languages.contains("tinypar")) {
            return true;
        }
        return false;
    }

    public static void k() {
        CountDownLatch e = e();
        if (e != null) {
            new Thread(new ar3(e, (byte) 0), "DictationModels").start();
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
            ((pvc) obj).serializeToStream(serializedData);
        }
        SharedPreferences.Editor putLong = mk7.g1().edit().putString("speech_models", Base64.encodeToString(serializedData.toByteArray(), 2)).putLong("speech_models_checked", System.currentTimeMillis());
        putLong.putString("speech_models_build", z21.c + "/" + DictationAsr.N0()).apply();
        serializedData.cleanup();
    }
}
