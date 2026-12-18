package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kn3 implements c12, itb {
    public final bp3 a;

    public kn3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
        bp3 bp3Var = this.a;
        cm.g3(new lm3(bp3Var, (byte) 18), 100L);
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            if (z) {
                if (cwaVar.h) {
                    cwaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            gj3 gj3Var = bp3Var.M2;
            if (gj3Var != null) {
                cm.r(gj3Var);
            }
            gj3 gj3Var2 = new gj3(this, charSequence, (byte) 4);
            bp3Var.M2 = gj3Var2;
            cm.g3(gj3Var2, 1000L);
        }
    }

    @Override
    public final ow1 F() {
        return null;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean X0() {
        return false;
    }

    @Override
    public final mtb b(long j) {
        yl3 yl3Var;
        qn3 qn3Var = this.a.I0;
        if (qn3Var != null) {
            yl3Var = qn3Var.e(j);
        } else {
            yl3Var = null;
        }
        return mtb.c(yl3Var);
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
    public final void i(long j, hw9 hw9Var) {
        bp3 bp3Var = this.a;
        if (bp3Var.I0 != null) {
            bp3Var.Z4(false, true);
            bp3Var.U = true;
            bp3Var.fragmentView.invalidate();
            if (j != 0 && j != bp3Var.getUserConfig().e()) {
                bp3Var.I0.k(j);
            } else {
                bp3Var.I0.W.g1(0, 0);
            }
            bp3Var.i0[0].a.getViewTreeObserver().addOnPreDrawListener(new y(this, hw9Var, (byte) 2));
            return;
        }
        hw9Var.run();
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        bp3 bp3Var = this.a;
        ArrayList arrayList = bp3Var.N2;
        if (bp3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(rr7.a(((Long) bp3Var.N2.get(i3)).longValue(), 0L));
            }
            bp3Var.H2.t(bp3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers q() {
        return null;
    }

    @Override
    public final int w0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem x0() {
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
    public final void G0() {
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
    public final void O() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void l() {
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
    public final void x1() {
    }

    @Override
    public final void V0(CharSequence charSequence) {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void s0(int i) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void s(float f, int i) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
