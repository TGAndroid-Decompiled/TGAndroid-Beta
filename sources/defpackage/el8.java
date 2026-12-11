package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class el8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fl8 b;

    public el8(fl8 fl8Var, byte b) {
        this.a = b;
        this.b = fl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fl8 fl8Var = this.b;
        switch (b) {
            case 0:
                fl8Var.a.n.setVisibility(8);
                return;
            default:
                fl8Var.a.h.setVisibility(8);
                return;
        }
    }
}
