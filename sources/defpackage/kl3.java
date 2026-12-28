package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
public final class kl3 implements yz1, bf9 {
    public final zm3 a;

    public kl3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        boolean z = view instanceof t39;
        zm3 zm3Var = this.a;
        if (z) {
            t39 t39Var = (t39) view;
            if (t39Var.r0) {
                zm3Var.q5(t39Var.getDialogId(), view);
                return true;
            }
        }
        hm3 hm3Var = zm3Var.G0;
        sc8 sc8Var = hm3Var.e0;
        return zm3Var.L4(view, i, f, hm3Var.h0);
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final cic g() {
        return null;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final void j() {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override
    public final boolean l0(long j) {
        return false;
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
        zm3 zm3Var = this.a;
        ArrayList arrayList = zm3Var.N2;
        if (zm3Var.H2 != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(wl7.a(((Long) zm3Var.N2.get(i3)).longValue(), 0L));
            }
            zm3Var.H2.t(zm3Var, arrayList2, charSequence, false, z, i, i2, null);
        }
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final void p(float f) {
        Point point = nm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        zm3 zm3Var = this.a;
        nm.i3(new nk3(zm3Var, (byte) 18), 100L);
        ana anaVar = zm3Var.L2;
        if (anaVar != null) {
            if (z) {
                if (anaVar.h) {
                    anaVar.e(charSequence, true);
                    return;
                }
                return;
            }
            zg3 zg3Var = zm3Var.M2;
            if (zg3Var != null) {
                nm.r(zg3Var);
            }
            zg3 zg3Var2 = new zg3(this, charSequence, (byte) 5);
            zm3Var.M2 = zg3Var2;
            nm.i3(zg3Var2, 1000L);
        }
    }

    @Override
    public final o6d q() {
        return null;
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void N0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r1() {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void F0(CharSequence charSequence) {
    }

    @Override
    public final void O0(int i) {
    }

    @Override
    public final void R0(boolean z) {
    }

    @Override
    public final void a0(int i) {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void v(float f, int i) {
    }

    @Override
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
