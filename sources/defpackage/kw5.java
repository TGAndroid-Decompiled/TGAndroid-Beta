package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kw5 extends AnimatorListenerAdapter {
    public final qp8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final jj9 e;
    public final lw5 f;

    public kw5(lw5 lw5Var, qp8 qp8Var, float f, e21 e21Var, boolean z, jj9 jj9Var) {
        this.f = lw5Var;
        this.a = qp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = jj9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        oj9 oj9Var;
        lw5 lw5Var = this.f;
        lw5Var.x = null;
        aa8 aa8Var = new aa8(new qp8[]{this.a});
        pj9 pj9Var = lw5Var.a;
        aa8Var.c = pj9Var.getCurrentColor();
        aa8Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        aa8Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = pj9Var.getCurrentColor();
        }
        c68 painting = pj9Var.getPainting();
        boolean z = this.d;
        painting.c(aa8Var, currentColor, z, null);
        if (z && (oj9Var = pj9Var.a) != null) {
            oj9Var.Y();
        }
        jj9 jj9Var = this.e;
        if (jj9Var != null) {
            jj9Var.run();
        }
    }
}
