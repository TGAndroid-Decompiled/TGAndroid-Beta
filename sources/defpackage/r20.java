package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r20 extends AnimatorListenerAdapter {
    public final byte a;
    public final f30 b;

    public r20(f30 f30Var, byte b) {
        this.a = b;
        this.b = f30Var;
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
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                f30Var.b2 = false;
                return;
            case 1:
                f30Var.X1.setVisibility(4);
                f30Var.Y1.setImageBitmap(null);
                f30Var.b2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
