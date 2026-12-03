package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ri8 extends AnimatorListenerAdapter {
    public final byte a;
    public final si8 b;

    public ri8(si8 si8Var, byte b) {
        this.a = b;
        this.b = si8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        si8 si8Var = this.b;
        switch (b) {
            case 0:
                si8Var.a.n.setVisibility(8);
                return;
            default:
                si8Var.a.h.setVisibility(8);
                return;
        }
    }
}
