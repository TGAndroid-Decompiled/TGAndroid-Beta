package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u04 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x24 c;

    public u04(x24 x24Var, boolean z, byte b) {
        this.a = b;
        this.c = x24Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x24 x24Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    x24Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    x24Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
