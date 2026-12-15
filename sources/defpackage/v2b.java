package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v2b extends AnimatorListenerAdapter {
    public final byte a;
    public final kc8 b;
    public final v4b c;

    public v2b(v4b v4bVar, int i, kc8 kc8Var) {
        this.c = v4bVar;
        this.a = i;
        this.b = kc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        v4b v4bVar = this.c;
        v4bVar.L1();
        d3b d3bVar = v4bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        d3bVar.setVisibility(i);
        d3b d3bVar2 = v4bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        d3bVar2.setVisibility(i2);
        d3b d3bVar3 = v4bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        d3bVar3.setVisibility(i3);
        d3b d3bVar4 = v4bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        d3bVar4.setVisibility(i4);
        v4bVar.y2();
        v4bVar.X2 = null;
        kc8 kc8Var = this.b;
        if (kc8Var != null) {
            kc8Var.run();
        }
    }
}
