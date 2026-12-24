package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class dda extends sz0 implements tw7 {
    public final int O1;
    public final r8b P1;
    public final HashSet Q1;
    public final ma4 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public g16 U1;
    public final u55 V1;
    public final u55 W1;
    public jmc X1;
    public hx5 Y1;
    public boolean Z1;
    public int a2;

    public dda(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.r71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dda.<init>(org.telegram.ui.ActionBar.e, long, int, r71):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 20), this.H0);
        this.X1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131750161, null);
    }

    public final void U0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        hx5 hx5Var = this.Y1;
        int i = hx5Var.a;
        int i2 = this.s0;
        int i3 = hx5Var.d;
        this.S1.setPadding(i + i2, 0, hx5Var.c + i2, i3);
    }

    @Override
    public final bhd V(bhd bhdVar) {
        this.Y1 = bm.J0(bhdVar, false);
        U0();
        return bhd.b;
    }

    public final boolean V0() {
        bi9 bi9Var = this.j1;
        if (bi9Var != null && bi9Var.H) {
            for (int i = 0; i < bi9Var.getChildCount(); i++) {
                if (bi9Var.getChildAt(i) instanceof po4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i == xw7.M3 && (jmcVar = this.X1) != null) {
            jmcVar.O(true);
            if (V0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        xw7.f(this.a).n(this, xw7.M3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            u55 u55Var = this.V1;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.X5, this.H0));
            }
            u55 u55Var2 = this.W1;
            if (u55Var2 != null) {
                u55Var2.a(p0c.u0(p0c.U6, this.H0));
            }
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            p0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
