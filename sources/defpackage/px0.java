package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class px0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public px0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        ie9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                ay0 ay0Var = (ay0) obj;
                ay0Var.T = qo2.f(1.0f, i3, i2);
                ay0Var.i();
                return;
            case 1:
                yd5 yd5Var = (yd5) obj;
                yd5Var.M = i3;
                yd5Var.N = i2;
                yd5Var.G.setColorFilter(new PorterDuffColorFilter(yd5Var.M, PorterDuff.Mode.MULTIPLY));
                yd5Var.F.setColor(yd5Var.M);
                yd5Var.r.setColor(yd5Var.N);
                yd5Var.K.d(qo2.o(yd5Var.N, 38));
                return;
            case 2:
                te5 te5Var = (te5) obj;
                te5Var.B0 = i3;
                te5Var.C0 = i3;
                te5Var.D0 = i2;
                te5Var.T.setColor(i2);
                if (te5Var.S > 0.0f) {
                    te5Var.invalidate();
                    return;
                }
                return;
            case 3:
                oqa oqaVar = (oqa) obj;
                jpa[] jpaVarArr = oqaVar.n0;
                oqaVar.M1.e();
                oqaVar.r1 = false;
                int[] iArr = oqaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < jpaVarArr.length; i4++) {
                    jpa jpaVar = jpaVarArr[i4];
                    if (jpaVar != null && jpaVar.h != null && (((i = jpaVar.F) == 0 || oqa.m0(i)) && (adapter = jpaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            oqaVar.w1[0].g(false);
                        }
                        jpaVarArr[i4].x.x1(iArr[i3]);
                        jpaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            ul.X3(jpaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        jpaVarArr[i4].n.setVisibility(8);
                    }
                }
                oqaVar.i1();
                return;
            default:
                if (i3 != i2) {
                    ((kjb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
