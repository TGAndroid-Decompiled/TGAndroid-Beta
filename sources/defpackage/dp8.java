package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dp8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fp8 b;

    public dp8(fp8 fp8Var, byte b) {
        this.a = b;
        this.b = fp8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fp8 fp8Var = this.b;
        switch (b) {
            case 0:
                fp8Var.s = null;
                return;
            default:
                fp8Var.w = null;
                return;
        }
    }
}
