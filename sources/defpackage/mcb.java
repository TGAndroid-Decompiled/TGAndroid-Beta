package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mcb extends AnimatorListenerAdapter {
    public final byte a;
    public final ad8 b;
    public final meb c;

    public mcb(meb mebVar, int i, ad8 ad8Var) {
        this.c = mebVar;
        this.a = i;
        this.b = ad8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        meb mebVar = this.c;
        mebVar.O1();
        tcb tcbVar = mebVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        tcbVar.setVisibility(i);
        tcb tcbVar2 = mebVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        tcbVar2.setVisibility(i2);
        tcb tcbVar3 = mebVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        tcbVar3.setVisibility(i3);
        tcb tcbVar4 = mebVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        tcbVar4.setVisibility(i4);
        mebVar.F2();
        mebVar.d3 = null;
        ad8 ad8Var = this.b;
        if (ad8Var != null) {
            ad8Var.run();
        }
    }
}
