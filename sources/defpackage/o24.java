package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o24 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r44 c;

    public o24(r44 r44Var, boolean z, byte b) {
        this.a = b;
        this.c = r44Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r44 r44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    r44Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    r44Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
