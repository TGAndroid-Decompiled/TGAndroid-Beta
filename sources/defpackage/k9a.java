package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class k9a extends rz0 implements ut7 {
    public final int O1;
    public final o4b P1;
    public final HashSet Q1;
    public final v94 R1;
    public final FrameLayout S1;
    public final g61 T1;
    public sy5 U1;
    public final n35 V1;
    public final n35 W1;
    public hhc X1;
    public uu5 Y1;
    public boolean Z1;
    public int a2;

    public k9a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.m71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.<init>(org.telegram.ui.ActionBar.e, long, int, m71):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 20), this.H0);
        this.X1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131750201, null);
    }

    public final void T0() {
        this.j1.setPadding(ul.M(9.0f) + this.Y1.a + this.s0, 0, ul.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        uu5 uu5Var = this.Y1;
        int i = uu5Var.a;
        int i2 = this.s0;
        int i3 = uu5Var.d;
        this.S1.setPadding(i + i2, 0, uu5Var.c + i2, i3);
    }

    public final boolean U0() {
        ce9 ce9Var = this.j1;
        if (ce9Var != null && ce9Var.H) {
            for (int i = 0; i < ce9Var.getChildCount(); i++) {
                if (ce9Var.getChildAt(i) instanceof wn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final zad V(zad zadVar) {
        this.Y1 = ul.I0(zadVar, false);
        T0();
        return zad.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hhc hhcVar;
        if (i == yt7.J3 && (hhcVar = this.X1) != null) {
            hhcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        yt7.f(this.a).n(this, yt7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            n35 n35Var = this.V1;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.d6, this.H0));
            }
            n35 n35Var2 = this.W1;
            if (n35Var2 != null) {
                n35Var2.a(svb.w0(svb.a7, this.H0));
            }
            int w0 = svb.w0(svb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
