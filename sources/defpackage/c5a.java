package defpackage;

import android.view.View;
import java.util.HashMap;
public final class c5a extends nz0 implements kp7 {
    public final t84 S1;
    public final c61 T1;
    public final s8b U1;
    public final HashMap V1;
    public final int W1;
    public int X1;
    public ncc Y1;

    public c5a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.rv7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c5a.<init>(org.telegram.ui.ActionBar.e, long, int, rv7):void");
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, false, new tl8(this, (byte) 19), this.J0);
        this.Y1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131744423, null);
    }

    public final void Z0() {
        int abs;
        t84 t84Var = this.S1;
        int K0 = t84Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(t84Var.M0() - K0) + 1;
        }
        s8b s8bVar = this.U1;
        if (s8bVar != null) {
            int i = K0 + abs;
            int i2 = s8bVar.i();
            int i3 = this.W1;
            if (i > i2 - i3) {
                s8bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean a1(int i, View view) {
        ebc G;
        ncc nccVar = this.Y1;
        if (nccVar == null || i == 0 || (G = nccVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            int e1 = s67Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.V1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((dma) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), s67Var.l);
                G.e = true;
                ((dma) view).i(true, true);
            }
            c61 c61Var = this.T1;
            c61Var.setEnabled(!hashMap.isEmpty());
            c61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.A5 && ((s8b) objArr[0]) == this.U1) {
            this.Y1.O(false);
            Z0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.X1 = this.U1.o();
        op7.f(this.a).b(this, op7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.z(this.X1);
        op7.f(this.a).n(this, op7.A5);
    }
}
