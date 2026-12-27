package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kz4 extends AnimatorListenerAdapter {
    public final byte a;
    public final lz4 b;

    public kz4(lz4 lz4Var, byte b) {
        this.a = b;
        this.b = lz4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                e38.f(lz4Var.r.a).j(lz4Var.f);
                lz4Var.requestLayout();
                return;
            default:
                lz4Var.d = null;
                lz4Var.a = null;
                lz4Var.b = false;
                return;
        }
    }
}
