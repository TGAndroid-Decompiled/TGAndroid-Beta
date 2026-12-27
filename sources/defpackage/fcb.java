package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fcb extends AnimatorListenerAdapter {
    public final byte a;
    public final vc8 b;
    public final geb c;

    public fcb(geb gebVar, int i, vc8 vc8Var) {
        this.c = gebVar;
        this.a = i;
        this.b = vc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        geb gebVar = this.c;
        gebVar.O1();
        mcb mcbVar = gebVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        mcbVar.setVisibility(i);
        mcb mcbVar2 = gebVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        mcbVar2.setVisibility(i2);
        mcb mcbVar3 = gebVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        mcbVar3.setVisibility(i3);
        mcb mcbVar4 = gebVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        mcbVar4.setVisibility(i4);
        gebVar.F2();
        gebVar.d3 = null;
        vc8 vc8Var = this.b;
        if (vc8Var != null) {
            vc8Var.run();
        }
    }
}
