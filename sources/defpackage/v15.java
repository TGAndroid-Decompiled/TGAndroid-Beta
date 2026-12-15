package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class v15 implements e02 {
    public final TL_stars.TL_starGiftUnique a;
    public final y15 b;

    public v15(y15 y15Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = y15Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final vv1 A() {
        return null;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final void T0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override
    public final boolean U0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        y15 y15Var = this.b;
        jo joVar = y15Var.r1;
        y15Var.h1.a(this.a, wkc.h(y15Var.a).e(), y15Var.n1.getTextWithEntities(), fi6.M0(2131749660, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        y15Var.v1 = codePointCount;
        int i2 = y15Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = fi6.E(i, ',');
            if (joVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            joVar.c(E, z, true);
            if (joVar.getVisibility() != 0) {
                joVar.setVisibility(0);
                joVar.setAlpha(0.0f);
                joVar.setScaleX(0.5f);
                joVar.setScaleY(0.5f);
            }
            joVar.animate().setListener(null).cancel();
            joVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                xyb.U(joVar, vxb.j7, y15Var.H0);
                return;
            } else {
                xyb.U(joVar, vxb.s6, y15Var.H0);
                return;
            }
        }
        joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new nx4(this, (byte) 3));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem q0() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers s() {
        return null;
    }

    @Override
    public final boolean s0(long j) {
        return false;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final void w0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void q1(boolean z) {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void v(float f, int i) {
    }

    @Override
    public final void S0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
