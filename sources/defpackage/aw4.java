package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class aw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bw4 b;

    public aw4(bw4 bw4Var, byte b) {
        this.a = b;
        this.b = bw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bw4 bw4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bw4Var.Q;
                bw4Var.P = iArr;
                bw4Var.R = 0.0f;
                bw4Var.c(iArr, 0);
                if (bw4Var.isAttachedToWindow()) {
                    nm.i3(bw4Var.U, 2000L);
                    return;
                }
                return;
            default:
                bw4Var.c0 = 1.0f;
                bw4Var.invalidate();
                return;
        }
    }
}
