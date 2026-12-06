package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class re5 extends AnimatorListenerAdapter {
    public final byte a;
    public final te5 b;

    public re5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                te5Var.F = false;
                te5Var.invalidate();
                return;
            case 1:
                se5 se5Var = te5Var.b0;
                if (!te5Var.W) {
                    f = 1.0f;
                }
                te5Var.a0 = f;
                se5Var.setAlpha(f);
                if (te5Var.W) {
                    i = 8;
                }
                se5Var.setVisibility(i);
                te5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                te5Var.H0 = null;
                pe5 pe5Var = te5Var.a;
                pe5Var.setRotationY(0.0f);
                if (!te5Var.I0) {
                    pe5Var.d.a();
                    return;
                }
                return;
            case 3:
                te5Var.F = false;
                return;
            default:
                te5Var.F = false;
                return;
        }
    }
}
