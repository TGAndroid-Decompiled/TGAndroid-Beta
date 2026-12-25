package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class obb extends AnimatorListenerAdapter {
    public final byte a;
    public final mj8 b;
    public final ndb c;

    public obb(ndb ndbVar, int i, mj8 mj8Var) {
        this.c = ndbVar;
        this.a = i;
        this.b = mj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        ndb ndbVar = this.c;
        ndbVar.O1();
        vbb vbbVar = ndbVar.a2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        vbbVar.setVisibility(i);
        vbb vbbVar2 = ndbVar.p2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        vbbVar2.setVisibility(i2);
        vbb vbbVar3 = ndbVar.y2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        vbbVar3.setVisibility(i3);
        vbb vbbVar4 = ndbVar.A2;
        if (b == 3) {
            i4 = 0;
        }
        vbbVar4.setVisibility(i4);
        ndbVar.F2();
        ndbVar.d3 = null;
        mj8 mj8Var = this.b;
        if (mj8Var != null) {
            mj8Var.run();
        }
    }
}
