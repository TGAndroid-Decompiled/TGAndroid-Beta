package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class io3 implements t12, dvb {
    public final zp3 a;

    public io3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    @Override
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
        zp3 zp3Var = this.a;
        an.i3(new kn3(zp3Var, (byte) 18), 100L);
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            if (z) {
                if (kxaVar.h) {
                    kxaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            uj3 uj3Var = zp3Var.M2;
            if (uj3Var != null) {
                an.r(uj3Var);
            }
            uj3 uj3Var2 = new uj3(this, charSequence, (byte) 5);
            zp3Var.M2 = uj3Var2;
            an.i3(uj3Var2, 1000L);
        }
    }

    @Override
    public final gx1 D() {
        return null;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean V0() {
        return false;
    }

    @Override
    public final hvb b(long j) {
        wm3 wm3Var;
        oo3 oo3Var = this.a.I0;
        if (oo3Var != null) {
            wm3Var = oo3Var.e(j);
        } else {
            wm3Var = null;
        }
        return hvb.c(wm3Var);
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int e() {
        return 0;
    }

    @Override
    public final TLRPC.Peer f() {
        return null;
    }

    @Override
    public final void i(long j, l6a l6aVar) {
        zp3 zp3Var = this.a;
        if (zp3Var.I0 != null) {
            zp3Var.Z4(false, true);
            zp3Var.U = true;
            zp3Var.fragmentView.invalidate();
            if (j != 0 && j != zp3Var.getUserConfig().e()) {
                zp3Var.I0.k(j);
            } else {
                zp3Var.I0.W.g1(0, 0);
            }
            zp3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, l6aVar, (byte) 2));
            return;
        }
        l6aVar.run();
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        zp3 zp3Var = this.a;
        ArrayList arrayList = zp3Var.N2;
        if (zp3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(zs7.a(((Long) zp3Var.N2.get(i3)).longValue(), 0L));
            }
            zp3Var.H2.s(zp3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void H0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n1() {
    }

    @Override
    public final void q1() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void K0(CharSequence charSequence) {
    }

    @Override
    public final void e1(int i) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void s(float f, int i) {
    }

    @Override
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
