package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ee5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ge5 b;

    public ee5(ge5 ge5Var, byte b) {
        this.a = b;
        this.b = ge5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                ge5Var.F = false;
                ge5Var.invalidate();
                return;
            case 1:
                fe5 fe5Var = ge5Var.b0;
                if (!ge5Var.W) {
                    f = 1.0f;
                }
                ge5Var.a0 = f;
                fe5Var.setAlpha(f);
                if (ge5Var.W) {
                    i = 8;
                }
                fe5Var.setVisibility(i);
                ge5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ge5Var.H0 = null;
                ce5 ce5Var = ge5Var.a;
                ce5Var.setRotationY(0.0f);
                if (!ge5Var.I0) {
                    ce5Var.d.a();
                    return;
                }
                return;
            case 3:
                ge5Var.F = false;
                return;
            default:
                ge5Var.F = false;
                return;
        }
    }
}
