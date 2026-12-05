package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ne5 b;
    public final nd5 c;

    public fc5(nd5 nd5Var, ne5 ne5Var, byte b) {
        this.a = b;
        this.c = nd5Var;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nd5 nd5Var = this.c;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                if (ne5Var.getParent() != null) {
                    nd5Var.b.removeView(ne5Var);
                    return;
                }
                return;
            default:
                if (ne5Var.getParent() != null) {
                    nd5Var.b.removeView(ne5Var);
                    return;
                }
                return;
        }
    }
}
