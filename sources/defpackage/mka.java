package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class mka extends e11 implements a38 {
    public final int R1;
    public final jgb S1;
    public final HashSet T1;
    public final we4 U1;
    public final FrameLayout V1;
    public final z71 W1;
    public y66 X1;
    public final bb5 Y1;
    public final bb5 Z1;
    public wde a2;
    public t26 b2;
    public boolean c2;
    public int d2;

    public mka(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.f91 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mka.<init>(org.telegram.ui.ActionBar.e, long, int, f91):void");
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 20), this.K0);
        this.a2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(an.M(9.0f) + this.b2.a + this.v0, 0, an.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        t26 t26Var = this.b2;
        int i = t26Var.a;
        int i2 = this.v0;
        int i3 = t26Var.d;
        this.V1.setPadding(i + i2, 0, t26Var.c + i2, i3);
    }

    @Override
    public final w9f V(w9f w9fVar) {
        this.b2 = an.J0(w9fVar, false);
        U0();
        return w9f.b;
    }

    public final boolean V0() {
        oo9 oo9Var = this.m1;
        if (oo9Var != null && oo9Var.K) {
            for (int i = 0; i < oo9Var.getChildCount(); i++) {
                if (oo9Var.getChildAt(i) instanceof it4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wde wdeVar;
        if (i == e38.M3 && (wdeVar = this.a2) != null) {
            wdeVar.O(true);
            if (V0()) {
                this.S1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        e38.f(this.a).n(this, e38.M3);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            bb5 bb5Var = this.Y1;
            if (bb5Var != null) {
                bb5Var.a(ord.u0(ord.X5, this.K0));
            }
            bb5 bb5Var2 = this.Z1;
            if (bb5Var2 != null) {
                bb5Var2.a(ord.u0(ord.U6, this.K0));
            }
            int u0 = ord.u0(ord.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
