package defpackage;

import android.widget.FrameLayout;
import java.util.HashSet;
public final class s4a extends oy0 implements ap7 {
    public final int S1;
    public final nza T1;
    public final HashSet U1;
    public final z74 V1;
    public final FrameLayout W1;
    public final d51 X1;
    public gv5 Y1;
    public final l05 Z1;
    public final l05 a2;
    public ccc b2;
    public lr5 c2;
    public boolean d2;
    public int e2;

    public s4a(org.telegram.ui.ActionBar.e r20, long r21, int r23, defpackage.j61 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s4a.<init>(org.telegram.ui.ActionBar.e, long, int, j61):void");
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 18), this.J0);
        this.b2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131750200, null);
    }

    @Override
    public final i5d Y(i5d i5dVar) {
        this.c2 = gl.I0(i5dVar, false);
        Z0();
        return i5d.b;
    }

    public final void Z0() {
        this.n1.setPadding(gl.M(9.0f) + this.c2.a + this.u0, 0, gl.M(9.0f) + this.c2.c + this.u0, this.c2.d);
        lr5 lr5Var = this.c2;
        int i = lr5Var.a;
        int i2 = this.u0;
        int i3 = lr5Var.d;
        this.W1.setPadding(i + i2, 0, lr5Var.c + i2, i3);
    }

    public final boolean a1() {
        l99 l99Var = this.n1;
        if (l99Var != null && l99Var.H) {
            for (int i = 0; i < l99Var.getChildCount(); i++) {
                if (l99Var.getChildAt(i) instanceof pl4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ccc cccVar;
        if (i == ep7.I3 && (cccVar = this.b2) != null) {
            cccVar.O(true);
            if (a1()) {
                this.T1.a();
            }
        }
    }

    @Override
    public final void dismiss() {
        ep7.f(this.a).n(this, ep7.I3);
        super.dismiss();
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            l05 l05Var = this.Z1;
            if (l05Var != null) {
                l05Var.a(pqb.v0(pqb.d6, this.J0));
            }
            l05 l05Var2 = this.a2;
            if (l05Var2 != null) {
                l05Var2.a(pqb.v0(pqb.a7, this.J0));
            }
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (this.d2 && v0 == this.e2) {
                return;
            }
            this.d2 = true;
            this.e2 = v0;
            s0(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
