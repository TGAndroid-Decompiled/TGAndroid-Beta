package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class fba extends wz0 implements nv7 {
    public final int O1;
    public final u6b P1;
    public final HashSet Q1;
    public final oa4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public s06 U1;
    public final i55 V1;
    public final i55 W1;
    public rjc X1;
    public uw5 Y1;
    public boolean Z1;
    public int a2;

    public fba(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fba.<init>(org.telegram.ui.ActionBar.e, long, int, u71):void");
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, false, new fr8(this, (byte) 20), this.H0);
        this.X1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        uw5 uw5Var = this.Y1;
        int i = uw5Var.a;
        int i2 = this.s0;
        int i3 = uw5Var.d;
        this.S1.setPadding(i + i2, 0, uw5Var.c + i2, i3);
    }

    public final boolean U0() {
        dg9 dg9Var = this.j1;
        if (dg9Var != null && dg9Var.H) {
            for (int i = 0; i < dg9Var.getChildCount(); i++) {
                if (dg9Var.getChildAt(i) instanceof qo4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final ndd V(ndd nddVar) {
        this.Y1 = bm.I0(nddVar, false);
        T0();
        return ndd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rjc rjcVar;
        if (i == rv7.J3 && (rjcVar = this.X1) != null) {
            rjcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        rv7.f(this.a).n(this, rv7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            i55 i55Var = this.V1;
            if (i55Var != null) {
                i55Var.a(cyb.u0(cyb.X5, this.H0));
            }
            i55 i55Var2 = this.W1;
            if (i55Var2 != null) {
                i55Var2.a(cyb.u0(cyb.U6, this.H0));
            }
            int u0 = cyb.u0(cyb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
