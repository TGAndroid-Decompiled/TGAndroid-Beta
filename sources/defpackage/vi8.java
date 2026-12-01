package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wi8 b;

    public vi8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.h = false;
                wi8Var.a = wi8Var.c;
                wi8Var.invalidate();
                int i = wi8Var.K;
                if (i >= 0) {
                    wi8Var.b(i);
                    wi8Var.K = -1;
                    return;
                }
                return;
            default:
                wi8Var.n = false;
                wi8Var.h = false;
                wi8Var.invalidate();
                int i2 = wi8Var.K;
                if (i2 >= 0) {
                    wi8Var.b(i2);
                    wi8Var.K = -1;
                }
                wi8Var.a();
                return;
        }
    }
}
