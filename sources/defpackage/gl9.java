package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gl9 extends AnimatorListenerAdapter {
    public final fl9 a;
    public final hl9 b;

    public gl9(hl9 hl9Var, fl9 fl9Var) {
        this.b = hl9Var;
        this.a = fl9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fl9 fl9Var = this.a;
        fl9Var.setLayerType(0, null);
        this.b.d.removeView(fl9Var);
    }
}
