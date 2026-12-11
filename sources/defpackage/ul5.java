package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ul5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yl5 b;

    public ul5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.d = null;
                cb5 cb5Var = new cb5(this, (byte) 12);
                yl5Var.e = cb5Var;
                am.g3(cb5Var, yl5Var.w);
                return;
            default:
                yl5Var.setVisibility(4);
                yl5Var.c = null;
                yl5Var.d = null;
                return;
        }
    }
}
