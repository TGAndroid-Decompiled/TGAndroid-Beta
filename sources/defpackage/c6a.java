package defpackage;

import android.view.View;
import java.util.HashMap;
public final class c6a extends oy0 implements hq7 {
    public final b84 S1;
    public final d51 T1;
    public final s9b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public jdc Y1;

    public c6a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.pw7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c6a.<init>(org.telegram.ui.ActionBar.e, long, int, pw7):void");
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 20), this.J0);
        this.Y1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131744447, null);
    }

    public final void Z0() {
        int abs;
        b84 b84Var = this.S1;
        int K0 = b84Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(b84Var.M0() - K0) + 1;
        }
        s9b s9bVar = this.U1;
        if (s9bVar != null) {
            int i = K0 + abs;
            int i2 = s9bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                s9bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        acc G;
        jdc jdcVar = this.Y1;
        if (jdcVar == null || i == 0 || (G = jdcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            int e1 = a77Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((cna) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), a77Var.l);
                G.e = true;
                ((cna) view).i(true, true);
            }
            d51 d51Var = this.T1;
            d51Var.setEnabled(!hashMap.isEmpty());
            d51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.A5 && ((s9b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        lq7.f(this.a).b(this, lq7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        lq7.f(this.a).n(this, lq7.A5);
    }
}
