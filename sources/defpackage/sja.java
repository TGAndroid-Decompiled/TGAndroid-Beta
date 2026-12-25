package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class sja extends j11 implements r28 {
    public final int R1;
    public final qfb S1;
    public final HashSet T1;
    public final bf4 U1;
    public final FrameLayout V1;
    public final d81 W1;
    public d76 X1;
    public final fb5 Y1;
    public final fb5 Z1;
    public jtc a2;
    public x26 b2;
    public boolean c2;
    public int d2;

    public sja(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.j91 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sja.<init>(org.telegram.ui.ActionBar.e, long, int, j91):void");
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 20), this.K0);
        this.a2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(cn.M(9.0f) + this.b2.a + this.v0, 0, cn.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        x26 x26Var = this.b2;
        int i = x26Var.a;
        int i2 = this.v0;
        int i3 = x26Var.d;
        this.V1.setPadding(i + i2, 0, x26Var.c + i2, i3);
    }

    @Override
    public final ipd V(ipd ipdVar) {
        this.b2 = cn.J0(ipdVar, false);
        U0();
        return ipd.b;
    }

    public final boolean V0() {
        un9 un9Var = this.m1;
        if (un9Var != null && un9Var.K) {
            for (int i = 0; i < un9Var.getChildCount(); i++) {
                if (un9Var.getChildAt(i) instanceof nt4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.M3 && (jtcVar = this.a2) != null) {
            jtcVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        v28.f(this.a).n(this, v28.M3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            fb5 fb5Var = this.Y1;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.X5, this.K0));
            }
            fb5 fb5Var2 = this.Z1;
            if (fb5Var2 != null) {
                fb5Var2.a(d7c.u0(d7c.U6, this.K0));
            }
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
