package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oe5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wg5 b;
    public final vf5 c;

    public oe5(vf5 vf5Var, wg5 wg5Var, byte b) {
        this.a = b;
        this.c = vf5Var;
        this.b = wg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf5 vf5Var = this.c;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                if (wg5Var.getParent() != null) {
                    vf5Var.b.removeView(wg5Var);
                    return;
                }
                return;
            default:
                if (wg5Var.getParent() != null) {
                    vf5Var.b.removeView(wg5Var);
                    return;
                }
                return;
        }
    }
}
