package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q4b extends AnimatorListenerAdapter {
    public final byte a;
    public final n68 b;
    public final o6b c;

    public q4b(o6b o6bVar, int i, n68 n68Var) {
        this.c = o6bVar;
        this.a = i;
        this.b = n68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        o6b o6bVar = this.c;
        o6bVar.O1();
        x4b x4bVar = o6bVar.X1;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        x4bVar.setVisibility(i);
        x4b x4bVar2 = o6bVar.m2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        x4bVar2.setVisibility(i2);
        x4b x4bVar3 = o6bVar.v2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        x4bVar3.setVisibility(i3);
        x4b x4bVar4 = o6bVar.x2;
        if (b == 3) {
            i4 = 0;
        }
        x4bVar4.setVisibility(i4);
        o6bVar.F2();
        o6bVar.a3 = null;
        n68 n68Var = this.b;
        if (n68Var != null) {
            n68Var.run();
        }
    }
}
