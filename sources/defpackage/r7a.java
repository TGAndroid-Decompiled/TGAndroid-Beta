package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class r7a extends lz0 implements zr7 {
    public final int O1;
    public final s2b P1;
    public final HashSet Q1;
    public final r94 R1;
    public final FrameLayout S1;
    public final a61 T1;
    public by5 U1;
    public final x25 V1;
    public final x25 W1;
    public kfc X1;
    public eu5 Y1;
    public boolean Z1;
    public int a2;

    public r7a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.g71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7a.<init>(org.telegram.ui.ActionBar.e, long, int, g71):void");
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new qn8(this, (byte) 19), this.H0);
        this.X1 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(ol.M(9.0f) + this.Y1.a + this.s0, 0, ol.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        eu5 eu5Var = this.Y1;
        int i = eu5Var.a;
        int i2 = this.s0;
        int i3 = eu5Var.d;
        this.S1.setPadding(i + i2, 0, eu5Var.c + i2, i3);
    }

    public final boolean U0() {
        lc9 lc9Var = this.j1;
        if (lc9Var != null && lc9Var.H) {
            for (int i = 0; i < lc9Var.getChildCount(); i++) {
                if (lc9Var.getChildAt(i) instanceof kn4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final d9d V(d9d d9dVar) {
        this.Y1 = ol.I0(d9dVar, false);
        T0();
        return d9d.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i == ds7.H3 && (kfcVar = this.X1) != null) {
            kfcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ds7.f(this.a).n(this, ds7.H3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            x25 x25Var = this.V1;
            if (x25Var != null) {
                x25Var.a(wtb.v0(wtb.d6, this.H0));
            }
            x25 x25Var2 = this.W1;
            if (x25Var2 != null) {
                x25Var2.a(wtb.v0(wtb.a7, this.H0));
            }
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
