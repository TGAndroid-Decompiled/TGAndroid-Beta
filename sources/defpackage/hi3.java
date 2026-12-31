package defpackage;

import android.animation.ValueAnimator;
public final class hi3 implements Runnable {
    public final byte a;
    public final ii3 b;

    public hi3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                bk3 bk3Var = ii3Var.f0;
                ValueAnimator valueAnimator = bk3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                bk3Var.o0 = null;
                return;
            default:
                ii3Var.x = false;
                ii3Var.invalidate();
                return;
        }
    }
}
