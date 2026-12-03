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
        rc9 adapter;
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
                id5 id5Var = (id5) obj;
                id5Var.M = i3;
                id5Var.N = i2;
                id5Var.G.setColorFilter(new PorterDuffColorFilter(id5Var.M, PorterDuff.Mode.MULTIPLY));
                id5Var.F.setColor(id5Var.M);
                id5Var.r.setColor(id5Var.N);
                id5Var.K.d(lo2.o(id5Var.N, 38));
                return;
            case 2:
                ee5 ee5Var = (ee5) obj;
                ee5Var.B0 = i3;
                ee5Var.C0 = i3;
                ee5Var.D0 = i2;
                ee5Var.T.setColor(i2);
                if (ee5Var.S > 0.0f) {
                    ee5Var.invalidate();
                    return;
                }
                return;
            case 3:
                toa toaVar = (toa) obj;
                nna[] nnaVarArr = toaVar.n0;
                toaVar.M1.e();
                toaVar.r1 = false;
                int[] iArr = toaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < nnaVarArr.length; i4++) {
                    nna nnaVar = nnaVarArr[i4];
                    if (nnaVar != null && nnaVar.h != null && (((i = nnaVar.F) == 0 || toa.j0(i)) && (adapter = nnaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            toaVar.w1[0].g(false);
                        }
                        nnaVarArr[i4].x.x1(iArr[i3]);
                        nnaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            ol.W3(nnaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        nnaVarArr[i4].n.setVisibility(8);
                    }
                }
                toaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((nhb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
