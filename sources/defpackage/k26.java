package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k26 extends AnimatorListenerAdapter {
    public final ww8 a;
    public final float b;
    public final t31 c;
    public final boolean d;
    public final zq9 e;
    public final l26 f;

    public k26(l26 l26Var, ww8 ww8Var, float f, t31 t31Var, boolean z, zq9 zq9Var) {
        this.f = l26Var;
        this.a = ww8Var;
        this.b = f;
        this.c = t31Var;
        this.d = z;
        this.e = zq9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        er9 er9Var;
        l26 l26Var = this.f;
        l26Var.x = null;
        fh8 fh8Var = new fh8(new ww8[]{this.a});
        fr9 fr9Var = l26Var.a;
        fh8Var.c = fr9Var.getCurrentColor();
        fh8Var.d = this.b * 1.0f;
        t31 t31Var = this.c;
        fh8Var.e = t31Var;
        t31Var.getClass();
        if (t31Var instanceof p31) {
            currentColor = -1;
        } else {
            currentColor = fr9Var.getCurrentColor();
        }
        hd8 painting = fr9Var.getPainting();
        boolean z = this.d;
        painting.c(fh8Var, currentColor, z, null);
        if (z && (er9Var = fr9Var.a) != null) {
            er9Var.j0();
        }
        zq9 zq9Var = this.e;
        if (zq9Var != null) {
            zq9Var.run();
        }
    }
}
