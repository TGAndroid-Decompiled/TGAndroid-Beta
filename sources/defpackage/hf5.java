package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mg5 b;

    public hf5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.P2 = null;
                return;
            case 1:
                mg5Var.N1.setVisibility(4);
                mg5Var.O1.setVisibility(4);
                mg5Var.M1.setVisibility(4);
                return;
            default:
                mg5Var.Z1 = null;
                return;
        }
    }
}
