package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class at5 extends AnimatorListenerAdapter {
    public final kl8 a;
    public final float b;
    public final h11 c;
    public final boolean d;
    public final cf9 e;
    public final bt5 f;

    public at5(bt5 bt5Var, kl8 kl8Var, float f, h11 h11Var, boolean z, cf9 cf9Var) {
        this.f = bt5Var;
        this.a = kl8Var;
        this.b = f;
        this.c = h11Var;
        this.d = z;
        this.e = cf9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        hf9 hf9Var;
        bt5 bt5Var = this.f;
        bt5Var.x = null;
        r58 r58Var = new r58(new kl8[]{this.a});
        if9 if9Var = bt5Var.a;
        r58Var.c = if9Var.getCurrentColor();
        r58Var.d = this.b * 1.0f;
        h11 h11Var = this.c;
        r58Var.e = h11Var;
        h11Var.getClass();
        if (h11Var instanceof d11) {
            currentColor = -1;
        } else {
            currentColor = if9Var.getCurrentColor();
        }
        v18 painting = if9Var.getPainting();
        boolean z = this.d;
        painting.c(r58Var, currentColor, z, null);
        if (z && (hf9Var = if9Var.a) != null) {
            hf9Var.v();
        }
        cf9 cf9Var = this.e;
        if (cf9Var != null) {
            cf9Var.run();
        }
    }
}
