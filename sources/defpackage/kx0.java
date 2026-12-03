package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class kx0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public kx0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        sc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                vx0 vx0Var = (vx0) obj;
                vx0Var.T = mo2.f(1.0f, i3, i2);
                vx0Var.i();
                return;
            case 1:
                kd5 kd5Var = (kd5) obj;
                kd5Var.M = i3;
                kd5Var.N = i2;
                kd5Var.G.setColorFilter(new PorterDuffColorFilter(kd5Var.M, PorterDuff.Mode.MULTIPLY));
                kd5Var.F.setColor(kd5Var.M);
                kd5Var.r.setColor(kd5Var.N);
                kd5Var.K.d(mo2.o(kd5Var.N, 38));
                return;
            case 2:
                ge5 ge5Var = (ge5) obj;
                ge5Var.B0 = i3;
                ge5Var.C0 = i3;
                ge5Var.D0 = i2;
                ge5Var.T.setColor(i2);
                if (ge5Var.S > 0.0f) {
                    ge5Var.invalidate();
                    return;
                }
                return;
            case 3:
                uoa uoaVar = (uoa) obj;
                pna[] pnaVarArr = uoaVar.n0;
                uoaVar.M1.e();
                uoaVar.r1 = false;
                int[] iArr = uoaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < pnaVarArr.length; i4++) {
                    pna pnaVar = pnaVarArr[i4];
                    if (pnaVar != null && pnaVar.h != null && (((i = pnaVar.F) == 0 || uoa.m0(i)) && (adapter = pnaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            uoaVar.w1[0].g(false);
                        }
                        pnaVarArr[i4].x.x1(iArr[i3]);
                        pnaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            pl.X3(pnaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        pnaVarArr[i4].n.setVisibility(8);
                    }
                }
                uoaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((ohb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
