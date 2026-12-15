package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final im8 b;

    public hm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.a.n.setVisibility(8);
                return;
            default:
                im8Var.a.h.setVisibility(8);
                return;
        }
    }
}
