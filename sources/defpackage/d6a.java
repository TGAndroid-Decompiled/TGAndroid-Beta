package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class d6a extends sz0 implements ss7 {
    public final int R1;
    public final c0b S1;
    public final HashSet T1;
    public final h94 U1;
    public final FrameLayout V1;
    public final k61 W1;
    public wx5 X1;
    public final g45 Y1;
    public final g45 Z1;
    public kgf a2;
    public ut5 b2;
    public boolean c2;
    public int d2;

    public d6a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.p71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d6a.<init>(org.telegram.ui.ActionBar.e, long, int, p71):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 20), this.K0);
        this.a2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(pm.M(9.0f) + this.b2.a + this.v0, 0, pm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        ut5 ut5Var = this.b2;
        int i = ut5Var.a;
        int i2 = this.v0;
        int i3 = ut5Var.d;
        this.V1.setPadding(i + i2, 0, ut5Var.c + i2, i3);
    }

    @Override
    public final qbg V(qbg qbgVar) {
        this.b2 = pm.J0(qbgVar, false);
        U0();
        return qbg.b;
    }

    public final boolean V0() {
        rb9 rb9Var = this.m1;
        if (rb9Var != null && rb9Var.K) {
            for (int i = 0; i < rb9Var.getChildCount(); i++) {
                if (rb9Var.getChildAt(i) instanceof zm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i == ws7.M3 && (kgfVar = this.a2) != null) {
            kgfVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ws7.f(this.a).n(this, ws7.M3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            g45 g45Var = this.Y1;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
            g45 g45Var2 = this.Z1;
            if (g45Var2 != null) {
                g45Var2.a(ave.u0(ave.U6, this.K0));
            }
            int u0 = ave.u0(ave.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            o0(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
