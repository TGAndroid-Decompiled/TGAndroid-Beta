package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class faa extends wz0 implements zu7 {
    public final int O1;
    public final j5b P1;
    public final HashSet Q1;
    public final z94 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public wz5 U1;
    public final s45 V1;
    public final s45 W1;
    public bic X1;
    public yv5 Y1;
    public boolean Z1;
    public int a2;

    public faa(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.r71 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.faa.<init>(org.telegram.ui.ActionBar.e, long, int, r71):void");
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 20), this.H0);
        this.X1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131750201, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        yv5 yv5Var = this.Y1;
        int i = yv5Var.a;
        int i2 = this.s0;
        int i3 = yv5Var.d;
        this.S1.setPadding(i + i2, 0, yv5Var.c + i2, i3);
    }

    public final boolean U0() {
        hf9 hf9Var = this.j1;
        if (hf9Var != null && hf9Var.H) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                if (hf9Var.getChildAt(i) instanceof bo4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final sbd V(sbd sbdVar) {
        this.Y1 = bm.I0(sbdVar, false);
        T0();
        return sbd.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i == dv7.J3 && (bicVar = this.X1) != null) {
            bicVar.O(true);
            if (U0()) {
                this.P1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        dv7.f(this.a).n(this, dv7.J3);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            s45 s45Var = this.V1;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.d6, this.H0));
            }
            s45 s45Var2 = this.W1;
            if (s45Var2 != null) {
                s45Var2.a(nwb.w0(nwb.a7, this.H0));
            }
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
