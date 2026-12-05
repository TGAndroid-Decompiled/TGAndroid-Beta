package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h0b extends AnimatorListenerAdapter {
    public final byte a;
    public final z98 b;
    public final d2b c;

    public h0b(d2b d2bVar, int i, z98 z98Var) {
        this.c = d2bVar;
        this.a = i;
        this.b = z98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        d2b d2bVar = this.c;
        d2bVar.J1();
        n0b n0bVar = d2bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        n0bVar.setVisibility(i);
        n0b n0bVar2 = d2bVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        n0bVar2.setVisibility(i2);
        n0b n0bVar3 = d2bVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        n0bVar3.setVisibility(i3);
        n0b n0bVar4 = d2bVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        n0bVar4.setVisibility(i4);
        d2bVar.w2();
        d2bVar.T2 = null;
        z98 z98Var = this.b;
        if (z98Var != null) {
            z98Var.run();
        }
    }
}
