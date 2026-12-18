package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class az4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bz4 b;

    public az4(bz4 bz4Var, byte b) {
        this.a = b;
        this.b = bz4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bz4 bz4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bz4Var.M;
                bz4Var.L = iArr;
                bz4Var.N = 0.0f;
                bz4Var.c(iArr, 0);
                if (bz4Var.isAttachedToWindow()) {
                    cm.g3(bz4Var.Q, 2000L);
                    return;
                }
                return;
            default:
                bz4Var.V = 1.0f;
                bz4Var.invalidate();
                return;
        }
    }
}
