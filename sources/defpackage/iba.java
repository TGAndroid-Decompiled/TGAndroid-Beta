package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class iba extends wz0 implements qv7 {
    public final int O1;
    public final x6b P1;
    public final HashSet Q1;
    public final pa4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public v06 U1;
    public final l55 V1;
    public final l55 W1;
    public vjc X1;
    public xw5 Y1;
    public boolean Z1;
    public int a2;

    public iba(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iba.<init>(org.telegram.ui.ActionBar.e, long, int, u71):void");
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 20), this.H0);
        this.X1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        xw5 xw5Var = this.Y1;
        int i = xw5Var.a;
        int i2 = this.s0;
        int i3 = xw5Var.d;
        this.S1.setPadding(i + i2, 0, xw5Var.c + i2, i3);
    }

    public final boolean U0() {
        gg9 gg9Var = this.j1;
        if (gg9Var != null && gg9Var.H) {
            for (int i = 0; i < gg9Var.getChildCount(); i++) {
                if (gg9Var.getChildAt(i) instanceof ro4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final rdd V(rdd rddVar) {
        this.Y1 = bm.I0(rddVar, false);
        T0();
        return rdd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vjc vjcVar;
        if (i == uv7.J3 && (vjcVar = this.X1) != null) {
            vjcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        uv7.f(this.a).n(this, uv7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            l55 l55Var = this.V1;
            if (l55Var != null) {
                l55Var.a(gyb.u0(gyb.X5, this.H0));
            }
            l55 l55Var2 = this.W1;
            if (l55Var2 != null) {
                l55Var2.a(gyb.u0(gyb.U6, this.H0));
            }
            int u0 = gyb.u0(gyb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
