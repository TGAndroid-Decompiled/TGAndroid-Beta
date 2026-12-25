package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ps5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ts5 b;

    public ps5(ts5 ts5Var, byte b) {
        this.a = b;
        this.b = ts5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ts5 ts5Var = this.b;
        switch (b) {
            case 0:
                ts5Var.d = null;
                w85 w85Var = new w85(this, (byte) 22);
                ts5Var.e = w85Var;
                cn.h3(w85Var, ts5Var.w);
                return;
            default:
                ts5Var.setVisibility(4);
                ts5Var.c = null;
                ts5Var.d = null;
                return;
        }
    }
}
