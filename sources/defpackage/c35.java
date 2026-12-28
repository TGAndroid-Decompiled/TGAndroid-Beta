package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class c35 implements yz1 {
    public final TL_stars.TL_starGiftUnique a;
    public final f35 b;

    public c35(f35 f35Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = f35Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final void F0(CharSequence charSequence) {
        c(charSequence);
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    public final void c(CharSequence charSequence) {
        int i;
        boolean z;
        f35 f35Var = this.b;
        vo voVar = f35Var.v1;
        f35Var.k1.a(this.a, b6f.h(f35Var.a).e(), f35Var.r1.getTextWithEntities(), ki6.M0(2131749593, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        f35Var.z1 = codePointCount;
        int i2 = f35Var.y1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = ki6.E(i, ',');
            if (voVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            voVar.c(E, z, true);
            if (voVar.getVisibility() != 0) {
                voVar.setVisibility(0);
                voVar.setAlpha(0.0f);
                voVar.setScaleX(0.5f);
                voVar.setScaleY(0.5f);
            }
            voVar.animate().setListener(null).cancel();
            voVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                cke.U(voVar, aje.j7, f35Var.K0);
                return;
            } else {
                cke.U(voVar, aje.s6, f35Var.K0);
                return;
            }
        }
        voVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ti4(this, (byte) 7));
    }

    @Override
    public final boolean d() {
        return false;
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
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override
    public final boolean l0(long j) {
        return false;
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
        c(charSequence);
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
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
