package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g26 extends AnimatorListenerAdapter {
    public final rx8 a;
    public final float b;
    public final p31 c;
    public final boolean d;
    public final tr9 e;
    public final h26 f;

    public g26(h26 h26Var, rx8 rx8Var, float f, p31 p31Var, boolean z, tr9 tr9Var) {
        this.f = h26Var;
        this.a = rx8Var;
        this.b = f;
        this.c = p31Var;
        this.d = z;
        this.e = tr9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        yr9 yr9Var;
        h26 h26Var = this.f;
        h26Var.x = null;
        ai8 ai8Var = new ai8(new rx8[]{this.a});
        zr9 zr9Var = h26Var.a;
        ai8Var.c = zr9Var.getCurrentColor();
        ai8Var.d = this.b * 1.0f;
        p31 p31Var = this.c;
        ai8Var.e = p31Var;
        p31Var.getClass();
        if (p31Var instanceof l31) {
            currentColor = -1;
        } else {
            currentColor = zr9Var.getCurrentColor();
        }
        ce8 painting = zr9Var.getPainting();
        boolean z = this.d;
        painting.c(ai8Var, currentColor, z, null);
        if (z && (yr9Var = zr9Var.a) != null) {
            yr9Var.B0();
        }
        tr9 tr9Var = this.e;
        if (tr9Var != null) {
            tr9Var.run();
        }
    }
}
