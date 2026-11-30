package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hb5 b;

    public fb5(hb5 hb5Var, byte b) {
        this.a = b;
        this.b = hb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                hb5Var.F = false;
                hb5Var.invalidate();
                return;
            case 1:
                gb5 gb5Var = hb5Var.b0;
                if (!hb5Var.W) {
                    f = 1.0f;
                }
                hb5Var.a0 = f;
                gb5Var.setAlpha(f);
                if (hb5Var.W) {
                    i = 8;
                }
                gb5Var.setVisibility(i);
                hb5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                hb5Var.H0 = null;
                db5 db5Var = hb5Var.a;
                db5Var.setRotationY(0.0f);
                if (!hb5Var.I0) {
                    db5Var.d.a();
                    return;
                }
                return;
            case 3:
                hb5Var.F = false;
                return;
            default:
                hb5Var.F = false;
                return;
        }
    }
}
