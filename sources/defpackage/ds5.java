package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ds5 extends AnimatorListenerAdapter {
    public final fk8 a;
    public final float b;
    public final w01 c;
    public final boolean d;
    public final yd9 e;
    public final es5 f;

    public ds5(es5 es5Var, fk8 fk8Var, float f, w01 w01Var, boolean z, yd9 yd9Var) {
        this.f = es5Var;
        this.a = fk8Var;
        this.b = f;
        this.c = w01Var;
        this.d = z;
        this.e = yd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        de9 de9Var;
        es5 es5Var = this.f;
        es5Var.x = null;
        o48 o48Var = new o48(new fk8[]{this.a});
        ee9 ee9Var = es5Var.a;
        o48Var.c = ee9Var.getCurrentColor();
        o48Var.d = this.b * 1.0f;
        w01 w01Var = this.c;
        o48Var.e = w01Var;
        w01Var.getClass();
        if (w01Var instanceof s01) {
            currentColor = -1;
        } else {
            currentColor = ee9Var.getCurrentColor();
        }
        r08 painting = ee9Var.getPainting();
        boolean z = this.d;
        painting.c(o48Var, currentColor, z, null);
        if (z && (de9Var = ee9Var.a) != null) {
            de9Var.x();
        }
        yd9 yd9Var = this.e;
        if (yd9Var != null) {
            yd9Var.run();
        }
    }
}
