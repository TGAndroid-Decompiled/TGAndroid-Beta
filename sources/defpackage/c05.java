package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class c05 implements e02 {
    public final TL_stars.TL_starGiftUnique a;
    public final f05 b;

    public c05(f05 f05Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = f05Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final vv1 D() {
        return null;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem K0() {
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
        a(charSequence);
    }

    @Override
    public final boolean V0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        f05 f05Var = this.b;
        ao aoVar = f05Var.r1;
        f05Var.h1.a(this.a, uic.h(f05Var.a).e(), f05Var.n1.getTextWithEntities(), fg6.M0(2131749683, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        f05Var.v1 = codePointCount;
        int i2 = f05Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = fg6.E(i, ',');
            if (aoVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            aoVar.c(E, z, true);
            if (aoVar.getVisibility() != 0) {
                aoVar.setVisibility(0);
                aoVar.setAlpha(0.0f);
                aoVar.setScaleX(0.5f);
                aoVar.setScaleY(0.5f);
            }
            aoVar.animate().setListener(null).cancel();
            aoVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                qwb.U(aoVar, svb.p7, f05Var.H0);
                return;
            } else {
                qwb.U(aoVar, svb.y6, f05Var.H0);
                return;
            }
        }
        aoVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new xw4(this, (byte) 1));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean e0() {
        return true;
    }

    @Override
    public final void f1(CharSequence charSequence) {
        a(charSequence);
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
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void G1() {
    }

    @Override
    public final void N1(int i) {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void P1(boolean z) {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void U0() {
    }

    @Override
    public final void W1() {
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
    public final void b1() {
    }

    @Override
    public final void b2() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o0() {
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
    public final void y() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void d1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void R1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
