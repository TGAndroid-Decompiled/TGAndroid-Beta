package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uya extends AnimatorListenerAdapter {
    public final byte a;
    public final r88 b;
    public final q0b c;

    public uya(q0b q0bVar, int i, r88 r88Var) {
        this.c = q0bVar;
        this.a = i;
        this.b = r88Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        q0b q0bVar = this.c;
        q0bVar.J1();
        aza azaVar = q0bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        azaVar.setVisibility(i);
        aza azaVar2 = q0bVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        azaVar2.setVisibility(i2);
        aza azaVar3 = q0bVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        azaVar3.setVisibility(i3);
        aza azaVar4 = q0bVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        azaVar4.setVisibility(i4);
        q0bVar.w2();
        q0bVar.T2 = null;
        r88 r88Var = this.b;
        if (r88Var != null) {
            r88Var.run();
        }
    }
}
