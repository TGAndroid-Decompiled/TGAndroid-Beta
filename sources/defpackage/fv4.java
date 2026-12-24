package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gv4 b;

    public fv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = gv4Var.N;
                gv4Var.M = iArr;
                gv4Var.O = 0.0f;
                gv4Var.c(iArr, 0);
                if (gv4Var.isAttachedToWindow()) {
                    bm.h3(gv4Var.R, 2000L);
                    return;
                }
                return;
            default:
                gv4Var.W = 1.0f;
                gv4Var.invalidate();
                return;
        }
    }
}
