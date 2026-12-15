package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class m34 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final p54 c;

    public m34(p54 p54Var, boolean z, byte b) {
        this.a = b;
        this.c = p54Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p54 p54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p54Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    p54Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
