package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c30 extends AnimatorListenerAdapter {
    public final byte a;
    public final q30 b;

    public c30(q30 q30Var, byte b) {
        this.a = b;
        this.b = q30Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                q30Var.b2 = false;
                return;
            case 1:
                q30Var.X1.setVisibility(4);
                q30Var.Y1.setImageBitmap(null);
                q30Var.b2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
