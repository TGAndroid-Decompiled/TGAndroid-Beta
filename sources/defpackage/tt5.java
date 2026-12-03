package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tt5 extends AnimatorListenerAdapter {
    public final am8 a;
    public final float b;
    public final t11 c;
    public final boolean d;
    public final sf9 e;
    public final ut5 f;

    public tt5(ut5 ut5Var, am8 am8Var, float f, t11 t11Var, boolean z, sf9 sf9Var) {
        this.f = ut5Var;
        this.a = am8Var;
        this.b = f;
        this.c = t11Var;
        this.d = z;
        this.e = sf9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        xf9 xf9Var;
        ut5 ut5Var = this.f;
        ut5Var.x = null;
        i68 i68Var = new i68(new am8[]{this.a});
        yf9 yf9Var = ut5Var.a;
        i68Var.c = yf9Var.getCurrentColor();
        i68Var.d = this.b * 1.0f;
        t11 t11Var = this.c;
        i68Var.e = t11Var;
        t11Var.getClass();
        if (t11Var instanceof p11) {
            currentColor = -1;
        } else {
            currentColor = yf9Var.getCurrentColor();
        }
        l28 painting = yf9Var.getPainting();
        boolean z = this.d;
        painting.c(i68Var, currentColor, z, null);
        if (z && (xf9Var = yf9Var.a) != null) {
            xf9Var.B();
        }
        sf9 sf9Var = this.e;
        if (sf9Var != null) {
            sf9Var.run();
        }
    }
}
