package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mv5 extends AnimatorListenerAdapter {
    public final mo8 a;
    public final float b;
    public final e21 c;
    public final boolean d;
    public final di9 e;
    public final nv5 f;

    public mv5(nv5 nv5Var, mo8 mo8Var, float f, e21 e21Var, boolean z, di9 di9Var) {
        this.f = nv5Var;
        this.a = mo8Var;
        this.b = f;
        this.c = e21Var;
        this.d = z;
        this.e = di9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        ii9 ii9Var;
        nv5 nv5Var = this.f;
        nv5Var.x = null;
        u88 u88Var = new u88(new mo8[]{this.a});
        ji9 ji9Var = nv5Var.a;
        u88Var.c = ji9Var.getCurrentColor();
        u88Var.d = this.b * 1.0f;
        e21 e21Var = this.c;
        u88Var.e = e21Var;
        e21Var.getClass();
        if (e21Var instanceof a21) {
            currentColor = -1;
        } else {
            currentColor = ji9Var.getCurrentColor();
        }
        x48 painting = ji9Var.getPainting();
        boolean z = this.d;
        painting.c(u88Var, currentColor, z, null);
        if (z && (ii9Var = ji9Var.a) != null) {
            ii9Var.K();
        }
        di9 di9Var = this.e;
        if (di9Var != null) {
            di9Var.run();
        }
    }
}
