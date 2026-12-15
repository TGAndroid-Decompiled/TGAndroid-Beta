package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class le5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tg5 b;
    public final sf5 c;

    public le5(sf5 sf5Var, tg5 tg5Var, byte b) {
        this.a = b;
        this.c = sf5Var;
        this.b = tg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sf5 sf5Var = this.c;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                if (tg5Var.getParent() != null) {
                    sf5Var.b.removeView(tg5Var);
                    return;
                }
                return;
            default:
                if (tg5Var.getParent() != null) {
                    sf5Var.b.removeView(tg5Var);
                    return;
                }
                return;
        }
    }
}
