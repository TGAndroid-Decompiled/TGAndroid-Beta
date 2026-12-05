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
        yd9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                vx0 vx0Var = (vx0) obj;
                vx0Var.T = mo2.f(1.0f, i3, i2);
                vx0Var.h();
                return;
            case 1:
                sd5 sd5Var = (sd5) obj;
                sd5Var.M = i3;
                sd5Var.N = i2;
                sd5Var.G.setColorFilter(new PorterDuffColorFilter(sd5Var.M, PorterDuff.Mode.MULTIPLY));
                sd5Var.F.setColor(sd5Var.M);
                sd5Var.r.setColor(sd5Var.N);
                sd5Var.K.d(mo2.o(sd5Var.N, 38));
                return;
            case 2:
                ne5 ne5Var = (ne5) obj;
                ne5Var.B0 = i3;
                ne5Var.C0 = i3;
                ne5Var.D0 = i2;
                ne5Var.T.setColor(i2);
                if (ne5Var.S > 0.0f) {
                    ne5Var.invalidate();
                    return;
                }
                return;
            case 3:
                bqa bqaVar = (bqa) obj;
                xoa[] xoaVarArr = bqaVar.n0;
                bqaVar.M1.e();
                bqaVar.r1 = false;
                int[] iArr = bqaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < xoaVarArr.length; i4++) {
                    xoa xoaVar = xoaVarArr[i4];
                    if (xoaVar != null && xoaVar.h != null && (((i = xoaVar.F) == 0 || bqa.m0(i)) && (adapter = xoaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            bqaVar.w1[0].g(false);
                        }
                        xoaVarArr[i4].x.x1(iArr[i3]);
                        xoaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            pl.X3(xoaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        xoaVarArr[i4].n.setVisibility(8);
                    }
                }
                bqaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((bjb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
