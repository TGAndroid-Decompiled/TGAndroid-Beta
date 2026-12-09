package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nv5 extends AnimatorListenerAdapter {
    public final wo8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final mi9 e;
    public final ov5 f;

    public nv5(ov5 ov5Var, wo8 wo8Var, float f, e21 e21Var, boolean z, mi9 mi9Var) {
        this.f = ov5Var;
        this.a = wo8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = mi9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        ri9 ri9Var;
        ov5 ov5Var = this.f;
        ov5Var.x = null;
        e98 e98Var = new e98(new wo8[]{this.a});
        si9 si9Var = ov5Var.a;
        e98Var.c = si9Var.getCurrentColor();
        e98Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        e98Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = si9Var.getCurrentColor();
        }
        i58 painting = si9Var.getPainting();
        boolean z = this.d;
        painting.c(e98Var, currentColor, z, null);
        if (z && (ri9Var = si9Var.a) != null) {
            ri9Var.R();
        }
        mi9 mi9Var = this.e;
        if (mi9Var != null) {
            mi9Var.run();
        }
    }
}
