package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l1b extends AnimatorListenerAdapter {
    public final byte a;
    public final lb8 b;
    public final h3b c;

    public l1b(h3b h3bVar, int i, lb8 lb8Var) {
        this.c = h3bVar;
        this.a = i;
        this.b = lb8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        h3b h3bVar = this.c;
        h3bVar.J1();
        r1b r1bVar = h3bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        r1bVar.setVisibility(i);
        r1b r1bVar2 = h3bVar.j2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        r1bVar2.setVisibility(i2);
        r1b r1bVar3 = h3bVar.s2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        r1bVar3.setVisibility(i3);
        r1b r1bVar4 = h3bVar.u2;
        if (b == 3) {
            i4 = 0;
        }
        r1bVar4.setVisibility(i4);
        h3bVar.x2();
        h3bVar.U2 = null;
        lb8 lb8Var = this.b;
        if (lb8Var != null) {
            lb8Var.run();
        }
    }
}
