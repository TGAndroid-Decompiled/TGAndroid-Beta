package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final vv4 b;

    public sv4(vv4 vv4Var, byte b) {
        this.a = b;
        this.b = vv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vv4 vv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                vv4Var.b.d = 0.0f;
                vv4Var.h0 = null;
                vv4Var.j(vv4Var.P);
                return;
        }
    }
}
