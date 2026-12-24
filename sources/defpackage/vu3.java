package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class vu3 implements Runnable {
    public final byte a;
    public final xu3 b;

    public vu3(xu3 xu3Var, byte b) {
        this.a = b;
        this.b = xu3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xu3 xu3Var = this.b;
                if (!xu3Var.i && !xu3Var.h) {
                    xu3Var.f.postDelayed(this, 700L);
                    if (!xu3Var.v && DictationLid.c != 0) {
                        int c = xu3Var.l.c();
                        if (c - xu3Var.y >= 16000) {
                            xu3Var.y = c;
                            xu3Var.v = true;
                            byte[] b = xu3Var.l.b(0, c);
                            DictationLid.a.execute(new dk3(b, new ww1(this, b, (byte) 17), (byte) 21));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                xu3 xu3Var2 = this.b;
                if (!xu3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - xu3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < xu3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    xu3Var2.d.g(Math.max(0.0f, Math.min(1.0f, sin)));
                    xu3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
