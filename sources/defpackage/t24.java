package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t24 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final w44 c;

    public t24(w44 w44Var, boolean z, byte b) {
        this.a = b;
        this.c = w44Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w44 w44Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w44Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    w44Var.E.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
