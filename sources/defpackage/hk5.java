package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pm5 b;
    public final pl5 c;

    public hk5(pl5 pl5Var, pm5 pm5Var, byte b) {
        this.a = b;
        this.c = pl5Var;
        this.b = pm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pl5 pl5Var = this.c;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                if (pm5Var.getParent() != null) {
                    pl5Var.b.removeView(pm5Var);
                    return;
                }
                return;
            default:
                if (pm5Var.getParent() != null) {
                    pl5Var.b.removeView(pm5Var);
                    return;
                }
                return;
        }
    }
}
