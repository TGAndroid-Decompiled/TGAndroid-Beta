package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e81 extends AnimatorListenerAdapter {
    public final byte a;
    public final f81 b;

    public e81(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                f81Var.Q = false;
                f81Var.e.t(null, false, true);
                return;
            default:
                f81Var.a0 = 1.0f;
                f81Var.invalidate();
                return;
        }
    }
}
