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
        ig9 adapter;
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
                zf5 zf5Var = (zf5) obj;
                zf5Var.M = i3;
                zf5Var.N = i2;
                zf5Var.G.setColorFilter(new PorterDuffColorFilter(zf5Var.M, PorterDuff.Mode.MULTIPLY));
                zf5Var.F.setColor(zf5Var.M);
                zf5Var.r.setColor(zf5Var.N);
                zf5Var.K.d(hp2.o(zf5Var.N, 38));
                return;
            case 2:
                vg5 vg5Var = (vg5) obj;
                vg5Var.B0 = i3;
                vg5Var.C0 = i3;
                vg5Var.D0 = i2;
                vg5Var.T.setColor(i2);
                if (vg5Var.S > 0.0f) {
                    vg5Var.invalidate();
                    return;
                }
                return;
            case 3:
                qsa qsaVar = (qsa) obj;
                kra[] kraVarArr = qsaVar.n0;
                qsaVar.M1.e();
                qsaVar.r1 = false;
                int[] iArr = qsaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < kraVarArr.length; i4++) {
                    kra kraVar = kraVarArr[i4];
                    if (kraVar != null && kraVar.h != null && (((i = kraVar.F) == 0 || qsa.m0(i)) && (adapter = kraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            qsaVar.w1[0].g(false);
                        }
                        kraVarArr[i4].x.x1(iArr[i3]);
                        kraVarArr[i4].h.d0();
                        if (adapter.b() == b2) {
                            bm.Y3(kraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        kraVarArr[i4].n.setVisibility(8);
                    }
                }
                qsaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((ulb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
