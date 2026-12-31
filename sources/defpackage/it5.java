package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class it5 extends AnimatorListenerAdapter {
    public final fm8 a;
    public final float b;
    public final c21 c;
    public final boolean d;
    public final we9 e;
    public final jt5 f;

    public it5(jt5 jt5Var, fm8 fm8Var, float f, c21 c21Var, boolean z, we9 we9Var) {
        this.f = jt5Var;
        this.a = fm8Var;
        this.b = f;
        this.c = c21Var;
        this.d = z;
        this.e = we9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        bf9 bf9Var;
        jt5 jt5Var = this.f;
        jt5Var.x = null;
        e78 e78Var = new e78(new fm8[]{this.a});
        cf9 cf9Var = jt5Var.a;
        e78Var.c = cf9Var.getCurrentColor();
        e78Var.d = this.b * 1.0f;
        c21 c21Var = this.c;
        e78Var.e = c21Var;
        c21Var.getClass();
        if (c21Var instanceof y11) {
            currentColor = -1;
        } else {
            currentColor = cf9Var.getCurrentColor();
        }
        q38 painting = cf9Var.getPainting();
        boolean z = this.d;
        painting.c(e78Var, currentColor, z, null);
        if (z && (bf9Var = cf9Var.a) != null) {
            bf9Var.B1();
        }
        we9 we9Var = this.e;
        if (we9Var != null) {
            we9Var.run();
        }
    }
}
