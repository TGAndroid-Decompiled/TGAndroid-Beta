package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m40 extends AnimatorListenerAdapter {
    public final byte a;
    public final a50 b;

    public m40(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.u2 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                a50Var.e2 = false;
                return;
            case 1:
                a50Var.a2.setVisibility(4);
                a50Var.b2.setImageBitmap(null);
                a50Var.e2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
