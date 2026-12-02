package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class s7a extends lz0 implements as7 {
    public final int O1;
    public final t2b P1;
    public final HashSet Q1;
    public final r94 R1;
    public final FrameLayout S1;
    public final a61 T1;
    public cy5 U1;
    public final y25 V1;
    public final y25 W1;
    public lfc X1;
    public fu5 Y1;
    public boolean Z1;
    public int a2;

    public s7a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.g71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7a.<init>(org.telegram.ui.ActionBar.e, long, int, g71):void");
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 19), this.H0);
        this.X1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return pf6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(ol.M(9.0f) + this.Y1.a + this.s0, 0, ol.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        fu5 fu5Var = this.Y1;
        int i = fu5Var.a;
        int i2 = this.s0;
        int i3 = fu5Var.d;
        this.S1.setPadding(i + i2, 0, fu5Var.c + i2, i3);
    }

    public final boolean U0() {
        mc9 mc9Var = this.j1;
        if (mc9Var != null && mc9Var.H) {
            for (int i = 0; i < mc9Var.getChildCount(); i++) {
                if (mc9Var.getChildAt(i) instanceof ln4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final e9d V(e9d e9dVar) {
        this.Y1 = ol.I0(e9dVar, false);
        T0();
        return e9d.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lfc lfcVar;
        if (i == es7.H3 && (lfcVar = this.X1) != null) {
            lfcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        es7.f(this.a).n(this, es7.H3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            y25 y25Var = this.V1;
            if (y25Var != null) {
                y25Var.a(xtb.v0(xtb.d6, this.H0));
            }
            y25 y25Var2 = this.W1;
            if (y25Var2 != null) {
                y25Var2.a(xtb.v0(xtb.a7, this.H0));
            }
            int v0 = xtb.v0(xtb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
