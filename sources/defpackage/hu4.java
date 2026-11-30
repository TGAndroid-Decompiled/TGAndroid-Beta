package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ku4 b;

    public hu4(ku4 ku4Var, byte b) {
        this.a = b;
        this.b = ku4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ku4 ku4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                return;
        }
    }
}
