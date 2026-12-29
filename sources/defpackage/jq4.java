package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jq4 extends AnimatorListenerAdapter {
    public final byte a;
    public final pq4 b;

    public jq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                pq4Var.a.c(false, true);
                return;
            default:
                pq4Var.z = null;
                return;
        }
    }
}
