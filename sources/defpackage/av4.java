package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class av4 extends AnimatorListenerAdapter {
    public final byte a;
    public final bv4 b;

    public av4(bv4 bv4Var, byte b) {
        this.a = b;
        this.b = bv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bv4 bv4Var = this.b;
        switch (b) {
            case 0:
                int[] iArr = bv4Var.E;
                bv4Var.y = iArr;
                bv4Var.F = 0.0f;
                bv4Var.b(iArr, 0);
                if (bv4Var.isAttachedToWindow()) {
                    bm.g3(bv4Var.I, 2000L);
                    return;
                }
                return;
            default:
                bv4Var.N = 1.0f;
                bv4Var.invalidate();
                return;
        }
    }
}
