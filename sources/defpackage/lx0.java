package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class lx0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public lx0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        aa9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                wx0 wx0Var = (wx0) obj;
                wx0Var.T = co2.f(1.0f, i3, i2);
                wx0Var.i();
                return;
            case 1:
                ib5 ib5Var = (ib5) obj;
                ib5Var.M = i3;
                ib5Var.N = i2;
                ib5Var.G.setColorFilter(new PorterDuffColorFilter(ib5Var.M, PorterDuff.Mode.MULTIPLY));
                ib5Var.F.setColor(ib5Var.M);
                ib5Var.r.setColor(ib5Var.N);
                ib5Var.K.d(co2.p(ib5Var.N, 38));
                return;
            case 2:
                ec5 ec5Var = (ec5) obj;
                ec5Var.B0 = i3;
                ec5Var.C0 = i3;
                ec5Var.D0 = i2;
                ec5Var.T.setColor(i2);
                if (ec5Var.S > 0.0f) {
                    ec5Var.invalidate();
                    return;
                }
                return;
            case 3:
                zla zlaVar = (zla) obj;
                uka[] ukaVarArr = zlaVar.n0;
                zlaVar.M1.e();
                zlaVar.r1 = false;
                int[] iArr = zlaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < ukaVarArr.length; i4++) {
                    uka ukaVar = ukaVarArr[i4];
                    if (ukaVar != null && ukaVar.h != null && (((i = ukaVar.F) == 0 || zla.j0(i)) && (adapter = ukaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            zlaVar.w1[0].g(false);
                        }
                        ukaVarArr[i4].x.x1(iArr[i3]);
                        ukaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            hm.V3(ukaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        ukaVarArr[i4].n.setVisibility(8);
                    }
                }
                zlaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((seb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
