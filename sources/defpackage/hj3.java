package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class hj3 implements mz1, mgb {
    public final yk3 a;

    public hj3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem C0() {
        return null;
    }

    @Override
    public final boolean E0(long j) {
        return false;
    }

    @Override
    public final boolean G0() {
        return false;
    }

    @Override
    public final void H0(CharSequence charSequence, boolean z, boolean z2) {
        yk3 yk3Var = this.a;
        gl.e3(new hi3(yk3Var, (byte) 18), 100L);
        rja rjaVar = yk3Var.I2;
        if (rjaVar != null) {
            if (z) {
                if (rjaVar.h) {
                    rjaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            bi3 bi3Var = yk3Var.J2;
            if (bi3Var != null) {
                gl.r(bi3Var);
            }
            bi3 bi3Var2 = new bi3(this, charSequence, (byte) 3);
            yk3Var.J2 = bi3Var2;
            gl.e3(bi3Var2, 1000L);
        }
    }

    @Override
    public final dv1 J() {
        return null;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final qgb b(long j) {
        th3 th3Var;
        nj3 nj3Var = this.a.F0;
        if (nj3Var != null) {
            th3Var = nj3Var.e(j);
        } else {
            th3Var = null;
        }
        return qgb.c(th3Var);
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void c(long j, ova ovaVar) {
        yk3 yk3Var = this.a;
        if (yk3Var.F0 != null) {
            yk3Var.R4(false, true);
            yk3Var.R = true;
            yk3Var.fragmentView.invalidate();
            if (j != 0 && j != yk3Var.getUserConfig().e()) {
                yk3Var.F0.k(j);
            } else {
                yk3Var.F0.T.g1(0, 0);
            }
            yk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, ovaVar, (byte) 2));
            return;
        }
        ovaVar.run();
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
        yk3 yk3Var = this.a;
        ArrayList arrayList = yk3Var.K2;
        if (yk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(ui7.a(((Long) yk3Var.K2.get(i3)).longValue(), 0L));
            }
            yk3Var.E2.q(yk3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void G1() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void R1() {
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
    public final void c0() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void j1() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s1() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void v1(int i) {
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
