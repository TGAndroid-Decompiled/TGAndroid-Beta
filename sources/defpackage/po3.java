package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class po3 implements a22, kvb {
    public final gq3 a;

    public po3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        gq3 gq3Var = this.a;
        cn.h3(new rn3(gq3Var, (byte) 18), 100L);
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            if (z) {
                if (txaVar.h) {
                    txaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            dk3 dk3Var = gq3Var.M2;
            if (dk3Var != null) {
                cn.r(dk3Var);
            }
            dk3 dk3Var2 = new dk3(this, charSequence, (byte) 5);
            gq3Var.M2 = dk3Var2;
            cn.h3(dk3Var2, 1000L);
        }
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final nx1 K() {
        return null;
    }

    @Override
    public final boolean Y0() {
        return false;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final ovb b(long j) {
        dn3 dn3Var;
        vo3 vo3Var = this.a.I0;
        if (vo3Var != null) {
            dn3Var = vo3Var.e(j);
        } else {
            dn3Var = null;
        }
        return ovb.c(dn3Var);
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
    public final void f(long j, yx9 yx9Var) {
        gq3 gq3Var = this.a;
        if (gq3Var.I0 != null) {
            gq3Var.Z4(false, true);
            gq3Var.U = true;
            gq3Var.fragmentView.invalidate();
            if (j != 0 && j != gq3Var.getUserConfig().e()) {
                gq3Var.I0.k(j);
            } else {
                gq3Var.I0.W.g1(0, 0);
            }
            gq3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, yx9Var, (byte) 2));
            return;
        }
        yx9Var.run();
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
        gq3 gq3Var = this.a;
        ArrayList arrayList = gq3Var.N2;
        if (gq3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(dt7.a(((Long) gq3Var.N2.get(i3)).longValue(), 0L));
            }
            gq3Var.H2.t(gq3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override
    public final int w0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void H0() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M() {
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
    public final void f0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void W0(CharSequence charSequence) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void v1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void t(float f, int i) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
