package defpackage;

import android.view.View;
import java.util.HashMap;
public final class fba extends wz0 implements kv7 {
    public final ma4 O1;
    public final o61 P1;
    public final rfb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public kjc U1;

    public fba(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.nt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fba.<init>(org.telegram.ui.ActionBar.e, long, int, nt7):void");
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, false, new cr8(this, (byte) 21), this.H0);
        this.U1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131744358, null);
    }

    public final void T0() {
        int abs;
        ma4 ma4Var = this.O1;
        int K0 = ma4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(ma4Var.M0() - K0) + 1;
        }
        rfb rfbVar = this.Q1;
        if (rfbVar != null) {
            int i = K0 + abs;
            int i2 = rfbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                rfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        zhc G;
        kjc kjcVar = this.U1;
        if (kjcVar == null || i == 0 || (G = kjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof xa7) {
            xa7 xa7Var = (xa7) obj;
            int f1 = xa7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((qsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), xa7Var.l);
                G.e = true;
                ((qsa) view).i(true, true);
            }
            o61 o61Var = this.P1;
            o61Var.setEnabled(!hashMap.isEmpty());
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.C5 && ((rfb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        ov7.f(this.a).b(this, ov7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        ov7.f(this.a).n(this, ov7.C5);
    }
}
