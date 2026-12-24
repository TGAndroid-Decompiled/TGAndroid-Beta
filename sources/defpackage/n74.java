package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n74 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final p94 c;

    public n74(p94 p94Var, boolean z, byte b) {
        this.a = b;
        this.c = p94Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p94 p94Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    p94Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    p94Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
