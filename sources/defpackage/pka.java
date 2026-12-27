package defpackage;

import android.view.View;
import java.util.HashMap;
public final class pka extends e11 implements a38 {
    public final we4 R1;
    public final z71 S1;
    public final fpb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public wde X1;

    public pka(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.c18 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pka.<init>(org.telegram.ui.ActionBar.e, long, int, c18):void");
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 21), this.K0);
        this.X1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131744251, null);
    }

    public final void U0() {
        int abs;
        we4 we4Var = this.R1;
        int K0 = we4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(we4Var.M0() - K0) + 1;
        }
        fpb fpbVar = this.T1;
        if (fpbVar != null) {
            int i = K0 + abs;
            int i2 = fpbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                fpbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        lce G;
        wde wdeVar = this.X1;
        if (wdeVar == null || i == 0 || (G = wdeVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof vh7) {
            vh7 vh7Var = (vh7) obj;
            int i1 = vh7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((v1b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), vh7Var.l);
                G.e = true;
                ((v1b) view).j(true, true);
            }
            z71 z71Var = this.S1;
            z71Var.setEnabled(!hashMap.isEmpty());
            z71Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.G5 && ((fpb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        e38.f(this.a).b(this, e38.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        e38.f(this.a).n(this, e38.G5);
    }
}
