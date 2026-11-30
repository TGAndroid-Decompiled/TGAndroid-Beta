package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m98 extends AnimatorListenerAdapter {
    public final byte a;
    public final p98 b;

    public m98(p98 p98Var, byte b) {
        this.a = b;
        this.b = p98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p98 p98Var = this.b;
        switch (b) {
            case 0:
                p98Var.w1 = null;
                return;
            default:
                p98Var.x1 = null;
                return;
        }
    }
}
