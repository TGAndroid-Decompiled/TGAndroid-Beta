package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sw5 extends AnimatorListenerAdapter {
    public final zq8 a;
    public final float b;
    public final o21 c;
    public final boolean d;
    public final gk9 e;
    public final tw5 f;

    public sw5(tw5 tw5Var, zq8 zq8Var, float f, o21 o21Var, boolean z, gk9 gk9Var) {
        this.f = tw5Var;
        this.a = zq8Var;
        this.b = f;
        this.c = o21Var;
        this.d = z;
        this.e = gk9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        lk9 lk9Var;
        tw5 tw5Var = this.f;
        tw5Var.x = null;
        ub8 ub8Var = new ub8(new zq8[]{this.a});
        mk9 mk9Var = tw5Var.a;
        ub8Var.c = mk9Var.getCurrentColor();
        ub8Var.d = this.b * 1.0f;
        o21 o21Var = this.c;
        ub8Var.e = o21Var;
        o21Var.getClass();
        if (o21Var instanceof k21) {
            currentColor = -1;
        } else {
            currentColor = mk9Var.getCurrentColor();
        }
        a88 painting = mk9Var.getPainting();
        boolean z = this.d;
        painting.c(ub8Var, currentColor, z, null);
        if (z && (lk9Var = mk9Var.a) != null) {
            lk9Var.q0();
        }
        gk9 gk9Var = this.e;
        if (gk9Var != null) {
            gk9Var.run();
        }
    }
}
