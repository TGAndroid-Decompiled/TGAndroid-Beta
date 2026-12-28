package defpackage;

import android.view.View;
import java.util.HashMap;
public final class laa extends d01 implements uv7 {
    public final hb4 R1;
    public final v61 S1;
    public final wdb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public o4f X1;

    public laa(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.wt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.laa.<init>(org.telegram.ui.ActionBar.e, long, int, wt7):void");
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new xq8(this, (byte) 21), this.K0);
        this.X1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131744251, null);
    }

    public final void U0() {
        int abs;
        hb4 hb4Var = this.R1;
        int K0 = hb4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(hb4Var.M0() - K0) + 1;
        }
        wdb wdbVar = this.T1;
        if (wdbVar != null) {
            int i = K0 + abs;
            int i2 = wdbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                wdbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        d3f G;
        o4f o4fVar = this.X1;
        if (o4fVar == null || i == 0 || (G = o4fVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            int j1 = xa7Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((xqa) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), xa7Var.l);
                G.e = true;
                ((xqa) view).j(true, true);
            }
            v61 v61Var = this.S1;
            v61Var.setEnabled(!hashMap.isEmpty());
            v61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G5 && ((wdb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        yv7.f(this.a).b(this, yv7.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        yv7.f(this.a).n(this, yv7.G5);
    }
}
