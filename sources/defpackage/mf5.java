package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final nh5 b;
    public final og5 c;

    public mf5(og5 og5Var, nh5 nh5Var, byte b) {
        this.a = b;
        this.c = og5Var;
        this.b = nh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        og5 og5Var = this.c;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                if (nh5Var.getParent() != null) {
                    og5Var.b.removeView(nh5Var);
                    return;
                }
                return;
            default:
                if (nh5Var.getParent() != null) {
                    og5Var.b.removeView(nh5Var);
                    return;
                }
                return;
        }
    }
}
