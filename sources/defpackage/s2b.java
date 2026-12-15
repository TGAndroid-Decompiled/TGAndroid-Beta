package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s2b extends AnimatorListenerAdapter {
    public final byte a;
    public final hc8 b;
    public final s4b c;

    public s2b(s4b s4bVar, int i, hc8 hc8Var) {
        this.c = s4bVar;
        this.a = i;
        this.b = hc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        s4b s4bVar = this.c;
        s4bVar.L1();
        a3b a3bVar = s4bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        a3bVar.setVisibility(i);
        a3b a3bVar2 = s4bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        a3bVar2.setVisibility(i2);
        a3b a3bVar3 = s4bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a3bVar3.setVisibility(i3);
        a3b a3bVar4 = s4bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        a3bVar4.setVisibility(i4);
        s4bVar.y2();
        s4bVar.X2 = null;
        hc8 hc8Var = this.b;
        if (hc8Var != null) {
            hc8Var.run();
        }
    }
}
