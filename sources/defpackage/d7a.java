package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class d7a extends zy0 implements kr7 {
    public final int O1;
    public final a2b P1;
    public final HashSet Q1;
    public final w84 R1;
    public final FrameLayout S1;
    public final o51 T1;
    public hx5 U1;
    public final d25 V1;
    public final d25 W1;
    public qec X1;
    public kt5 Y1;
    public boolean Z1;
    public int a2;

    public d7a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u61 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7a.<init>(org.telegram.ui.ActionBar.e, long, int, u61):void");
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 19), this.H0);
        this.X1 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(gl.M(9.0f) + this.Y1.a + this.s0, 0, gl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        kt5 kt5Var = this.Y1;
        int i = kt5Var.a;
        int i2 = this.s0;
        int i3 = kt5Var.d;
        this.S1.setPadding(i + i2, 0, kt5Var.c + i2, i3);
    }

    public final boolean U0() {
        ub9 ub9Var = this.j1;
        if (ub9Var != null && ub9Var.H) {
            for (int i = 0; i < ub9Var.getChildCount(); i++) {
                if (ub9Var.getChildAt(i) instanceof rm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final f8d V(f8d f8dVar) {
        this.Y1 = gl.I0(f8dVar, false);
        T0();
        return f8d.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        if (i == or7.H3 && (qecVar = this.X1) != null) {
            qecVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        or7.f(this.a).n(this, or7.H3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            d25 d25Var = this.V1;
            if (d25Var != null) {
                d25Var.a(etb.v0(etb.d6, this.H0));
            }
            d25 d25Var2 = this.W1;
            if (d25Var2 != null) {
                d25Var2.a(etb.v0(etb.a7, this.H0));
            }
            int v0 = etb.v0(etb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
