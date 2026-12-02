package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ut5 extends AnimatorListenerAdapter {
    public final bm8 a;
    public final float b;
    public final t11 c;
    public final boolean d;
    public final tf9 e;
    public final vt5 f;

    public ut5(vt5 vt5Var, bm8 bm8Var, float f, t11 t11Var, boolean z, tf9 tf9Var) {
        this.f = vt5Var;
        this.a = bm8Var;
        this.b = f;
        this.c = t11Var;
        this.d = z;
        this.e = tf9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        yf9 yf9Var;
        vt5 vt5Var = this.f;
        vt5Var.x = null;
        j68 j68Var = new j68(new bm8[]{this.a});
        zf9 zf9Var = vt5Var.a;
        j68Var.c = zf9Var.getCurrentColor();
        j68Var.d = this.b * 1.0f;
        t11 t11Var = this.c;
        j68Var.e = t11Var;
        t11Var.getClass();
        if (t11Var instanceof p11) {
            currentColor = -1;
        } else {
            currentColor = zf9Var.getCurrentColor();
        }
        m28 painting = zf9Var.getPainting();
        boolean z = this.d;
        painting.c(j68Var, currentColor, z, null);
        if (z && (yf9Var = zf9Var.a) != null) {
            yf9Var.B();
        }
        tf9 tf9Var = this.e;
        if (tf9Var != null) {
            tf9Var.run();
        }
    }
}
