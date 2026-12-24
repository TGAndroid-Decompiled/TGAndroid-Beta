package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n25 extends AnimatorListenerAdapter {
    public final byte a;
    public final q25 b;

    public n25(q25 q25Var, byte b) {
        this.a = b;
        this.b = q25Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q25 q25Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                q25Var.b.d = 0.0f;
                q25Var.h0 = null;
                q25Var.j(q25Var.P);
                return;
        }
    }
}
