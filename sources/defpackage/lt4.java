package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final mt4 b;

    public lt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = mt4Var.Q;
                mt4Var.P = iArr;
                mt4Var.R = 0.0f;
                mt4Var.c(iArr, 0);
                if (mt4Var.isAttachedToWindow()) {
                    pm.i3(mt4Var.U, 2000L);
                    return;
                }
                return;
            default:
                mt4Var.c0 = 1.0f;
                mt4Var.invalidate();
                return;
        }
    }
}
