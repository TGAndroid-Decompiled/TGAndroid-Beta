package defpackage;

import android.view.View;
import java.util.HashMap;
public final class u7a extends lz0 implements zr7 {
    public final r94 O1;
    public final a61 P1;
    public final pbb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public kfc U1;

    public u7a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.jy7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u7a.<init>(org.telegram.ui.ActionBar.e, long, int, jy7):void");
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new qn8(this, (byte) 20), this.H0);
        this.U1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131744441, null);
    }

    public final void T0() {
        int abs;
        r94 r94Var = this.O1;
        int K0 = r94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(r94Var.M0() - K0) + 1;
        }
        pbb pbbVar = this.Q1;
        if (pbbVar != null) {
            int i = K0 + abs;
            int i2 = pbbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                pbbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        bec G;
        kfc kfcVar = this.U1;
        if (kfcVar == null || i == 0 || (G = kfcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof s87) {
            s87 s87Var = (s87) obj;
            int e1 = s87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((xoa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), s87Var.l);
                G.e = true;
                ((xoa) view).i(true, true);
            }
            a61 a61Var = this.P1;
            a61Var.setEnabled(!hashMap.isEmpty());
            a61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.A5 && ((pbb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ds7.f(this.a).b(this, ds7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ds7.f(this.a).n(this, ds7.A5);
    }
}
