package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class bja extends k01 implements r18 {
    public final int R1;
    public final reb S1;
    public final HashSet T1;
    public final zd4 U1;
    public final FrameLayout V1;
    public final f71 W1;
    public y56 X1;
    public final y95 Y1;
    public final y95 Z1;
    public ksc a2;
    public u16 b2;
    public boolean c2;
    public int d2;

    public bja(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.l81 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bja.<init>(org.telegram.ui.ActionBar.e, long, int, l81):void");
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new zx8(this, (byte) 20), this.K0);
        this.a2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131750174, null);
    }

    public final void T0() {
        this.m1.setPadding(cm.M(9.0f) + this.b2.a + this.v0, 0, cm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        u16 u16Var = this.b2;
        int i = u16Var.a;
        int i2 = this.v0;
        int i3 = u16Var.d;
        this.V1.setPadding(i + i2, 0, u16Var.c + i2, i3);
    }

    @Override
    public final cod U(cod codVar) {
        this.b2 = cm.I0(codVar, false);
        T0();
        return cod.b;
    }

    public final boolean U0() {
        bn9 bn9Var = this.m1;
        if (bn9Var != null && bn9Var.K) {
            for (int i = 0; i < bn9Var.getChildCount(); i++) {
                if (bn9Var.getChildAt(i) instanceof js4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i == v18.J3 && (kscVar = this.a2) != null) {
            kscVar.O(true);
            if (U0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        v18.f(this.a).n(this, v18.J3);
        super.dismiss();
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            y95 y95Var = this.Y1;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.X5, this.K0));
            }
            y95 y95Var2 = this.Z1;
            if (y95Var2 != null) {
                y95Var2.a(j6c.u0(j6c.U6, this.K0));
            }
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            n0(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
