package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ao8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bo8 b;

    public ao8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                bo8Var.a.n.setVisibility(8);
                return;
            default:
                bo8Var.a.h.setVisibility(8);
                return;
        }
    }
}
