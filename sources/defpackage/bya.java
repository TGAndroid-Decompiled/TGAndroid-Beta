package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bya extends AnimatorListenerAdapter {
    public final byte a;
    public final b88 b;
    public final xza c;

    public bya(xza xzaVar, int i, b88 b88Var) {
        this.c = xzaVar;
        this.a = i;
        this.b = b88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        xza xzaVar = this.c;
        xzaVar.J1();
        hya hyaVar = xzaVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        hyaVar.setVisibility(i);
        hya hyaVar2 = xzaVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        hyaVar2.setVisibility(i2);
        hya hyaVar3 = xzaVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        hyaVar3.setVisibility(i3);
        hya hyaVar4 = xzaVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        hyaVar4.setVisibility(i4);
        xzaVar.w2();
        xzaVar.T2 = null;
        b88 b88Var = this.b;
        if (b88Var != null) {
            b88Var.run();
        }
    }
}
