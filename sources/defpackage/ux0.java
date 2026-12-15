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
        fg9 adapter;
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
                xf5 xf5Var = (xf5) obj;
                xf5Var.M = i3;
                xf5Var.N = i2;
                xf5Var.G.setColorFilter(new PorterDuffColorFilter(xf5Var.M, PorterDuff.Mode.MULTIPLY));
                xf5Var.F.setColor(xf5Var.M);
                xf5Var.r.setColor(xf5Var.N);
                xf5Var.K.d(hp2.o(xf5Var.N, 38));
                return;
            case 2:
                tg5 tg5Var = (tg5) obj;
                tg5Var.B0 = i3;
                tg5Var.C0 = i3;
                tg5Var.D0 = i2;
                tg5Var.T.setColor(i2);
                if (tg5Var.S > 0.0f) {
                    tg5Var.invalidate();
                    return;
                }
                return;
            case 3:
                nsa nsaVar = (nsa) obj;
                gra[] graVarArr = nsaVar.n0;
                nsaVar.M1.e();
                nsaVar.r1 = false;
                int[] iArr = nsaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < graVarArr.length; i4++) {
                    gra graVar = graVarArr[i4];
                    if (graVar != null && graVar.h != null && (((i = graVar.F) == 0 || nsa.m0(i)) && (adapter = graVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            nsaVar.w1[0].g(false);
                        }
                        graVarArr[i4].x.x1(iArr[i3]);
                        graVarArr[i4].h.d0();
                        if (adapter.b() == b2) {
                            bm.Y3(graVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        graVarArr[i4].n.setVisibility(8);
                    }
                }
                nsaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((nlb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
