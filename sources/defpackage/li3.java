package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class li3 implements az1, aeb {
    public final dk3 a;

    public li3(dk3 dk3Var) {
        this.a = dk3Var;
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
        dk3 dk3Var = this.a;
        gl.e3(new lh3(dk3Var, (byte) 18), 100L);
        fha fhaVar = dk3Var.I2;
        if (fhaVar != null) {
            if (z) {
                if (fhaVar.h) {
                    fhaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            fe3 fe3Var = dk3Var.J2;
            if (fe3Var != null) {
                gl.r(fe3Var);
            }
            fe3 fe3Var2 = new fe3(this, charSequence, (byte) 4);
            dk3Var.J2 = fe3Var2;
            gl.e3(fe3Var2, 1000L);
        }
    }

    @Override
    public final boolean T0() {
        return false;
    }

    @Override
    public final eeb b(long j) {
        xg3 xg3Var;
        ri3 ri3Var = this.a.F0;
        if (ri3Var != null) {
            xg3Var = ri3Var.e(j);
        } else {
            xg3Var = null;
        }
        return eeb.c(xg3Var);
    }

    @Override
    public final void c(long j, bta btaVar) {
        dk3 dk3Var = this.a;
        if (dk3Var.F0 != null) {
            dk3Var.Q4(false, true);
            dk3Var.R = true;
            dk3Var.fragmentView.invalidate();
            if (j != 0 && j != dk3Var.getUserConfig().e()) {
                dk3Var.F0.k(j);
            } else {
                dk3Var.F0.T.g1(0, 0);
            }
            dk3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, btaVar, (byte) 2));
            return;
        }
        btaVar.run();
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
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final void x(CharSequence charSequence, boolean z, int i, int i2, long j) {
        dk3 dk3Var = this.a;
        ArrayList arrayList = dk3Var.K2;
        if (dk3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(qg7.a(((Long) dk3Var.K2.get(i3)).longValue(), 0L));
            }
            dk3Var.E2.q(dk3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void D1() {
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
    public final void n() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D(boolean z) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void d1(CharSequence charSequence) {
    }

    @Override
    public final void o(float f) {
    }

    @Override
    public final void p(boolean z) {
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
