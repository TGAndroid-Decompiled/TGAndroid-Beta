package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wi8 b;

    public vi8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.a.n.setVisibility(8);
                return;
            default:
                wi8Var.a.h.setVisibility(8);
                return;
        }
    }
}
