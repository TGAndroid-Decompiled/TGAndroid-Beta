package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class oi3 implements az1, hfb {
    public final gk3 a;

    public oi3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem F0() {
        return null;
    }

    @Override
    public final boolean H0(long j) {
        return false;
    }

    @Override
    public final boolean L0() {
        return false;
    }

    @Override
    public final ru1 R() {
        return null;
    }

    @Override
    public final void R0(CharSequence charSequence, boolean z, boolean z2) {
        gk3 gk3Var = this.a;
        hl.e3(new oh3(gk3Var, (byte) 18), 100L);
        lia liaVar = gk3Var.I2;
        if (liaVar != null) {
            if (z) {
                if (liaVar.h) {
                    liaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            ie3 ie3Var = gk3Var.J2;
            if (ie3Var != null) {
                hl.r(ie3Var);
            }
            ie3 ie3Var2 = new ie3(this, charSequence, (byte) 4);
            gk3Var.J2 = ie3Var2;
            hl.e3(ie3Var2, 1000L);
        }
    }

    @Override
    public final boolean T0() {
        return false;
    }

    @Override
    public final lfb b(long j) {
        ah3 ah3Var;
        ui3 ui3Var = this.a.F0;
        if (ui3Var != null) {
            ah3Var = ui3Var.e(j);
        } else {
            ah3Var = null;
        }
        return lfb.c(ah3Var);
    }

    @Override
    public final void c(long j, jua juaVar) {
        gk3 gk3Var = this.a;
        if (gk3Var.F0 != null) {
            gk3Var.Q4(false, true);
            gk3Var.R = true;
            gk3Var.fragmentView.invalidate();
            if (j != 0 && j != gk3Var.getUserConfig().e()) {
                gk3Var.F0.k(j);
            } else {
                gk3Var.F0.T.g1(0, 0);
            }
            gk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, juaVar, (byte) 2));
            return;
        }
        juaVar.run();
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final TLRPC.Peer l() {
        return null;
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        gk3 gk3Var = this.a;
        ArrayList arrayList = gk3Var.K2;
        if (gk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(th7.a(((Long) gk3Var.K2.get(i3)).longValue(), 0L));
            }
            gk3Var.E2.q(gk3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers y() {
        return null;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void S1() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void d1(CharSequence charSequence) {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void g1() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void B(float f, int i) {
    }

    @Override
    public final void b1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
