package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final um5 b;
    public final ul5 c;

    public mk5(ul5 ul5Var, um5 um5Var, byte b) {
        this.a = b;
        this.c = ul5Var;
        this.b = um5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ul5 ul5Var = this.c;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                if (um5Var.getParent() != null) {
                    ul5Var.b.removeView(um5Var);
                    return;
                }
                return;
            default:
                if (um5Var.getParent() != null) {
                    ul5Var.b.removeView(um5Var);
                    return;
                }
                return;
        }
    }
}
