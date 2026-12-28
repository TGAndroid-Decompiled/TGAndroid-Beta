package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lh5 b;
    public final mg5 c;

    public kf5(mg5 mg5Var, lh5 lh5Var, byte b) {
        this.a = b;
        this.c = mg5Var;
        this.b = lh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mg5 mg5Var = this.c;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                if (lh5Var.getParent() != null) {
                    mg5Var.b.removeView(lh5Var);
                    return;
                }
                return;
            default:
                if (lh5Var.getParent() != null) {
                    mg5Var.b.removeView(lh5Var);
                    return;
                }
                return;
        }
    }
}
