package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class jq3 implements Runnable {
    public final byte a;
    public final lq3 b;

    public jq3(lq3 lq3Var, byte b) {
        this.a = b;
        this.b = lq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lq3 lq3Var = this.b;
                if (!lq3Var.i && !lq3Var.h) {
                    lq3Var.f.postDelayed(this, 700L);
                    if (!lq3Var.v && DictationLid.c != 0) {
                        int c = lq3Var.l.c();
                        if (c - lq3Var.y >= 16000) {
                            lq3Var.y = c;
                            lq3Var.v = true;
                            byte[] b = lq3Var.l.b(0, c);
                            DictationLid.a.execute(new fg3(b, new tx1(this, b, (byte) 15), (byte) 20));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                lq3 lq3Var2 = this.b;
                if (!lq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - lq3Var2.K;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < lq3Var2.I) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    lq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    lq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
