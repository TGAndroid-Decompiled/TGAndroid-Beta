package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class bk3 implements a02, fhb {
    public final sl3 a;

    public bk3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override
    public final boolean F0(long j) {
        return false;
    }

    @Override
    public final boolean H0() {
        return false;
    }

    @Override
    public final rv1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        sl3 sl3Var = this.a;
        pl.f3(new bj3(sl3Var, (byte) 18), 100L);
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            if (z) {
                if (hkaVar.h) {
                    hkaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            vi3 vi3Var = sl3Var.J2;
            if (vi3Var != null) {
                pl.r(vi3Var);
            }
            vi3 vi3Var2 = new vi3(this, charSequence, (byte) 3);
            sl3Var.J2 = vi3Var2;
            pl.f3(vi3Var2, 1000L);
        }
    }

    @Override
    public final boolean S0() {
        return false;
    }

    @Override
    public final jhb b(long j) {
        ni3 ni3Var;
        hk3 hk3Var = this.a.F0;
        if (hk3Var != null) {
            ni3Var = hk3Var.e(j);
        } else {
            ni3Var = null;
        }
        return jhb.c(ni3Var);
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void c(long j, hwa hwaVar) {
        sl3 sl3Var = this.a;
        if (sl3Var.F0 != null) {
            sl3Var.R4(false, true);
            sl3Var.R = true;
            sl3Var.fragmentView.invalidate();
            if (j != 0 && j != sl3Var.getUserConfig().e()) {
                sl3Var.F0.k(j);
            } else {
                sl3Var.F0.T.g1(0, 0);
            }
            sl3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, hwaVar, (byte) 2));
            return;
        }
        hwaVar.run();
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
        sl3 sl3Var = this.a;
        ArrayList arrayList = sl3Var.K2;
        if (sl3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(oj7.a(((Long) sl3Var.K2.get(i3)).longValue(), 0L));
            }
            sl3Var.E2.r(sl3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void y(float f, int i) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
