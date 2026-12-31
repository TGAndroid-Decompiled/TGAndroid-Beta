package defpackage;

import android.view.View;
import java.util.HashMap;
public final class g6a extends sz0 implements ss7 {
    public final h94 R1;
    public final k61 S1;
    public final l8b T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public kgf X1;

    public g6a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.uq7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6a.<init>(org.telegram.ui.ActionBar.e, long, int, uq7):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new un8(this, (byte) 21), this.K0);
        this.X1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131744216, null);
    }

    public final void U0() {
        int abs;
        h94 h94Var = this.R1;
        int K0 = h94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(h94Var.M0() - K0) + 1;
        }
        l8b l8bVar = this.T1;
        if (l8bVar != null) {
            int i = K0 + abs;
            int i2 = l8bVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                l8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        aff G;
        kgf kgfVar = this.X1;
        if (kgfVar == null || i == 0 || (G = kgfVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof z77) {
            z77 z77Var = (z77) obj;
            int j1 = z77Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((wla) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), z77Var.l);
                G.e = true;
                ((wla) view).j(true, true);
            }
            k61 k61Var = this.S1;
            k61Var.setEnabled(!hashMap.isEmpty());
            k61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G5 && ((l8b) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        ws7.f(this.a).b(this, ws7.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        ws7.f(this.a).n(this, ws7.G5);
    }
}
