package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tya extends AnimatorListenerAdapter {
    public final byte a;
    public final q88 b;
    public final p0b c;

    public tya(p0b p0bVar, int i, q88 q88Var) {
        this.c = p0bVar;
        this.a = i;
        this.b = q88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        p0b p0bVar = this.c;
        p0bVar.J1();
        zya zyaVar = p0bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        zyaVar.setVisibility(i);
        zya zyaVar2 = p0bVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        zyaVar2.setVisibility(i2);
        zya zyaVar3 = p0bVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        zyaVar3.setVisibility(i3);
        zya zyaVar4 = p0bVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        zyaVar4.setVisibility(i4);
        p0bVar.w2();
        p0bVar.T2 = null;
        q88 q88Var = this.b;
        if (q88Var != null) {
            q88Var.run();
        }
    }
}
