package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vr5 extends AnimatorListenerAdapter {
    public final hj8 a;
    public final float b;
    public final v11 c;
    public final boolean d;
    public final bd9 e;
    public final wr5 f;

    public vr5(wr5 wr5Var, hj8 hj8Var, float f, v11 v11Var, boolean z, bd9 bd9Var) {
        this.f = wr5Var;
        this.a = hj8Var;
        this.b = f;
        this.c = v11Var;
        this.d = z;
        this.e = bd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        gd9 gd9Var;
        wr5 wr5Var = this.f;
        wr5Var.x = null;
        r38 r38Var = new r38(new hj8[]{this.a});
        hd9 hd9Var = wr5Var.a;
        r38Var.c = hd9Var.getCurrentColor();
        r38Var.d = this.b * 1.0f;
        v11 v11Var = this.c;
        r38Var.e = v11Var;
        v11Var.getClass();
        if (v11Var instanceof r11) {
            currentColor = -1;
        } else {
            currentColor = hd9Var.getCurrentColor();
        }
        wz7 painting = hd9Var.getPainting();
        boolean z = this.d;
        painting.c(r38Var, currentColor, z, null);
        if (z && (gd9Var = hd9Var.a) != null) {
            gd9Var.x();
        }
        bd9 bd9Var = this.e;
        if (bd9Var != null) {
            bd9Var.run();
        }
    }
}
