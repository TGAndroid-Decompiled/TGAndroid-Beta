package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vg6 extends AnimatorListenerAdapter {
    public final byte a;
    public final wg6 b;
    public final xg6 c;

    public vg6(xg6 xg6Var, wg6 wg6Var, byte b) {
        this.a = b;
        this.c = xg6Var;
        this.b = wg6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg6 xg6Var = this.c;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.f = null;
                xg6Var.a();
                return;
            default:
                wg6Var.f = null;
                xg6Var.a();
                return;
        }
    }
}
