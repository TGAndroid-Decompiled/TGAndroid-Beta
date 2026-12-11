package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b30 extends AnimatorListenerAdapter {
    public final byte a;
    public final p30 b;

    public b30(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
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
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                p30Var.b2 = false;
                return;
            case 1:
                p30Var.X1.setVisibility(4);
                p30Var.Y1.setImageBitmap(null);
                p30Var.b2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
