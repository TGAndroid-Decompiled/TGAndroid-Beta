package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class cba extends wz0 implements kv7 {
    public final int O1;
    public final r6b P1;
    public final HashSet Q1;
    public final ma4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public q06 U1;
    public final g55 V1;
    public final g55 W1;
    public kjc X1;
    public sw5 Y1;
    public boolean Z1;
    public int a2;

    public cba(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cba.<init>(org.telegram.ui.ActionBar.e, long, int, u71):void");
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new cr8(this, (byte) 20), this.H0);
        this.X1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        sw5 sw5Var = this.Y1;
        int i = sw5Var.a;
        int i2 = this.s0;
        int i3 = sw5Var.d;
        this.S1.setPadding(i + i2, 0, sw5Var.c + i2, i3);
    }

    public final boolean U0() {
        ag9 ag9Var = this.j1;
        if (ag9Var != null && ag9Var.H) {
            for (int i = 0; i < ag9Var.getChildCount(); i++) {
                if (ag9Var.getChildAt(i) instanceof oo4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final edd V(edd eddVar) {
        this.Y1 = bm.I0(eddVar, false);
        T0();
        return edd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if (i == ov7.J3 && (kjcVar = this.X1) != null) {
            kjcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ov7.f(this.a).n(this, ov7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            g55 g55Var = this.V1;
            if (g55Var != null) {
                g55Var.a(vxb.u0(vxb.X5, this.H0));
            }
            g55 g55Var2 = this.W1;
            if (g55Var2 != null) {
                g55Var2.a(vxb.u0(vxb.U6, this.H0));
            }
            int u0 = vxb.u0(vxb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
