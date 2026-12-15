package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ne5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vg5 b;
    public final uf5 c;

    public ne5(uf5 uf5Var, vg5 vg5Var, byte b) {
        this.a = b;
        this.c = uf5Var;
        this.b = vg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uf5 uf5Var = this.c;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                if (vg5Var.getParent() != null) {
                    uf5Var.b.removeView(vg5Var);
                    return;
                }
                return;
            default:
                if (vg5Var.getParent() != null) {
                    uf5Var.b.removeView(vg5Var);
                    return;
                }
                return;
        }
    }
}
