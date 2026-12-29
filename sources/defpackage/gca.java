package defpackage;

import android.view.View;
import java.util.HashMap;
public final class gca extends d01 implements ax7 {
    public final ib4 R1;
    public final w61 S1;
    public final pfb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public f8f X1;

    public gca(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.bv7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gca.<init>(org.telegram.ui.ActionBar.e, long, int, bv7):void");
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new ps8(this, (byte) 21), this.K0);
        this.X1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131744218, null);
    }

    public final void U0() {
        int abs;
        ib4 ib4Var = this.R1;
        int K0 = ib4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ib4Var.M0() - K0) + 1;
        }
        pfb pfbVar = this.T1;
        if (pfbVar != null) {
            int i = K0 + abs;
            int i2 = pfbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                pfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        v6f G;
        f8f f8fVar = this.X1;
        if (f8fVar == null || i == 0 || (G = f8fVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof dc7) {
            dc7 dc7Var = (dc7) obj;
            int j1 = dc7Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((qsa) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), dc7Var.l);
                G.e = true;
                ((qsa) view).j(true, true);
            }
            w61 w61Var = this.S1;
            w61Var.setEnabled(!hashMap.isEmpty());
            w61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G5 && ((pfb) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        ex7.f(this.a).b(this, ex7.G5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        ex7.f(this.a).n(this, ex7.G5);
    }
}
