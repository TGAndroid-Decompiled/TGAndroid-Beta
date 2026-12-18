package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rl5 b;
    public final rk5 c;

    public jj5(rk5 rk5Var, rl5 rl5Var, byte b) {
        this.a = b;
        this.c = rk5Var;
        this.b = rl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rk5 rk5Var = this.c;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                if (rl5Var.getParent() != null) {
                    rk5Var.b.removeView(rl5Var);
                    return;
                }
                return;
            default:
                if (rl5Var.getParent() != null) {
                    rk5Var.b.removeView(rl5Var);
                    return;
                }
                return;
        }
    }
}
