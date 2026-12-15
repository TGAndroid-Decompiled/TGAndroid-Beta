package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qe5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yg5 b;
    public final xf5 c;

    public qe5(xf5 xf5Var, yg5 yg5Var, byte b) {
        this.a = b;
        this.c = xf5Var;
        this.b = yg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xf5 xf5Var = this.c;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                if (yg5Var.getParent() != null) {
                    xf5Var.b.removeView(yg5Var);
                    return;
                }
                return;
            default:
                if (yg5Var.getParent() != null) {
                    xf5Var.b.removeView(yg5Var);
                    return;
                }
                return;
        }
    }
}
