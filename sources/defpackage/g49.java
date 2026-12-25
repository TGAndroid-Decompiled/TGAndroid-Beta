package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class g49 extends AnimatorListenerAdapter {
    public final byte a;
    public final l49 b;

    public g49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    return;
                }
                return;
            case 1:
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    return;
                }
                return;
        }
    }
}
