package defpackage;

import android.view.View;
import java.util.HashMap;
public final class jba extends wz0 implements ov7 {
    public final pa4 O1;
    public final o61 P1;
    public final vfb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public tjc U1;

    public jba(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.rt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jba.<init>(org.telegram.ui.ActionBar.e, long, int, rt7):void");
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, false, new gr8(this, (byte) 21), this.H0);
        this.U1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131744358, null);
    }

    public final void T0() {
        int abs;
        pa4 pa4Var = this.O1;
        int K0 = pa4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(pa4Var.M0() - K0) + 1;
        }
        vfb vfbVar = this.Q1;
        if (vfbVar != null) {
            int i = K0 + abs;
            int i2 = vfbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                vfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        iic G;
        tjc tjcVar = this.U1;
        if (tjcVar == null || i == 0 || (G = tjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof bb7) {
            bb7 bb7Var = (bb7) obj;
            int f1 = bb7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((usa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), bb7Var.l);
                G.e = true;
                ((usa) view).i(true, true);
            }
            o61 o61Var = this.P1;
            o61Var.setEnabled(!hashMap.isEmpty());
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.C5 && ((vfb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        sv7.f(this.a).b(this, sv7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        sv7.f(this.a).n(this, sv7.C5);
    }
}
