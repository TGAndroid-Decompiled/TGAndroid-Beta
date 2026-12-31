package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class ep3 implements Runnable {
    public final byte a;
    public final File b;

    public ep3(File file, byte b) {
        this.a = b;
        this.b = file;
    }

    @Override
    public final void run() {
        int c;
        byte b = this.a;
        File file = this.b;
        switch (b) {
            case 0:
                ExecutorService executorService = DictationLid.a;
                SharedPreferences g1 = gg7.g1();
                boolean z = true;
                long[] jArr = {0};
                try {
                    CountDownLatch e = np3.e();
                    if (e != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    y1d f = np3.f(np3.a(), "tinylid");
                    if (f == null && !file.exists()) {
                        qe4.b("Dictation: tinylid: not on the server");
                    }
                    if (np3.i(f, file)) {
                        qe4.b("Dictation: tinylid: a newer model on the server, updating");
                    }
                    c = np3.c(f, file, true, new mm2(jArr, (byte) 29));
                    if (c >= 0) {
                        g1.edit().putLong("tinylid_checked", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th) {
                    th = th;
                    z = false;
                }
                if (c > 0) {
                    DictationLid.e = true;
                    DictationLid.g = true;
                    try {
                        DictationLid.a.execute(new ep3(file, (byte) 2));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            qe4.e("Dictation: tinylid: download failed", th);
                            break;
                        } finally {
                            if (!z) {
                                DictationLid.h = false;
                            }
                            DictationLid.f = false;
                            DictationLid.h();
                            DictationAsr.g0("tinylid.bin");
                        }
                    }
                    return;
                }
                return;
            case 1:
                DictationLid.g(file);
                return;
            case 2:
                DictationLid.g(file);
                DictationLid.h = false;
                DictationLid.h();
                return;
            default:
                OpusDred.lambda$loadDocument$10(file);
                return;
        }
    }
}
