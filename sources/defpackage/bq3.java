package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class bq3 implements Runnable {
    public final byte a;
    public final dq3 b;

    public bq3(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dq3 dq3Var = this.b;
                if (!dq3Var.i && !dq3Var.h) {
                    dq3Var.f.postDelayed(this, 700L);
                    if (!dq3Var.v && DictationLid.c != 0) {
                        int c = dq3Var.l.c();
                        if (c - dq3Var.y >= 16000) {
                            dq3Var.y = c;
                            dq3Var.v = true;
                            byte[] b = dq3Var.l.b(0, c);
                            DictationLid.a.execute(new ui3(b, new ty1(this, b, (byte) 14), (byte) 19));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                dq3 dq3Var2 = this.b;
                if (!dq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - dq3Var2.K;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < dq3Var2.I) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    dq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    dq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
