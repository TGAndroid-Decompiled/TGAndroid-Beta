package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final lv4 b;

    public kv4(lv4 lv4Var, byte b) {
        this.a = b;
        this.b = lv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lv4 lv4Var = this.b;
        switch (b) {
            case 0:
                yv7.f(lv4Var.r.a).j(lv4Var.f);
                lv4Var.requestLayout();
                return;
            default:
                lv4Var.d = null;
                lv4Var.a = null;
                lv4Var.b = false;
                return;
        }
    }
}
