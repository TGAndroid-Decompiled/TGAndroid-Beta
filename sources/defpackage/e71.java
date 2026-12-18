package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e71 extends AnimatorListenerAdapter {
    public final byte a;
    public final f71 b;

    public e71(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                f71Var.Q = false;
                f71Var.e.t(null, false, true);
                return;
            default:
                f71Var.a0 = 1.0f;
                f71Var.invalidate();
                return;
        }
    }
}
