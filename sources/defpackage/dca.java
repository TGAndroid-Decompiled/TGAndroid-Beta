package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class dca extends d01 implements ax7 {
    public final int R1;
    public final y6b S1;
    public final HashSet T1;
    public final ib4 U1;
    public final FrameLayout V1;
    public final w61 W1;
    public h16 X1;
    public final a75 Y1;
    public final a75 Z1;
    public f8f a2;
    public ex5 b2;
    public boolean c2;
    public int d2;

    public dca(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.b81 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dca.<init>(org.telegram.ui.ActionBar.e, long, int, b81):void");
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new ps8(this, (byte) 20), this.K0);
        this.a2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(nm.M(9.0f) + this.b2.a + this.v0, 0, nm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        ex5 ex5Var = this.b2;
        int i = ex5Var.a;
        int i2 = this.v0;
        int i3 = ex5Var.d;
        this.V1.setPadding(i + i2, 0, ex5Var.c + i2, i3);
    }

    public final boolean V0() {
        ch9 ch9Var = this.m1;
        if (ch9Var != null && ch9Var.K) {
            for (int i = 0; i < ch9Var.getChildCount(); i++) {
                if (ch9Var.getChildAt(i) instanceof lp4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final b4g W(b4g b4gVar) {
        this.b2 = nm.J0(b4gVar, false);
        U0();
        return b4g.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f8f f8fVar;
        if (i == ex7.M3 && (f8fVar = this.a2) != null) {
            f8fVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ex7.f(this.a).n(this, ex7.M3);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            a75 a75Var = this.Y1;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.X5, this.K0));
            }
            a75 a75Var2 = this.Z1;
            if (a75Var2 != null) {
                a75Var2.a(yle.u0(yle.U6, this.K0));
            }
            int u0 = yle.u0(yle.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
