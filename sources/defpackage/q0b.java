package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q0b extends AnimatorListenerAdapter {
    public final byte a;
    public final ga8 b;
    public final m2b c;

    public q0b(m2b m2bVar, int i, ga8 ga8Var) {
        this.c = m2bVar;
        this.a = i;
        this.b = ga8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        m2b m2bVar = this.c;
        m2bVar.J1();
        w0b w0bVar = m2bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        w0bVar.setVisibility(i);
        w0b w0bVar2 = m2bVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        w0bVar2.setVisibility(i2);
        w0b w0bVar3 = m2bVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        w0bVar3.setVisibility(i3);
        w0b w0bVar4 = m2bVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        w0bVar4.setVisibility(i4);
        m2bVar.w2();
        m2bVar.T2 = null;
        ga8 ga8Var = this.b;
        if (ga8Var != null) {
            ga8Var.run();
        }
    }
}
