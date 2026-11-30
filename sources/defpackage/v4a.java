package defpackage;

import android.view.View;
import java.util.HashMap;
public final class v4a extends oy0 implements ap7 {
    public final z74 S1;
    public final d51 T1;
    public final l8b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public ccc Y1;

    public v4a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.iv7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4a.<init>(org.telegram.ui.ActionBar.e, long, int, iv7):void");
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 19), this.J0);
        this.Y1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131744447, null);
    }

    public final void Z0() {
        int abs;
        z74 z74Var = this.S1;
        int K0 = z74Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(z74Var.M0() - K0) + 1;
        }
        l8b l8bVar = this.U1;
        if (l8bVar != null) {
            int i = K0 + abs;
            int i2 = l8bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                l8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        tac G;
        ccc cccVar = this.Y1;
        if (cccVar == null || i == 0 || (G = cccVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof y57) {
            y57 y57Var = (y57) obj;
            int e1 = y57Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((vla) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), y57Var.l);
                G.e = true;
                ((vla) view).i(true, true);
            }
            d51 d51Var = this.T1;
            d51Var.setEnabled(!hashMap.isEmpty());
            d51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.A5 && ((l8b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        ep7.f(this.a).b(this, ep7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        ep7.f(this.a).n(this, ep7.A5);
    }
}
