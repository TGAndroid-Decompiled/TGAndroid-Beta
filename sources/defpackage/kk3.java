package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class kk3 implements i02, xjb {
    public final bm3 a;

    public kk3(bm3 bm3Var) {
        this.a = bm3Var;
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
    public final zv1 I() {
        return null;
    }

    @Override
    public final boolean L0(long j) {
        return false;
    }

    @Override
    public final boolean Q0() {
        return false;
    }

    @Override
    public final void T0(CharSequence charSequence, boolean z, boolean z2) {
        bm3 bm3Var = this.a;
        bm.g3(new lj3(bm3Var, (byte) 18), 100L);
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            if (z) {
                if (vmaVar.h) {
                    vmaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            gg3 gg3Var = bm3Var.J2;
            if (gg3Var != null) {
                bm.r(gg3Var);
            }
            gg3 gg3Var2 = new gg3(this, charSequence, (byte) 4);
            bm3Var.J2 = gg3Var2;
            bm.g3(gg3Var2, 1000L);
        }
    }

    @Override
    public final boolean V0() {
        return false;
    }

    @Override
    public final bkb a(long j) {
        yi3 yi3Var;
        qk3 qk3Var = this.a.F0;
        if (qk3Var != null) {
            yi3Var = qk3Var.e(j);
        } else {
            yi3Var = null;
        }
        return bkb.c(yi3Var);
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void b(long j, zya zyaVar) {
        bm3 bm3Var = this.a;
        if (bm3Var.F0 != null) {
            bm3Var.R4(false, true);
            bm3Var.R = true;
            bm3Var.fragmentView.invalidate();
            if (j != 0 && j != bm3Var.getUserConfig().e()) {
                bm3Var.F0.k(j);
            } else {
                bm3Var.F0.T.g1(0, 0);
            }
            bm3Var.f0[0].a.getViewTreeObserver().addOnPreDrawListener(new z(this, zyaVar, (byte) 2));
            return;
        }
        zyaVar.run();
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean g1() {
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
        bm3 bm3Var = this.a;
        ArrayList arrayList = bm3Var.K2;
        if (bm3Var.E2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(ll7.a(((Long) bm3Var.K2.get(i3)).longValue(), 0L));
            }
            bm3Var.E2.r(bm3Var, arrayList2, charSequence, false, z, i, i2, null);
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
    public final void A0(int i) {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void F1(int i) {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void P1(boolean z) {
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void U0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void Y1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void f1(CharSequence charSequence) {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s1() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void Q1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
