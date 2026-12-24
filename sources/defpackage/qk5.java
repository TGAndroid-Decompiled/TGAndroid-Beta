package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ym5 b;
    public final yl5 c;

    public qk5(yl5 yl5Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.c = yl5Var;
        this.b = ym5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.c;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                if (ym5Var.getParent() != null) {
                    yl5Var.b.removeView(ym5Var);
                    return;
                }
                return;
            default:
                if (ym5Var.getParent() != null) {
                    yl5Var.b.removeView(ym5Var);
                    return;
                }
                return;
        }
    }
}
