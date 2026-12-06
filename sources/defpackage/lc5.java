package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final te5 b;
    public final td5 c;

    public lc5(td5 td5Var, te5 te5Var, byte b) {
        this.a = b;
        this.c = td5Var;
        this.b = te5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        td5 td5Var = this.c;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                if (te5Var.getParent() != null) {
                    td5Var.b.removeView(te5Var);
                    return;
                }
                return;
            default:
                if (te5Var.getParent() != null) {
                    td5Var.b.removeView(te5Var);
                    return;
                }
                return;
        }
    }
}
