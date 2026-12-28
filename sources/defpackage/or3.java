package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class or3 implements Runnable {
    public final byte a;
    public final qr3 b;

    public or3(qr3 qr3Var, byte b) {
        this.a = b;
        this.b = qr3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qr3 qr3Var = this.b;
                if (!qr3Var.i && !qr3Var.h) {
                    qr3Var.f.postDelayed(this, 700L);
                    if (!qr3Var.v && DictationLid.c != 0) {
                        int c = qr3Var.l.c();
                        if (c - qr3Var.y >= 16000) {
                            qr3Var.y = c;
                            qr3Var.v = true;
                            byte[] b = qr3Var.l.b(0, c);
                            DictationLid.a.execute(new zg3(b, new av1(this, b, (byte) 17), (byte) 21));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                qr3 qr3Var2 = this.b;
                if (!qr3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - qr3Var2.L;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < qr3Var2.J) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    qr3Var2.d.k(Math.max(0.0f, Math.min(1.0f, sin)));
                    qr3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
