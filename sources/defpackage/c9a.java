package defpackage;

import android.view.View;
import java.util.HashMap;
public final class c9a extends mz0 implements nt7 {
    public final r94 O1;
    public final b61 P1;
    public final fdb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public ahc U1;

    public c9a(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.pr7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.<init>(org.telegram.ui.ActionBar.e, long, int, pr7):void");
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 21), this.H0);
        this.U1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131744396, null);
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
        fdb fdbVar = this.Q1;
        if (fdbVar != null) {
            int i = K0 + abs;
            int i2 = fdbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                fdbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        rfc G;
        ahc ahcVar = this.U1;
        if (ahcVar == null || i == 0 || (G = ahcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            int f1 = e97Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((fqa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), e97Var.l);
                G.e = true;
                ((fqa) view).i(true, true);
            }
            b61 b61Var = this.P1;
            b61Var.setEnabled(!hashMap.isEmpty());
            b61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.C5 && ((fdb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        rt7.f(this.a).b(this, rt7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        rt7.f(this.a).n(this, rt7.C5);
    }
}
