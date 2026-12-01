package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e20 extends AnimatorListenerAdapter {
    public final byte a;
    public final s20 b;

    public e20(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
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
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                s20Var.b2 = false;
                return;
            case 1:
                s20Var.X1.setVisibility(4);
                s20Var.Y1.setImageBitmap(null);
                s20Var.b2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
