package defpackage;

import android.view.View;
import java.util.HashMap;
public final class v7a extends lz0 implements as7 {
    public final r94 O1;
    public final a61 P1;
    public final qbb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public lfc U1;

    public v7a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.ky7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v7a.<init>(org.telegram.ui.ActionBar.e, long, int, ky7):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 20), this.H0);
        this.U1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return pf6.M0(2131744441, null);
    }

    public final void T0() {
        int abs;
        r94 r94Var = this.O1;
        int K0 = r94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(r94Var.M0() - K0) + 1;
        }
        qbb qbbVar = this.Q1;
        if (qbbVar != null) {
            int i = K0 + abs;
            int i2 = qbbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                qbbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        cec G;
        lfc lfcVar = this.U1;
        if (lfcVar == null || i == 0 || (G = lfcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof t87) {
            t87 t87Var = (t87) obj;
            int e1 = t87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((yoa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), t87Var.l);
                G.e = true;
                ((yoa) view).i(true, true);
            }
            a61 a61Var = this.P1;
            a61Var.setEnabled(!hashMap.isEmpty());
            a61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.A5 && ((qbb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        es7.f(this.a).b(this, es7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        es7.f(this.a).n(this, es7.A5);
    }
}
