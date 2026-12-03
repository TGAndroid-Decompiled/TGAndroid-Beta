package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vt5 extends AnimatorListenerAdapter {
    public final bm8 a;
    public final float b;
    public final u11 c;
    public final boolean d;
    public final tf9 e;
    public final wt5 f;

    public vt5(wt5 wt5Var, bm8 bm8Var, float f, u11 u11Var, boolean z, tf9 tf9Var) {
        this.f = wt5Var;
        this.a = bm8Var;
        this.b = f;
        this.c = u11Var;
        this.d = z;
        this.e = tf9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        yf9 yf9Var;
        wt5 wt5Var = this.f;
        wt5Var.x = null;
        j68 j68Var = new j68(new bm8[]{this.a});
        zf9 zf9Var = wt5Var.a;
        j68Var.c = zf9Var.getCurrentColor();
        j68Var.d = this.b * 1.0f;
        u11 u11Var = this.c;
        j68Var.e = u11Var;
        u11Var.getClass();
        if (u11Var instanceof q11) {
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
