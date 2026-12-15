package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mw5 extends AnimatorListenerAdapter {
    public final sp8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final lj9 e;
    public final nw5 f;

    public mw5(nw5 nw5Var, sp8 sp8Var, float f, e21 e21Var, boolean z, lj9 lj9Var) {
        this.f = nw5Var;
        this.a = sp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = lj9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        qj9 qj9Var;
        nw5 nw5Var = this.f;
        nw5Var.x = null;
        ca8 ca8Var = new ca8(new sp8[]{this.a});
        rj9 rj9Var = nw5Var.a;
        ca8Var.c = rj9Var.getCurrentColor();
        ca8Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        ca8Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = rj9Var.getCurrentColor();
        }
        e68 painting = rj9Var.getPainting();
        boolean z = this.d;
        painting.c(ca8Var, currentColor, z, null);
        if (z && (qj9Var = rj9Var.a) != null) {
            qj9Var.Y();
        }
        lj9 lj9Var = this.e;
        if (lj9Var != null) {
            lj9Var.run();
        }
    }
}
