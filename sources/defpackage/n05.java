package defpackage;

import android.view.View;
public final class n05 implements vy1 {
    public final nxc a;
    public final q05 b;

    public n05(q05 q05Var, nxc nxcVar) {
        this.b = q05Var;
        this.a = nxcVar;
    }

    @Override
    public final khd L() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override
    public final boolean M0() {
        return false;
    }

    @Override
    public final nu1 X() {
        return null;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        q05 q05Var = this.b;
        xo xoVar = q05Var.v1;
        q05Var.k1.a(this.a, zhf.h(q05Var.a).e(), q05Var.r1.getTextWithEntities(), rf6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        q05Var.z1 = codePointCount;
        int i2 = q05Var.y1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = rf6.E(i, ',');
            if (xoVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            xoVar.c(E, z, true);
            if (xoVar.getVisibility() != 0) {
                xoVar.setVisibility(0);
                xoVar.setAlpha(0.0f);
                xoVar.setScaleX(0.5f);
                xoVar.setScaleY(0.5f);
            }
            xoVar.animate().setListener(null).cancel();
            xoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                bwe.U(xoVar, ave.j7, q05Var.K0);
                return;
            } else {
                bwe.U(xoVar, ave.s6, q05Var.K0);
                return;
            }
        }
        xoVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new qg4(this, (byte) 7));
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final int q0() {
        return 0;
    }

    @Override
    public final int r() {
        return 0;
    }

    @Override
    public final e0d r0() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final bnc t() {
        return null;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override
    public final boolean y0() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void D() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void f1() {
    }

    @Override
    public final void g1() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void X0(int i) {
    }

    @Override
    public final void a1(boolean z) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void v(float f) {
    }

    @Override
    public final void z(boolean z) {
    }

    @Override
    public final void N(float f, int i) {
    }

    @Override
    public final void H0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void K(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void c1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
