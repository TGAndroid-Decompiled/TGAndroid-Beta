package defpackage;

import android.view.View;
import java.util.HashMap;
public final class n9a extends rz0 implements ut7 {
    public final v94 O1;
    public final g61 P1;
    public final odb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public hhc U1;

    public n9a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.vr7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9a.<init>(org.telegram.ui.ActionBar.e, long, int, vr7):void");
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 21), this.H0);
        this.U1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744397, null);
    }

    public final void T0() {
        int abs;
        v94 v94Var = this.O1;
        int K0 = v94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(v94Var.M0() - K0) + 1;
        }
        odb odbVar = this.Q1;
        if (odbVar != null) {
            int i = K0 + abs;
            int i2 = odbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                odbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        yfc G;
        hhc hhcVar = this.U1;
        if (hhcVar == null || i == 0 || (G = hhcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof k97) {
            k97 k97Var = (k97) obj;
            int f1 = k97Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((sqa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), k97Var.l);
                G.e = true;
                ((sqa) view).i(true, true);
            }
            g61 g61Var = this.P1;
            g61Var.setEnabled(!hashMap.isEmpty());
            g61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.C5 && ((odb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        yt7.f(this.a).b(this, yt7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        yt7.f(this.a).n(this, yt7.C5);
    }
}
