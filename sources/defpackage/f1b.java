package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f1b extends AnimatorListenerAdapter {
    public final byte a;
    public final cb8 b;
    public final d3b c;

    public f1b(d3b d3bVar, int i, cb8 cb8Var) {
        this.c = d3bVar;
        this.a = i;
        this.b = cb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        d3b d3bVar = this.c;
        d3bVar.L1();
        m1b m1bVar = d3bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        m1bVar.setVisibility(i);
        m1b m1bVar2 = d3bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        m1bVar2.setVisibility(i2);
        m1b m1bVar3 = d3bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        m1bVar3.setVisibility(i3);
        m1b m1bVar4 = d3bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        m1bVar4.setVisibility(i4);
        d3bVar.z2();
        d3bVar.X2 = null;
        cb8 cb8Var = this.b;
        if (cb8Var != null) {
            cb8Var.run();
        }
    }
}
