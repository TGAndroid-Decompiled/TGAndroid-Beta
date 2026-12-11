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
        df9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                fy0Var.T = vo2.f(1.0f, i3, i2);
                fy0Var.i();
                return;
            case 1:
                cf5 cf5Var = (cf5) obj;
                cf5Var.M = i3;
                cf5Var.N = i2;
                cf5Var.G.setColorFilter(new PorterDuffColorFilter(cf5Var.M, PorterDuff.Mode.MULTIPLY));
                cf5Var.F.setColor(cf5Var.M);
                cf5Var.r.setColor(cf5Var.N);
                cf5Var.K.d(vo2.o(cf5Var.N, 38));
                return;
            case 2:
                yf5 yf5Var = (yf5) obj;
                yf5Var.B0 = i3;
                yf5Var.C0 = i3;
                yf5Var.D0 = i2;
                yf5Var.T.setColor(i2);
                if (yf5Var.S > 0.0f) {
                    yf5Var.invalidate();
                    return;
                }
                return;
            case 3:
                era eraVar = (era) obj;
                ypa[] ypaVarArr = eraVar.n0;
                eraVar.M1.e();
                eraVar.r1 = false;
                int[] iArr = eraVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < ypaVarArr.length; i4++) {
                    ypa ypaVar = ypaVarArr[i4];
                    if (ypaVar != null && ypaVar.h != null && (((i = ypaVar.F) == 0 || era.m0(i)) && (adapter = ypaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            eraVar.w1[0].g(false);
                        }
                        ypaVarArr[i4].x.x1(iArr[i3]);
                        ypaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            am.Y3(ypaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        ypaVarArr[i4].n.setVisibility(8);
                    }
                }
                eraVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((bkb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
