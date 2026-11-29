package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class oq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sq8 b;

    public oq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    return;
                }
                return;
            case 1:
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (sq8Var.getParent() != null) {
                    ((ViewGroup) sq8Var.getParent()).removeView(sq8Var);
                    return;
                }
                return;
        }
    }
}
