package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wm5 b;

    public sm5(wm5 wm5Var, byte b) {
        this.a = b;
        this.b = wm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm5 wm5Var = this.b;
        switch (b) {
            case 0:
                wm5Var.d = null;
                xb5 xb5Var = new xb5(this, (byte) 13);
                wm5Var.e = xb5Var;
                bm.g3(xb5Var, wm5Var.w);
                return;
            default:
                wm5Var.setVisibility(4);
                wm5Var.c = null;
                wm5Var.d = null;
                return;
        }
    }
}
