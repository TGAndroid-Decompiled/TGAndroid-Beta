package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ewa extends AnimatorListenerAdapter {
    public final byte a;
    public final xw7 b;
    public final zxa c;

    public ewa(zxa zxaVar, int i, xw7 xw7Var) {
        this.c = zxaVar;
        this.a = i;
        this.b = xw7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        zxa zxaVar = this.c;
        zxaVar.P1();
        kwa kwaVar = zxaVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        kwaVar.setVisibility(i);
        kwa kwaVar2 = zxaVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        kwaVar2.setVisibility(i2);
        kwa kwaVar3 = zxaVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        kwaVar3.setVisibility(i3);
        kwa kwaVar4 = zxaVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        kwaVar4.setVisibility(i4);
        zxaVar.G2();
        zxaVar.d3 = null;
        xw7 xw7Var = this.b;
        if (xw7Var != null) {
            xw7Var.run();
        }
    }
}
