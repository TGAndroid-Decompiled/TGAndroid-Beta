package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rl5 b;

    public pl5(rl5 rl5Var, byte b) {
        this.a = b;
        this.b = rl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                rl5Var.I = false;
                rl5Var.invalidate();
                return;
            case 1:
                ql5 ql5Var = rl5Var.e0;
                if (!rl5Var.c0) {
                    f = 1.0f;
                }
                rl5Var.d0 = f;
                ql5Var.setAlpha(f);
                if (rl5Var.c0) {
                    i = 8;
                }
                ql5Var.setVisibility(i);
                rl5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                rl5Var.K0 = null;
                nl5 nl5Var = rl5Var.a;
                nl5Var.setRotationY(0.0f);
                if (!rl5Var.L0) {
                    nl5Var.d.a();
                    return;
                }
                return;
            case 3:
                rl5Var.I = false;
                return;
            default:
                rl5Var.I = false;
                return;
        }
    }
}
