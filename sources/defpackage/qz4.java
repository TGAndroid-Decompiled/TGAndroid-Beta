package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qz4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rz4 b;

    public qz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                j38.f(rz4Var.r.a).j(rz4Var.f);
                rz4Var.requestLayout();
                return;
            default:
                rz4Var.d = null;
                rz4Var.a = null;
                rz4Var.b = false;
                return;
        }
    }
}
