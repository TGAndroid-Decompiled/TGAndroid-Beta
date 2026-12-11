package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jk3 implements e02, sjb {
    public final am3 a;

    public jk3(am3 am3Var) {
        this.a = am3Var;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final wv1 I() {
        return null;
    }

    @Override
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override
    public final boolean M0(long j) {
        return false;
    }

    @Override
    public final boolean R0() {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        am3 am3Var = this.a;
        am.g3(new kj3(am3Var, (byte) 18), 100L);
        oma omaVar = am3Var.I2;
        if (omaVar != null) {
            if (z) {
                if (omaVar.h) {
                    omaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            fg3 fg3Var = am3Var.J2;
            if (fg3Var != null) {
                am.r(fg3Var);
            }
            fg3 fg3Var2 = new fg3(this, charSequence, (byte) 4);
            am3Var.J2 = fg3Var2;
            am.g3(fg3Var2, 1000L);
        }
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final wjb a(long j) {
        xi3 xi3Var;
        pk3 pk3Var = this.a.F0;
        if (pk3Var != null) {
            xi3Var = pk3Var.e(j);
        } else {
            xi3Var = null;
        }
        return wjb.c(xi3Var);
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void b(long j, tya tyaVar) {
        am3 am3Var = this.a;
        if (am3Var.F0 != null) {
            am3Var.S4(false, true);
            am3Var.R = true;
            am3Var.fragmentView.invalidate();
            if (j != 0 && j != am3Var.getUserConfig().e()) {
                am3Var.F0.k(j);
            } else {
                am3Var.F0.T.g1(0, 0);
            }
            am3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, tyaVar, (byte) 2));
            return;
        }
        tyaVar.run();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final TLRPC.Peer j() {
        return null;
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
        am3 am3Var = this.a;
        ArrayList arrayList = am3Var.K2;
        if (am3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(yk7.a(((Long) am3Var.K2.get(i3)).longValue(), 0L));
            }
            am3Var.E2.t(am3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void O1(int i) {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void Q1(boolean z) {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g1(CharSequence charSequence) {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
