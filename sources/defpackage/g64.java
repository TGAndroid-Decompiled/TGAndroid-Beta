package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g64 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final i84 c;

    public g64(i84 i84Var, boolean z, byte b) {
        this.a = b;
        this.c = i84Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i84 i84Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    i84Var.y.setVisibility(4);
                    return;
                }
                return;
            default:
                if (!z) {
                    i84Var.H.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
