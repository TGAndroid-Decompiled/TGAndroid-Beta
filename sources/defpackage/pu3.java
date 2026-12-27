package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class pu3 implements Runnable {
    public final byte a;
    public final ru3 b;

    public pu3(ru3 ru3Var, byte b) {
        this.a = b;
        this.b = ru3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ru3 ru3Var = this.b;
                if (!ru3Var.i && !ru3Var.h) {
                    ru3Var.f.postDelayed(this, 700L);
                    if (!ru3Var.v && DictationLid.c != 0) {
                        int c = ru3Var.l.c();
                        if (c - ru3Var.y >= 16000) {
                            ru3Var.y = c;
                            ru3Var.v = true;
                            byte[] b = ru3Var.l.b(0, c);
                            DictationLid.a.execute(new uj3(b, new pw1(this, b, (byte) 17), (byte) 21));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ru3 ru3Var2 = this.b;
                if (!ru3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - ru3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < ru3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    ru3Var2.d.g(Math.max(0.0f, Math.min(1.0f, sin)));
                    ru3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
