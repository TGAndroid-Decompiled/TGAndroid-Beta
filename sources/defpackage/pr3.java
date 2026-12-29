package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class pr3 implements Runnable {
    public final byte a;
    public final rr3 b;

    public pr3(rr3 rr3Var, byte b) {
        this.a = b;
        this.b = rr3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rr3 rr3Var = this.b;
                if (!rr3Var.i && !rr3Var.h) {
                    rr3Var.f.postDelayed(this, 700L);
                    if (!rr3Var.v && DictationLid.c != 0) {
                        int c = rr3Var.l.c();
                        if (c - rr3Var.y >= 16000) {
                            rr3Var.y = c;
                            rr3Var.v = true;
                            byte[] b = rr3Var.l.b(0, c);
                            DictationLid.a.execute(new ah3(b, new ox1(this, b, (byte) 16), (byte) 21));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                rr3 rr3Var2 = this.b;
                if (!rr3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - rr3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < rr3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    rr3Var2.d.k(Math.max(0.0f, Math.min(1.0f, sin)));
                    rr3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
