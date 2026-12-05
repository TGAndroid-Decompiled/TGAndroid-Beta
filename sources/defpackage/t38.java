package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t38 extends AnimatorListenerAdapter {
    public final byte a;
    public final u38 b;

    public t38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.K = null;
                u38Var.f.f(new ob7(this, (byte) 26));
                return;
            default:
                u38Var.f.f(new ob7(this, (byte) 27));
                return;
        }
    }
}
