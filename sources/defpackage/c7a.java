package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class c7a extends zy0 implements jr7 {
    public final int O1;
    public final z1b P1;
    public final HashSet Q1;
    public final x84 R1;
    public final FrameLayout S1;
    public final o51 T1;
    public ix5 U1;
    public final e25 V1;
    public final e25 W1;
    public oec X1;
    public lt5 Y1;
    public boolean Z1;
    public int a2;

    public c7a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.u61 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.<init>(org.telegram.ui.ActionBar.e, long, int, u61):void");
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, false, new bn8(this, (byte) 19), this.H0);
        this.X1 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131750200, null);
    }

    public final void T0() {
        this.j1.setPadding(gl.M(9.0f) + this.Y1.a + this.s0, 0, gl.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        lt5 lt5Var = this.Y1;
        int i = lt5Var.a;
        int i2 = this.s0;
        int i3 = lt5Var.d;
        this.S1.setPadding(i + i2, 0, lt5Var.c + i2, i3);
    }

    public final boolean U0() {
        tb9 tb9Var = this.j1;
        if (tb9Var != null && tb9Var.H) {
            for (int i = 0; i < tb9Var.getChildCount(); i++) {
                if (tb9Var.getChildAt(i) instanceof sm4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final e8d V(e8d e8dVar) {
        this.Y1 = gl.I0(e8dVar, false);
        T0();
        return e8d.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oec oecVar;
        if (i == nr7.H3 && (oecVar = this.X1) != null) {
            oecVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        nr7.f(this.a).n(this, nr7.H3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            e25 e25Var = this.V1;
            if (e25Var != null) {
                e25Var.a(ctb.v0(ctb.d6, this.H0));
            }
            e25 e25Var2 = this.W1;
            if (e25Var2 != null) {
                e25Var2.a(ctb.v0(ctb.a7, this.H0));
            }
            int v0 = ctb.v0(ctb.a7, this.H0);
            if (this.Z1 && v0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = v0;
            o0(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
