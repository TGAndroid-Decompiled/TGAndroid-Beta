package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class kp3 implements Runnable {
    public final byte a;
    public final File b;

    public kp3(File file, byte b) {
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
                SharedPreferences e1 = ah7.e1();
                boolean z = true;
                long[] jArr = {0};
                try {
                    CountDownLatch e = rp3.e();
                    if (e != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    TLRPC.TL_transcriptionModel f = rp3.f(rp3.a(), "tinylid");
                    if (f == null && !file.exists()) {
                        ve4.b("Dictation: tinylid: not on the server");
                    }
                    if (rp3.i(f, file)) {
                        ve4.b("Dictation: tinylid: a newer model on the server, updating");
                    }
                    c = rp3.c(f, file, true, new ev2(jArr, (byte) 27));
                    if (c >= 0) {
                        e1.edit().putLong("tinylid_checked", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th) {
                    th = th;
                    z = false;
                }
                if (c > 0) {
                    DictationLid.e = true;
                    DictationLid.g = true;
                    try {
                        DictationLid.a.execute(new kp3(file, (byte) 2));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ve4.e("Dictation: tinylid: download failed", th);
                            break;
                        } finally {
                            if (!z) {
                                DictationLid.h = false;
                            }
                            DictationLid.f = false;
                            DictationLid.g();
                            DictationAsr.P("tinylid.bin");
                        }
                    }
                    return;
                }
                return;
            case 1:
                DictationLid.f(file);
                return;
            case 2:
                DictationLid.f(file);
                DictationLid.h = false;
                DictationLid.g();
                return;
            default:
                OpusDred.lambda$loadDocument$10(file);
                return;
        }
    }
}
