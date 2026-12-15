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
        jg9 adapter;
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
                ag5 ag5Var = (ag5) obj;
                ag5Var.M = i3;
                ag5Var.N = i2;
                ag5Var.G.setColorFilter(new PorterDuffColorFilter(ag5Var.M, PorterDuff.Mode.MULTIPLY));
                ag5Var.F.setColor(ag5Var.M);
                ag5Var.r.setColor(ag5Var.N);
                ag5Var.K.d(hp2.o(ag5Var.N, 38));
                return;
            case 2:
                wg5 wg5Var = (wg5) obj;
                wg5Var.B0 = i3;
                wg5Var.C0 = i3;
                wg5Var.D0 = i2;
                wg5Var.T.setColor(i2);
                if (wg5Var.S > 0.0f) {
                    wg5Var.invalidate();
                    return;
                }
                return;
            case 3:
                rsa rsaVar = (rsa) obj;
                lra[] lraVarArr = rsaVar.n0;
                rsaVar.M1.e();
                rsaVar.r1 = false;
                int[] iArr = rsaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < lraVarArr.length; i4++) {
                    lra lraVar = lraVarArr[i4];
                    if (lraVar != null && lraVar.h != null && (((i = lraVar.F) == 0 || rsa.m0(i)) && (adapter = lraVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            rsaVar.w1[0].g(false);
                        }
                        lraVarArr[i4].x.x1(iArr[i3]);
                        lraVarArr[i4].h.d0();
                        if (adapter.b() == b2) {
                            bm.Y3(lraVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        lraVarArr[i4].n.setVisibility(8);
                    }
                }
                rsaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((xlb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
