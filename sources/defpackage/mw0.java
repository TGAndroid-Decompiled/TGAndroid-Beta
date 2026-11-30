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
        r99 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                xw0 xw0Var = (xw0) obj;
                xw0Var.T = en2.f(1.0f, i3, i2);
                xw0Var.h();
                return;
            case 1:
                ma5 ma5Var = (ma5) obj;
                ma5Var.M = i3;
                ma5Var.N = i2;
                ma5Var.G.setColorFilter(new PorterDuffColorFilter(ma5Var.M, PorterDuff.Mode.MULTIPLY));
                ma5Var.F.setColor(ma5Var.M);
                ma5Var.r.setColor(ma5Var.N);
                ma5Var.K.d(en2.o(ma5Var.N, 38));
                return;
            case 2:
                hb5 hb5Var = (hb5) obj;
                hb5Var.B0 = i3;
                hb5Var.C0 = i3;
                hb5Var.D0 = i2;
                hb5Var.T.setColor(i2);
                if (hb5Var.S > 0.0f) {
                    hb5Var.invalidate();
                    return;
                }
                return;
            case 3:
                sla slaVar = (sla) obj;
                nka[] nkaVarArr = slaVar.n0;
                slaVar.M1.e();
                slaVar.r1 = false;
                int[] iArr = slaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < nkaVarArr.length; i4++) {
                    nka nkaVar = nkaVarArr[i4];
                    if (nkaVar != null && nkaVar.h != null && (((i = nkaVar.F) == 0 || sla.j0(i)) && (adapter = nkaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            slaVar.w1[0].g(false);
                        }
                        nkaVarArr[i4].x.x1(iArr[i3]);
                        nkaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            gl.W3(nkaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        nkaVarArr[i4].n.setVisibility(8);
                    }
                }
                slaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((jeb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
