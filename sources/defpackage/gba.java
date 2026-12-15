package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class gba extends wz0 implements ov7 {
    public final int O1;
    public final v6b P1;
    public final HashSet Q1;
    public final pa4 R1;
    public final FrameLayout S1;
    public final o61 T1;
    public t06 U1;
    public final j55 V1;
    public final j55 W1;
    public tjc X1;
    public vw5 Y1;
    public boolean Z1;
    public int a2;

    public gba(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gba.<init>(org.telegram.ui.ActionBar.e, long, int, u71):void");
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, false, new gr8(this, (byte) 20), this.H0);
        this.X1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131750198, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        vw5 vw5Var = this.Y1;
        int i = vw5Var.a;
        int i2 = this.s0;
        int i3 = vw5Var.d;
        this.S1.setPadding(i + i2, 0, vw5Var.c + i2, i3);
    }

    public final boolean U0() {
        eg9 eg9Var = this.j1;
        if (eg9Var != null && eg9Var.H) {
            for (int i = 0; i < eg9Var.getChildCount(); i++) {
                if (eg9Var.getChildAt(i) instanceof ro4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final pdd V(pdd pddVar) {
        this.Y1 = bm.I0(pddVar, false);
        T0();
        return pdd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i == sv7.J3 && (tjcVar = this.X1) != null) {
            tjcVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        sv7.f(this.a).n(this, sv7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            j55 j55Var = this.V1;
            if (j55Var != null) {
                j55Var.a(eyb.u0(eyb.X5, this.H0));
            }
            j55 j55Var2 = this.W1;
            if (j55Var2 != null) {
                j55Var2.a(eyb.u0(eyb.U6, this.H0));
            }
            int u0 = eyb.u0(eyb.U6, this.H0);
            if (this.Z1 && u0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = u0;
            o0(u0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
