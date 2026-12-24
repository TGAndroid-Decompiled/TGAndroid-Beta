package defpackage;

import android.view.View;
import java.util.HashMap;
public final class gda extends sz0 implements tw7 {
    public final ma4 O1;
    public final l61 P1;
    public final rhb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public jmc U1;

    public gda(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.wu7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gda.<init>(org.telegram.ui.ActionBar.e, long, int, wu7):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, false, new ys8(this, (byte) 21), this.H0);
        this.U1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131744279, null);
    }

    public final void U0() {
        int abs;
        ma4 ma4Var = this.O1;
        int K0 = ma4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ma4Var.M0() - K0) + 1;
        }
        rhb rhbVar = this.Q1;
        if (rhbVar != null) {
            int i = K0 + abs;
            int i2 = rhbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                rhbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        ykc G;
        jmc jmcVar = this.U1;
        if (jmcVar == null || i == 0 || (G = jmcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof fc7) {
            fc7 fc7Var = (fc7) obj;
            int i1 = fc7Var.i1();
            Integer valueOf = Integer.valueOf(i1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(i1));
                G.e = false;
                ((nua) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(i1), fc7Var.l);
                G.e = true;
                ((nua) view).j(true, true);
            }
            l61 l61Var = this.P1;
            l61Var.setEnabled(!hashMap.isEmpty());
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.F5 && ((rhb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        xw7.f(this.a).b(this, xw7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        xw7.f(this.a).n(this, xw7.F5);
    }
}
