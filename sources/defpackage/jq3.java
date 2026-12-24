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
public final class jq3 implements Runnable {
    public final byte a;
    public final File b;

    public jq3(File file, byte b) {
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
                SharedPreferences e1 = pk7.e1();
                boolean z = true;
                long[] jArr = {0};
                try {
                    CountDownLatch e = rq3.e();
                    if (e != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    TLRPC.TL_transcriptionModel f = rq3.f(rq3.a(), "tinylid");
                    if (f == null && !file.exists()) {
                        zf4.b("Dictation: tinylid: not on the server");
                    }
                    if (rq3.i(f, file)) {
                        zf4.b("Dictation: tinylid: a newer model on the server, updating");
                    }
                    c = rq3.c(f, file, true, new uv2(jArr, (byte) 28));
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
                        DictationLid.a.execute(new jq3(file, (byte) 2));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            zf4.e("Dictation: tinylid: download failed", th);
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
