package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ea8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ob8 b;

    public ea8(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ia8 ia8Var;
        Runnable runnable;
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                ob8Var.n3 = 0.0f;
                ob8Var.l3.setAlpha(1.0f);
                ob8Var.l3.setVisibility(8);
                ob8Var.l3.k();
                return;
            default:
                super.onAnimationEnd(animator);
                ob8Var.H2.e();
                ob8Var.B2 = ob8Var.i2;
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null && (runnable = ga8Var.x) != null) {
                    runnable.run();
                    ga8Var.x = null;
                }
                if (ob8Var.E1 && !ob8Var.p2) {
                    hib hibVar = ((yhb) ob8Var.K1).d;
                    if (hibVar.y) {
                        hibVar.y = false;
                        hibVar.U();
                    }
                }
                if (!ob8Var.p2 && (ia8Var = ob8Var.X2) != null) {
                    ia8Var.setVisibility(8);
                }
                ob8Var.P2 = true;
                ob8Var.invalidate();
                return;
        }
    }
}
