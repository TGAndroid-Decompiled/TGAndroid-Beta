package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t2b extends AnimatorListenerAdapter {
    public final byte a;
    public final ic8 b;
    public final t4b c;

    public t2b(t4b t4bVar, int i, ic8 ic8Var) {
        this.c = t4bVar;
        this.a = i;
        this.b = ic8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        t4b t4bVar = this.c;
        t4bVar.L1();
        b3b b3bVar = t4bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        b3bVar.setVisibility(i);
        b3b b3bVar2 = t4bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        b3bVar2.setVisibility(i2);
        b3b b3bVar3 = t4bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        b3bVar3.setVisibility(i3);
        b3b b3bVar4 = t4bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        b3bVar4.setVisibility(i4);
        t4bVar.y2();
        t4bVar.X2 = null;
        ic8 ic8Var = this.b;
        if (ic8Var != null) {
            ic8Var.run();
        }
    }
}
