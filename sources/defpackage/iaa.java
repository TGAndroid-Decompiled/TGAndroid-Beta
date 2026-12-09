package defpackage;

import android.view.View;
import java.util.HashMap;
public final class iaa extends wz0 implements zu7 {
    public final z94 O1;
    public final l61 P1;
    public final keb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public bic U1;

    public iaa(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.dt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iaa.<init>(org.telegram.ui.ActionBar.e, long, int, dt7):void");
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 21), this.H0);
        this.U1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131744388, null);
    }

    public final void T0() {
        int abs;
        z94 z94Var = this.O1;
        int K0 = z94Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(z94Var.M0() - K0) + 1;
        }
        keb kebVar = this.Q1;
        if (kebVar != null) {
            int i = K0 + abs;
            int i2 = kebVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                kebVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        sgc G;
        bic bicVar = this.U1;
        if (bicVar == null || i == 0 || (G = bicVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof pa7) {
            pa7 pa7Var = (pa7) obj;
            int f1 = pa7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((ora) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), pa7Var.l);
                G.e = true;
                ((ora) view).i(true, true);
            }
            l61 l61Var = this.P1;
            l61Var.setEnabled(!hashMap.isEmpty());
            l61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.C5 && ((keb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        dv7.f(this.a).b(this, dv7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        dv7.f(this.a).n(this, dv7.C5);
    }
}
