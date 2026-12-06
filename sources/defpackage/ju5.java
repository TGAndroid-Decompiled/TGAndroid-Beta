package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ju5 extends AnimatorListenerAdapter {
    public final pn8 a;
    public final float b;
    public final z11 c;
    public final boolean d;
    public final jh9 e;
    public final ku5 f;

    public ju5(ku5 ku5Var, pn8 pn8Var, float f, z11 z11Var, boolean z, jh9 jh9Var) {
        this.f = ku5Var;
        this.a = pn8Var;
        this.b = f;
        this.c = z11Var;
        this.d = z;
        this.e = jh9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        oh9 oh9Var;
        ku5 ku5Var = this.f;
        ku5Var.x = null;
        z78 z78Var = new z78(new pn8[]{this.a});
        ph9 ph9Var = ku5Var.a;
        z78Var.c = ph9Var.getCurrentColor();
        z78Var.d = this.b * 1.0f;
        z11 z11Var = this.c;
        z78Var.e = z11Var;
        z11Var.getClass();
        if (z11Var instanceof v11) {
            currentColor = -1;
        } else {
            currentColor = ph9Var.getCurrentColor();
        }
        a48 painting = ph9Var.getPainting();
        boolean z = this.d;
        painting.c(z78Var, currentColor, z, null);
        if (z && (oh9Var = ph9Var.a) != null) {
            oh9Var.J();
        }
        jh9 jh9Var = this.e;
        if (jh9Var != null) {
            jh9Var.run();
        }
    }
}
