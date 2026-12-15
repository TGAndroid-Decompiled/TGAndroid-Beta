package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rg5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tg5 b;

    public rg5(tg5 tg5Var, byte b) {
        this.a = b;
        this.b = tg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                tg5Var.F = false;
                tg5Var.invalidate();
                return;
            case 1:
                sg5 sg5Var = tg5Var.b0;
                if (!tg5Var.W) {
                    f = 1.0f;
                }
                tg5Var.a0 = f;
                sg5Var.setAlpha(f);
                if (tg5Var.W) {
                    i = 8;
                }
                sg5Var.setVisibility(i);
                tg5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                tg5Var.H0 = null;
                pg5 pg5Var = tg5Var.a;
                pg5Var.setRotationY(0.0f);
                if (!tg5Var.I0) {
                    pg5Var.d.a();
                    return;
                }
                return;
            case 3:
                tg5Var.F = false;
                return;
            default:
                tg5Var.F = false;
                return;
        }
    }
}
