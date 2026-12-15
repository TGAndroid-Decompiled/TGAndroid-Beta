package defpackage;

import android.view.View;
import java.util.HashMap;
public final class lba extends wz0 implements qv7 {
    public final pa4 O1;
    public final o61 P1;
    public final xfb Q1;
    public final HashMap R1;
    public final int S1;
    public int T1;
    public vjc U1;

    public lba(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.tt7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lba.<init>(org.telegram.ui.ActionBar.e, long, int, tt7):void");
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(gg9Var, getContext(), this.a, 0, false, new ir8(this, (byte) 21), this.H0);
        this.U1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ki6.M0(2131744358, null);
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
        xfb xfbVar = this.Q1;
        if (xfbVar != null) {
            int i = K0 + abs;
            int i2 = xfbVar.i();
            int i3 = this.S1;
            if (i > i2 - i3) {
                xfbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        kic G;
        vjc vjcVar = this.U1;
        if (vjcVar == null || i == 0 || (G = vjcVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof db7) {
            db7 db7Var = (db7) obj;
            int f1 = db7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.R1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((wsa) view).i(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), db7Var.l);
                G.e = true;
                ((wsa) view).i(true, true);
            }
            o61 o61Var = this.P1;
            o61Var.setEnabled(!hashMap.isEmpty());
            o61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.C5 && ((xfb) objArr[0]) == this.Q1) {
            this.U1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T1 = this.Q1.o();
        uv7.f(this.a).b(this, uv7.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Q1.z(this.T1);
        uv7.f(this.a).n(this, uv7.C5);
    }
}
