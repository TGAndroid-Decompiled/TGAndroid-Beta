package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jw5 extends AnimatorListenerAdapter {
    public final pp8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final ij9 e;
    public final kw5 f;

    public jw5(kw5 kw5Var, pp8 pp8Var, float f, e21 e21Var, boolean z, ij9 ij9Var) {
        this.f = kw5Var;
        this.a = pp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = ij9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        nj9 nj9Var;
        kw5 kw5Var = this.f;
        kw5Var.x = null;
        z98 z98Var = new z98(new pp8[]{this.a});
        oj9 oj9Var = kw5Var.a;
        z98Var.c = oj9Var.getCurrentColor();
        z98Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        z98Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = oj9Var.getCurrentColor();
        }
        b68 painting = oj9Var.getPainting();
        boolean z = this.d;
        painting.c(z98Var, currentColor, z, null);
        if (z && (nj9Var = oj9Var.a) != null) {
            nj9Var.Y();
        }
        ij9 ij9Var = this.e;
        if (ij9Var != null) {
            ij9Var.run();
        }
    }
}
