package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class cq3 implements Runnable {
    public final byte a;
    public final eq3 b;

    public cq3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                eq3 eq3Var = this.b;
                if (!eq3Var.i && !eq3Var.h) {
                    eq3Var.f.postDelayed(this, 700L);
                    if (!eq3Var.v && DictationLid.c != 0) {
                        int c = eq3Var.l.c();
                        if (c - eq3Var.y >= 16000) {
                            eq3Var.y = c;
                            eq3Var.v = true;
                            byte[] b = eq3Var.l.b(0, c);
                            DictationLid.a.execute(new ui3(b, new ty1(this, b, (byte) 14), (byte) 19));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                eq3 eq3Var2 = this.b;
                if (!eq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - eq3Var2.K;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < eq3Var2.I) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    eq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    eq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
