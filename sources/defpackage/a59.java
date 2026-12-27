package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class a59 extends AnimatorListenerAdapter {
    public final byte a;
    public final f59 b;

    public a59(f59 f59Var, byte b) {
        this.a = b;
        this.b = f59Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f59 f59Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    return;
                }
                return;
            case 1:
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (f59Var.getParent() != null) {
                    ((ViewGroup) f59Var.getParent()).removeView(f59Var);
                    return;
                }
                return;
        }
    }
}
