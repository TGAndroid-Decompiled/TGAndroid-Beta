package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hw5 extends AnimatorListenerAdapter {
    public final mp8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final fj9 e;
    public final iw5 f;

    public hw5(iw5 iw5Var, mp8 mp8Var, float f, e21 e21Var, boolean z, fj9 fj9Var) {
        this.f = iw5Var;
        this.a = mp8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = fj9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        kj9 kj9Var;
        iw5 iw5Var = this.f;
        iw5Var.x = null;
        w98 w98Var = new w98(new mp8[]{this.a});
        lj9 lj9Var = iw5Var.a;
        w98Var.c = lj9Var.getCurrentColor();
        w98Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        w98Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = lj9Var.getCurrentColor();
        }
        y58 painting = lj9Var.getPainting();
        boolean z = this.d;
        painting.c(w98Var, currentColor, z, null);
        if (z && (kj9Var = lj9Var.a) != null) {
            kj9Var.Y();
        }
        fj9 fj9Var = this.e;
        if (fj9Var != null) {
            fj9Var.run();
        }
    }
}
