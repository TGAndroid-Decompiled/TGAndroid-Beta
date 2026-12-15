package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p2b extends AnimatorListenerAdapter {
    public final byte a;
    public final ec8 b;
    public final p4b c;

    public p2b(p4b p4bVar, int i, ec8 ec8Var) {
        this.c = p4bVar;
        this.a = i;
        this.b = ec8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        p4b p4bVar = this.c;
        p4bVar.L1();
        x2b x2bVar = p4bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        x2bVar.setVisibility(i);
        x2b x2bVar2 = p4bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        x2bVar2.setVisibility(i2);
        x2b x2bVar3 = p4bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        x2bVar3.setVisibility(i3);
        x2b x2bVar4 = p4bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        x2bVar4.setVisibility(i4);
        p4bVar.y2();
        p4bVar.X2 = null;
        ec8 ec8Var = this.b;
        if (ec8Var != null) {
            ec8Var.run();
        }
    }
}
