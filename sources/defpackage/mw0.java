package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class mw0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public mw0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        xa9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                xw0 xw0Var = (xw0) obj;
                xw0Var.T = fn2.f(1.0f, i3, i2);
                xw0Var.i();
                return;
            case 1:
                qb5 qb5Var = (qb5) obj;
                qb5Var.M = i3;
                qb5Var.N = i2;
                qb5Var.G.setColorFilter(new PorterDuffColorFilter(qb5Var.M, PorterDuff.Mode.MULTIPLY));
                qb5Var.F.setColor(qb5Var.M);
                qb5Var.r.setColor(qb5Var.N);
                qb5Var.K.d(fn2.o(qb5Var.N, 38));
                return;
            case 2:
                mc5 mc5Var = (mc5) obj;
                mc5Var.B0 = i3;
                mc5Var.C0 = i3;
                mc5Var.D0 = i2;
                mc5Var.T.setColor(i2);
                if (mc5Var.S > 0.0f) {
                    mc5Var.invalidate();
                    return;
                }
                return;
            case 3:
                yma ymaVar = (yma) obj;
                tla[] tlaVarArr = ymaVar.n0;
                ymaVar.M1.e();
                ymaVar.r1 = false;
                int[] iArr = ymaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < tlaVarArr.length; i4++) {
                    tla tlaVar = tlaVarArr[i4];
                    if (tlaVar != null && tlaVar.h != null && (((i = tlaVar.F) == 0 || yma.j0(i)) && (adapter = tlaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            ymaVar.w1[0].g(false);
                        }
                        tlaVarArr[i4].x.x1(iArr[i3]);
                        tlaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            hl.W3(tlaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        tlaVarArr[i4].n.setVisibility(8);
                    }
                }
                ymaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((qfb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
