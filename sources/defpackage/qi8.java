package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ri8 b;

    public qi8(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ri8 ri8Var = this.b;
        switch (b) {
            case 0:
                ri8Var.a.n.setVisibility(8);
                return;
            default:
                ri8Var.a.h.setVisibility(8);
                return;
        }
    }
}
