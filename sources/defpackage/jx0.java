package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class jx0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public jx0(Object obj, int i, int i2, byte b) {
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
                ux0 ux0Var = (ux0) obj;
                ux0Var.T = lo2.f(1.0f, i3, i2);
                ux0Var.i();
                return;
            case 1:
                jd5 jd5Var = (jd5) obj;
                jd5Var.M = i3;
                jd5Var.N = i2;
                jd5Var.G.setColorFilter(new PorterDuffColorFilter(jd5Var.M, PorterDuff.Mode.MULTIPLY));
                jd5Var.F.setColor(jd5Var.M);
                jd5Var.r.setColor(jd5Var.N);
                jd5Var.K.d(lo2.o(jd5Var.N, 38));
                return;
            case 2:
                fe5 fe5Var = (fe5) obj;
                fe5Var.B0 = i3;
                fe5Var.C0 = i3;
                fe5Var.D0 = i2;
                fe5Var.T.setColor(i2);
                if (fe5Var.S > 0.0f) {
                    fe5Var.invalidate();
                    return;
                }
                return;
            case 3:
                uoa uoaVar = (uoa) obj;
                ona[] onaVarArr = uoaVar.n0;
                uoaVar.M1.e();
                uoaVar.r1 = false;
                int[] iArr = uoaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < onaVarArr.length; i4++) {
                    ona onaVar = onaVarArr[i4];
                    if (onaVar != null && onaVar.h != null && (((i = onaVar.F) == 0 || uoa.j0(i)) && (adapter = onaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            uoaVar.w1[0].g(false);
                        }
                        onaVarArr[i4].x.x1(iArr[i3]);
                        onaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            ol.W3(onaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        onaVarArr[i4].n.setVisibility(8);
                    }
                }
                uoaVar.e1();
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
