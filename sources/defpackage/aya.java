package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class aya extends AnimatorListenerAdapter {
    public final byte a;
    public final a88 b;
    public final wza c;

    public aya(wza wzaVar, int i, a88 a88Var) {
        this.c = wzaVar;
        this.a = i;
        this.b = a88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        wza wzaVar = this.c;
        wzaVar.J1();
        gya gyaVar = wzaVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        gyaVar.setVisibility(i);
        gya gyaVar2 = wzaVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        gyaVar2.setVisibility(i2);
        gya gyaVar3 = wzaVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        gyaVar3.setVisibility(i3);
        gya gyaVar4 = wzaVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        gyaVar4.setVisibility(i4);
        wzaVar.w2();
        wzaVar.T2 = null;
        a88 a88Var = this.b;
        if (a88Var != null) {
            a88Var.run();
        }
    }
}
