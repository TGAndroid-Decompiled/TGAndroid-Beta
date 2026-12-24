package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class tka extends k11 implements f38 {
    public final int R1;
    public final pgb S1;
    public final HashSet T1;
    public final df4 U1;
    public final FrameLayout V1;
    public final f81 W1;
    public g76 X1;
    public final hb5 Y1;
    public final hb5 Z1;
    public suc a2;
    public b36 b2;
    public boolean c2;
    public int d2;

    public tka(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.l91 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tka.<init>(org.telegram.ui.ActionBar.e, long, int, l91):void");
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 20), this.K0);
        this.a2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131750128, null);
    }

    public final void U0() {
        this.m1.setPadding(cn.M(9.0f) + this.b2.a + this.v0, 0, cn.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        b36 b36Var = this.b2;
        int i = b36Var.a;
        int i2 = this.v0;
        int i3 = b36Var.d;
        this.V1.setPadding(i + i2, 0, b36Var.c + i2, i3);
    }

    @Override
    public final rqd V(rqd rqdVar) {
        this.b2 = cn.J0(rqdVar, false);
        U0();
        return rqd.b;
    }

    public final boolean V0() {
        uo9 uo9Var = this.m1;
        if (uo9Var != null && uo9Var.K) {
            for (int i = 0; i < uo9Var.getChildCount(); i++) {
                if (uo9Var.getChildAt(i) instanceof pt4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i == j38.M3 && (sucVar = this.a2) != null) {
            sucVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        j38.f(this.a).n(this, j38.M3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            hb5 hb5Var = this.Y1;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.X5, this.K0));
            }
            hb5 hb5Var2 = this.Z1;
            if (hb5Var2 != null) {
                hb5Var2.a(l8c.u0(l8c.U6, this.K0));
            }
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
