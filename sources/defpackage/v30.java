package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v30 extends AnimatorListenerAdapter {
    public final byte a;
    public final j40 b;

    public v30(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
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
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                j40Var.e2 = false;
                return;
            case 1:
                j40Var.a2.setVisibility(4);
                j40Var.b2.setImageBitmap(null);
                j40Var.e2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
