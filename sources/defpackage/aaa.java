package defpackage;

import android.view.View;
import java.util.HashMap;
public final class aaa extends wz0 implements nu7 {
    public final y94 O1;
    public final l61 P1;
    public final feb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public rhc U1;

    public aaa(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.qs7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aaa.<init>(org.telegram.ui.ActionBar.e, long, int, qs7):void");
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 21), this.H0);
        this.U1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131744374, null);
    }

    public final void T0() {
        int abs;
        y94 y94Var = this.O1;
        int K0 = y94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(y94Var.M0() - K0) + 1;
        }
        feb febVar = this.Q1;
        if (febVar != null) {
            int i = K0 + abs;
            int i2 = febVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                febVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        ggc G;
        rhc rhcVar = this.U1;
        if (rhcVar == null || i == 0 || (G = rhcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ca7) {
            ca7 ca7Var = (ca7) obj;
            int f1 = ca7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((hra) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ca7Var.l);
                G.e = true;
                ((hra) view).i(true, true);
            }
            l61 l61Var = this.P1;
            l61Var.setEnabled(!hashMap.isEmpty());
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.C5 && ((feb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ru7.f(this.a).b(this, ru7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ru7.f(this.a).n(this, ru7.C5);
    }
}
