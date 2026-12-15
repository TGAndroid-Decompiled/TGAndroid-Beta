package defpackage;

import android.view.View;
import java.util.HashMap;
public final class iba extends wz0 implements nv7 {
    public final oa4 O1;
    public final o61 P1;
    public final ufb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public rjc U1;

    public iba(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.qt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iba.<init>(org.telegram.ui.ActionBar.e, long, int, qt7):void");
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, false, new fr8(this, (byte) 21), this.H0);
        this.U1 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131744358, null);
    }

    public final void T0() {
        int abs;
        oa4 oa4Var = this.O1;
        int K0 = oa4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(oa4Var.M0() - K0) + 1;
        }
        ufb ufbVar = this.Q1;
        if (ufbVar != null) {
            int i = K0 + abs;
            int i2 = ufbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                ufbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        gic G;
        rjc rjcVar = this.U1;
        if (rjcVar == null || i == 0 || (G = rjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ab7) {
            ab7 ab7Var = (ab7) obj;
            int f1 = ab7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((tsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ab7Var.l);
                G.e = true;
                ((tsa) view).i(true, true);
            }
            o61 o61Var = this.P1;
            o61Var.setEnabled(!hashMap.isEmpty());
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.C5 && ((ufb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        rv7.f(this.a).b(this, rv7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        rv7.f(this.a).n(this, rv7.C5);
    }
}
