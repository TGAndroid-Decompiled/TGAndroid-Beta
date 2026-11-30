package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ova extends AnimatorListenerAdapter {
    public final byte a;
    public final q58 b;
    public final kxa c;

    public ova(kxa kxaVar, int i, q58 q58Var) {
        this.c = kxaVar;
        this.a = i;
        this.b = q58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        int i2;
        int i3;
        kxa kxaVar = this.c;
        kxaVar.P1();
        uva uvaVar = kxaVar.b2;
        int i4 = 8;
        byte b = this.a;
        if (b == 0) {
            i = 0;
        } else {
            i = 8;
        }
        uvaVar.setVisibility(i);
        uva uvaVar2 = kxaVar.n2;
        if (b == 1) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        uvaVar2.setVisibility(i2);
        uva uvaVar3 = kxaVar.w2;
        if (b == 2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        uvaVar3.setVisibility(i3);
        uva uvaVar4 = kxaVar.y2;
        if (b == 3) {
            i4 = 0;
        }
        uvaVar4.setVisibility(i4);
        kxaVar.C2();
        kxaVar.X2 = null;
        q58 q58Var = this.b;
        if (q58Var != null) {
            q58Var.run();
        }
    }
}
