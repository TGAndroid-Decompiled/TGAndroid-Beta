package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class ux0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public ux0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        lg9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                fy0Var.T = hp2.f(1.0f, i3, i2);
                fy0Var.h();
                return;
            case 1:
                cg5 cg5Var = (cg5) obj;
                cg5Var.M = i3;
                cg5Var.N = i2;
                cg5Var.G.setColorFilter(new PorterDuffColorFilter(cg5Var.M, PorterDuff.Mode.MULTIPLY));
                cg5Var.F.setColor(cg5Var.M);
                cg5Var.r.setColor(cg5Var.N);
                cg5Var.K.d(hp2.o(cg5Var.N, 38));
                return;
            case 2:
                yg5 yg5Var = (yg5) obj;
                yg5Var.B0 = i3;
                yg5Var.C0 = i3;
                yg5Var.D0 = i2;
                yg5Var.T.setColor(i2);
                if (yg5Var.S > 0.0f) {
                    yg5Var.invalidate();
                    return;
                }
                return;
            case 3:
                tsa tsaVar = (tsa) obj;
                nra[] nraVarArr = tsaVar.n0;
                tsaVar.M1.e();
                tsaVar.r1 = false;
                int[] iArr = tsaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < nraVarArr.length; i4++) {
                    nra nraVar = nraVarArr[i4];
                    if (nraVar != null && nraVar.h != null && (((i = nraVar.F) == 0 || tsa.m0(i)) && (adapter = nraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            tsaVar.w1[0].g(false);
                        }
                        nraVarArr[i4].x.x1(iArr[i3]);
                        nraVarArr[i4].h.d0();
                        if (adapter.b() == b2) {
                            bm.Y3(nraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        nraVarArr[i4].n.setVisibility(8);
                    }
                }
                tsaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((zlb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
