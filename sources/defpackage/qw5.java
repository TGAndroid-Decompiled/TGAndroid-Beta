package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qw5 extends AnimatorListenerAdapter {
    public final hp8 a;
    public final float b;
    public final n21 c;
    public final boolean d;
    public final oi9 e;
    public final rw5 f;

    public qw5(rw5 rw5Var, hp8 hp8Var, float f, n21 n21Var, boolean z, oi9 oi9Var) {
        this.f = rw5Var;
        this.a = hp8Var;
        this.b = f;
        this.c = n21Var;
        this.d = z;
        this.e = oi9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        ti9 ti9Var;
        rw5 rw5Var = this.f;
        rw5Var.x = null;
        ca8 ca8Var = new ca8(new hp8[]{this.a});
        ui9 ui9Var = rw5Var.a;
        ca8Var.c = ui9Var.getCurrentColor();
        ca8Var.d = this.b * 1.0f;
        n21 n21Var = this.c;
        ca8Var.e = n21Var;
        n21Var.getClass();
        if (n21Var instanceof j21) {
            currentColor = -1;
        } else {
            currentColor = ui9Var.getCurrentColor();
        }
        i68 painting = ui9Var.getPainting();
        boolean z = this.d;
        painting.c(ca8Var, currentColor, z, null);
        if (z && (ti9Var = ui9Var.a) != null) {
            ti9Var.z0();
        }
        oi9 oi9Var = this.e;
        if (oi9Var != null) {
            oi9Var.run();
        }
    }
}
