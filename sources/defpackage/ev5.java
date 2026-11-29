package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ev5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fv5 b;

    public ev5(fv5 fv5Var, byte b) {
        this.a = b;
        this.b = fv5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fv5 fv5Var = this.b;
        switch (b) {
            case 0:
                fv5Var.e.X1 = null;
                fv5Var.requestLayout();
                return;
            default:
                fv5Var.e.X1 = null;
                fv5Var.a = false;
                return;
        }
    }
}
