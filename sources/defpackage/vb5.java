package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vb5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ee5 b;
    public final dd5 c;

    public vb5(dd5 dd5Var, ee5 ee5Var, byte b) {
        this.a = b;
        this.c = dd5Var;
        this.b = ee5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dd5 dd5Var = this.c;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                if (ee5Var.getParent() != null) {
                    dd5Var.b.removeView(ee5Var);
                    return;
                }
                return;
            default:
                if (ee5Var.getParent() != null) {
                    dd5Var.b.removeView(ee5Var);
                    return;
                }
                return;
        }
    }
}
