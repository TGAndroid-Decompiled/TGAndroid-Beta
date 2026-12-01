package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ov9 extends AnimatorListenerAdapter {
    public final byte a;
    public final uv9 b;

    public ov9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.Y = null;
                return;
            case 1:
                uv9Var.V = null;
                return;
            default:
                uv9Var.p0 = null;
                return;
        }
    }
}
