package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tg6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ug6 b;
    public final vg6 c;

    public tg6(vg6 vg6Var, ug6 ug6Var, byte b) {
        this.a = b;
        this.c = vg6Var;
        this.b = ug6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vg6 vg6Var = this.c;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.f = null;
                vg6Var.a();
                return;
            default:
                ug6Var.f = null;
                vg6Var.a();
                return;
        }
    }
}
