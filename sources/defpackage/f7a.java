package defpackage;

import android.view.View;
import java.util.HashMap;
public final class f7a extends zy0 implements jr7 {
    public final x84 O1;
    public final o51 P1;
    public final wab Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public oec U1;

    public f7a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.tx7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7a.<init>(org.telegram.ui.ActionBar.e, long, int, tx7):void");
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, false, new bn8(this, (byte) 20), this.H0);
        this.U1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131744447, null);
    }

    public final void T0() {
        int abs;
        x84 x84Var = this.O1;
        int K0 = x84Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(x84Var.M0() - K0) + 1;
        }
        wab wabVar = this.Q1;
        if (wabVar != null) {
            int i = K0 + abs;
            int i2 = wabVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                wabVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        fdc G;
        oec oecVar = this.U1;
        if (oecVar == null || i == 0 || (G = oecVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof a87) {
            a87 a87Var = (a87) obj;
            int e1 = a87Var.e1();
            Integer valueOf = Integer.valueOf(e1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(e1));
                G.e = false;
                ((ioa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(e1), a87Var.l);
                G.e = true;
                ((ioa) view).i(true, true);
            }
            o51 o51Var = this.P1;
            o51Var.setEnabled(!hashMap.isEmpty());
            o51Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.A5 && ((wab) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        nr7.f(this.a).b(this, nr7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        nr7.f(this.a).n(this, nr7.A5);
    }
}
