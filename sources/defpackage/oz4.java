package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class oz4 implements a02 {
    public final TL_stars.TL_starGiftUnique a;
    public final rz4 b;

    public oz4(rz4 rz4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = rz4Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final int D0() {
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
    public final boolean H0() {
        return false;
    }

    @Override
    public final rv1 J() {
        return null;
    }

    @Override
    public final void L0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override
    public final boolean S0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        boolean z;
        rz4 rz4Var = this.b;
        vn vnVar = rz4Var.r1;
        rz4Var.h1.a(this.a, ygc.h(rz4Var.a).e(), rz4Var.n1.getTextWithEntities(), qf6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        rz4Var.v1 = codePointCount;
        int i2 = rz4Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = qf6.E(i, ',');
            if (vnVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            vnVar.c(E, z, true);
            if (vnVar.getVisibility() != 0) {
                vnVar.setVisibility(0);
                vnVar.setAlpha(0.0f);
                vnVar.setScaleX(0.5f);
                vnVar.setScaleY(0.5f);
            }
            vnVar.animate().setListener(null).cancel();
            vnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                uub.U(vnVar, wtb.p7, rz4Var.H0);
                return;
            } else {
                uub.U(vnVar, wtb.y6, rz4Var.H0);
                return;
            }
        }
        vnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fi2(this, (byte) 27));
    }

    @Override
    public final boolean b0() {
        return true;
    }

    @Override
    public final void c1(CharSequence charSequence) {
        b(charSequence);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean f() {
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
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B1() {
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
    public final void O1() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void S1() {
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
    public final void a() {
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
    public final void m() {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o1() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void t() {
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
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void H1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
