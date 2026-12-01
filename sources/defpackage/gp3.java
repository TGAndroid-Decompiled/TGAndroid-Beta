package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class gp3 implements Runnable {
    public final byte a;
    public final ip3 b;

    public gp3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ip3 ip3Var = this.b;
                if (!ip3Var.h && !ip3Var.g) {
                    ip3Var.e.postDelayed(this, 700L);
                    if (!ip3Var.r && DictationLid.c != 0) {
                        int c = ip3Var.k.c();
                        if (c - ip3Var.u >= 16000) {
                            ip3Var.u = c;
                            ip3Var.r = true;
                            byte[] b = ip3Var.k.b(0, c);
                            DictationLid.a.execute(new bi3(b, new gy1(this, b, (byte) 14), (byte) 19));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ip3 ip3Var2 = this.b;
                if (!ip3Var2.h) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - ip3Var2.D;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < ip3Var2.B) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    ip3Var2.c.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    ip3Var2.e.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
