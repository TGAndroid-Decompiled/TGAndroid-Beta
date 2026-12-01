package defpackage;

import android.view.View;
import java.util.HashMap;
public final class c7a extends zy0 implements gr7 {
    public final w84 O1;
    public final o51 P1;
    public final tab Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public lec U1;

    public c7a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.qx7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.<init>(org.telegram.ui.ActionBar.e, long, int, qx7):void");
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.a, 0, false, new ym8(this, (byte) 20), this.H0);
        this.U1 = lecVar;
        lecVar.r = false;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131744447, null);
    }

    public final void T0() {
        int abs;
        w84 w84Var = this.O1;
        int K0 = w84Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(w84Var.M0() - K0) + 1;
        }
        tab tabVar = this.Q1;
        if (tabVar != null) {
            int i = K0 + abs;
            int i2 = tabVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                tabVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        cdc G;
        lec lecVar = this.U1;
        if (lecVar == null || i == 0 || (G = lecVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            int e1 = z77Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((foa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), z77Var.l);
                G.e = true;
                ((foa) view).i(true, true);
            }
            o51 o51Var = this.P1;
            o51Var.setEnabled(!hashMap.isEmpty());
            o51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.A5 && ((tab) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        kr7.f(this.a).b(this, kr7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        kr7.f(this.a).n(this, kr7.A5);
    }
}
