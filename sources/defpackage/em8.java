package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class em8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fm8 b;

    public em8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.a.n.setVisibility(8);
                return;
            default:
                fm8Var.a.h.setVisibility(8);
                return;
        }
    }
}
