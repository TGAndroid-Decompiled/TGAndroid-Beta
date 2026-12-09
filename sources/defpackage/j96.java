package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j96 extends AnimatorListenerAdapter {
    public final byte a;
    public final k96 b;
    public final l96 c;

    public j96(l96 l96Var, k96 k96Var, byte b) {
        this.a = b;
        this.c = l96Var;
        this.b = k96Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l96 l96Var = this.c;
        k96 k96Var = this.b;
        switch (b) {
            case 0:
                k96Var.f = null;
                l96Var.a();
                return;
            default:
                k96Var.f = null;
                l96Var.a();
                return;
        }
    }
}
