package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d1b extends AnimatorListenerAdapter {
    public final byte a;
    public final dc8 b;
    public final c3b c;

    public d1b(c3b c3bVar, int i, dc8 dc8Var) {
        this.c = c3bVar;
        this.a = i;
        this.b = dc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        c3b c3bVar = this.c;
        c3bVar.O1();
        l1b l1bVar = c3bVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        l1bVar.setVisibility(i);
        l1b l1bVar2 = c3bVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        l1bVar2.setVisibility(i2);
        l1b l1bVar3 = c3bVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        l1bVar3.setVisibility(i3);
        l1b l1bVar4 = c3bVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        l1bVar4.setVisibility(i4);
        c3bVar.F2();
        c3bVar.d3 = null;
        dc8 dc8Var = this.b;
        if (dc8Var != null) {
            dc8Var.run();
        }
    }
}
