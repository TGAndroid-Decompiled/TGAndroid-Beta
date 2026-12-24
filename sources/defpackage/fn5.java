package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fn5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jn5 b;

    public fn5(jn5 jn5Var, byte b) {
        this.a = b;
        this.b = jn5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jn5 jn5Var = this.b;
        switch (b) {
            case 0:
                jn5Var.d = null;
                ya5 ya5Var = new ya5(this, (byte) 14);
                jn5Var.e = ya5Var;
                bm.h3(ya5Var, jn5Var.w);
                return;
            default:
                jn5Var.setVisibility(4);
                jn5Var.c = null;
                jn5Var.d = null;
                return;
        }
    }
}
