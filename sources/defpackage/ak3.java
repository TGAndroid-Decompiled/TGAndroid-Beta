package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ak3 implements zz1, sib {
    public final rl3 a;

    public ak3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override
    public final int A0() {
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
    public final boolean G0() {
        return false;
    }

    @Override
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
        rl3 rl3Var = this.a;
        pl.f3(new aj3(rl3Var, (byte) 18), 100L);
        nla nlaVar = rl3Var.I2;
        if (nlaVar != null) {
            if (z) {
                if (nlaVar.h) {
                    nlaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            ui3 ui3Var = rl3Var.J2;
            if (ui3Var != null) {
                pl.r(ui3Var);
            }
            ui3 ui3Var2 = new ui3(this, charSequence, (byte) 3);
            rl3Var.J2 = ui3Var2;
            pl.f3(ui3Var2, 1000L);
        }
    }

    @Override
    public final qv1 J() {
        return null;
    }

    @Override
    public final boolean S0() {
        return false;
    }

    @Override
    public final wib a(long j) {
        mi3 mi3Var;
        gk3 gk3Var = this.a.F0;
        if (gk3Var != null) {
            mi3Var = gk3Var.e(j);
        } else {
            mi3Var = null;
        }
        return wib.c(mi3Var);
    }

    @Override
    public final void b(long j, uxa uxaVar) {
        rl3 rl3Var = this.a;
        if (rl3Var.F0 != null) {
            rl3Var.R4(false, true);
            rl3Var.R = true;
            rl3Var.fragmentView.invalidate();
            if (j != 0 && j != rl3Var.getUserConfig().e()) {
                rl3Var.F0.k(j);
            } else {
                rl3Var.F0.T.g1(0, 0);
            }
            rl3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, uxaVar, (byte) 2));
            return;
        }
        uxaVar.run();
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean i() {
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
        rl3 rl3Var = this.a;
        ArrayList arrayList = rl3Var.K2;
        if (rl3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(zj7.a(((Long) rl3Var.K2.get(i3)).longValue(), 0L));
            }
            rl3Var.E2.r(rl3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void I1() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R1() {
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
    public final void c() {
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
    public final void h1() {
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
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void y1() {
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
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
