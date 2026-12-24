package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class h25 implements xz1 {
    public final TL_stars.TL_starGiftUnique a;
    public final k25 b;

    public h25(k25 k25Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = k25Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final ov1 I() {
        return null;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final void O0(CharSequence charSequence) {
        a(charSequence);
    }

    @Override
    public final boolean W0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        k25 k25Var = this.b;
        jo joVar = k25Var.r1;
        k25Var.h1.a(this.a, znc.h(k25Var.a).e(), k25Var.n1.getTextWithEntities(), wi6.M0(2131749623, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        k25Var.v1 = codePointCount;
        int i2 = k25Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = wi6.E(i, ',');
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
                r1c.U(joVar, p0c.j7, k25Var.H0);
                return;
            } else {
                r1c.U(joVar, p0c.s6, k25Var.H0);
                return;
            }
        }
        joVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xx4(this, (byte) 3));
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final TLRPC.Peer h() {
        return null;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override
    public final boolean u0(long j) {
        return false;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void j0(int i) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void n(boolean z) {
    }

    @Override
    public final void n1(boolean z) {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
