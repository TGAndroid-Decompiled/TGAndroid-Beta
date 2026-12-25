package defpackage;

import android.view.View;
import java.util.HashMap;
public final class vja extends j11 implements r28 {
    public final bf4 R1;
    public final d81 S1;
    public final nob T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public jtc X1;

    public vja(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.s08 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vja.<init>(org.telegram.ui.ActionBar.e, long, int, s08):void");
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, false, new my8(this, (byte) 21), this.K0);
        this.X1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131744251, null);
    }

    public final void U0() {
        int abs;
        bf4 bf4Var = this.R1;
        int K0 = bf4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(bf4Var.M0() - K0) + 1;
        }
        nob nobVar = this.T1;
        if (nobVar != null) {
            int i = K0 + abs;
            int i2 = nobVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                nobVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        yrc G;
        jtc jtcVar = this.X1;
        if (jtcVar == null || i == 0 || (G = jtcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof qh7) {
            qh7 qh7Var = (qh7) obj;
            int i1 = qh7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((d1b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), qh7Var.l);
                G.e = true;
                ((d1b) view).j(true, true);
            }
            d81 d81Var = this.S1;
            d81Var.setEnabled(!hashMap.isEmpty());
            d81Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G5 && ((nob) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        v28.f(this.a).b(this, v28.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        v28.f(this.a).n(this, v28.G5);
    }
}
