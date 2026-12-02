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
                if (!dq3Var.h && !dq3Var.g) {
                    dq3Var.e.postDelayed(this, 700L);
                    if (!dq3Var.u && DictationLid.c != 0) {
                        int c = dq3Var.k.c();
                        if (c - dq3Var.x >= 16000) {
                            dq3Var.x = c;
                            dq3Var.u = true;
                            byte[] b = dq3Var.k.b(0, c);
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
                if (!dq3Var2.h) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - dq3Var2.J;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < dq3Var2.H) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    dq3Var2.c.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    dq3Var2.e.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
