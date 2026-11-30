package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a95 extends AnimatorListenerAdapter {
    public final byte a;
    public final hb5 b;
    public final ha5 c;

    public a95(ha5 ha5Var, hb5 hb5Var, byte b) {
        this.a = b;
        this.c = ha5Var;
        this.b = hb5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha5 ha5Var = this.c;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                if (hb5Var.getParent() != null) {
                    ha5Var.b.removeView(hb5Var);
                    return;
                }
                return;
            default:
                if (hb5Var.getParent() != null) {
                    ha5Var.b.removeView(hb5Var);
                    return;
                }
                return;
        }
    }
}
