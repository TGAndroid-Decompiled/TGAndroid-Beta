package defpackage;

import android.os.SystemClock;
import org.telegram.ui.Dictation.DictationLid;
public final class kq3 implements Runnable {
    public final byte a;
    public final mq3 b;

    public kq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mq3 mq3Var = this.b;
                if (!mq3Var.i && !mq3Var.h) {
                    mq3Var.f.postDelayed(this, 700L);
                    if (!mq3Var.v && DictationLid.c != 0) {
                        int c = mq3Var.l.c();
                        if (c - mq3Var.y >= 16000) {
                            mq3Var.y = c;
                            mq3Var.v = true;
                            byte[] b = mq3Var.l.b(0, c);
                            DictationLid.a.execute(new gg3(b, new xx1(this, b, (byte) 15), (byte) 20));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                mq3 mq3Var2 = this.b;
                if (!mq3Var2.i) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    double d = elapsedRealtime - mq3Var2.K;
                    float sin = (((float) Math.sin(d / 90.0d)) * 0.03f) + 0.04f;
                    if (elapsedRealtime < mq3Var2.I) {
                        sin = (((float) Math.random()) * 0.12f) + (((float) Math.sin(d / 61.0d)) * 0.28f * ((float) Math.sin((d / 173.0d) + 1.3d))) + 0.45f;
                    }
                    mq3Var2.d.e(Math.max(0.0f, Math.min(1.0f, sin)));
                    mq3Var2.f.postDelayed(this, 50L);
                    return;
                }
                return;
        }
    }
}
