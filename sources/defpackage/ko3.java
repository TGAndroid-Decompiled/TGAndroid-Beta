package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class ko3 implements Runnable {
    public final byte a;
    public final mo3 b;

    public ko3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mo3 mo3Var = this.b;
                if (!mo3Var.h && !mo3Var.g) {
                    mo3Var.e.postDelayed(this, 700L);
                    if (!mo3Var.r && DictationLid.c != 0) {
                        int c = mo3Var.k.c();
                        if (c - mo3Var.u >= 16000) {
                            mo3Var.u = c;
                            mo3Var.r = true;
                            byte[] b = mo3Var.k.b(0, c);
                            DictationLid.a.execute(new fe3(b, new ux1(this, b, (byte) 14), (byte) 20));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                mo3 mo3Var2 = this.b;
                if (!mo3Var2.h) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - mo3Var2.D;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < mo3Var2.B) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    mo3Var2.c.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    mo3Var2.e.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
