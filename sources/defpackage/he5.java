package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class he5 extends AnimatorListenerAdapter {
    public final byte a;
    public final me5 b;

    public he5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.b.setVisibility(8);
                me5Var.F = false;
                me5Var.G = 0.0f;
                return;
            default:
                me5Var.e.setVisibility(8);
                return;
        }
    }
}
