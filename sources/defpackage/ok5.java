package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ok5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pl5 b;

    public ok5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                pl5Var.N1.setVisibility(4);
                pl5Var.O1.setVisibility(4);
                pl5Var.M1.setVisibility(4);
                return;
            default:
                pl5Var.Z1 = null;
                return;
        }
    }
}
