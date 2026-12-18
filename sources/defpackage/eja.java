package defpackage;

import android.view.View;
import java.util.HashMap;
public final class eja extends k01 implements r18 {
    public final zd4 R1;
    public final f71 S1;
    public final onb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public ksc X1;

    public eja(org.telegram.ui.ActionBar.e r17, long r18, int r20, defpackage.tz7 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eja.<init>(org.telegram.ui.ActionBar.e, long, int, tz7):void");
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new zx8(this, (byte) 21), this.K0);
        this.X1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131744322, null);
    }

    public final void T0() {
        int abs;
        zd4 zd4Var = this.R1;
        int K0 = zd4Var.K0();
        if (K0 == -1) {
            abs = 0;
        } else {
            abs = Math.abs(zd4Var.M0() - K0) + 1;
        }
        onb onbVar = this.T1;
        if (onbVar != null) {
            int i = K0 + abs;
            int i2 = onbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                onbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        zqc G;
        ksc kscVar = this.X1;
        if (kscVar == null || i == 0 || (G = kscVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            int f1 = ug7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((p0b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ug7Var.l);
                G.e = true;
                ((p0b) view).j(true, true);
            }
            f71 f71Var = this.S1;
            f71Var.setEnabled(!hashMap.isEmpty());
            f71Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.C5 && ((onb) objArr[0]) == this.T1) {
            this.X1.O(false);
            T0();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        v18.f(this.a).b(this, v18.C5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        v18.f(this.a).n(this, v18.C5);
    }
}
