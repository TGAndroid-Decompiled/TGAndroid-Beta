package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class g15 implements e02 {
    public final TL_stars.TL_starGiftUnique a;
    public final j15 b;

    public g15(j15 j15Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = j15Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final wv1 I() {
        return null;
    }

    @Override
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override
    public final boolean M0(long j) {
        return false;
    }

    @Override
    public final boolean R0() {
        return false;
    }

    @Override
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
        a(charSequence);
    }

    @Override
    public final boolean W0() {
        return false;
    }

    public final void a(CharSequence charSequence) {
        int i;
        boolean z;
        j15 j15Var = this.b;
        io ioVar = j15Var.r1;
        j15Var.h1.a(this.a, djc.h(j15Var.a).e(), j15Var.n1.getTextWithEntities(), jh6.M0(2131749669, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        j15Var.v1 = codePointCount;
        int i2 = j15Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = jh6.E(i, ',');
            if (ioVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            ioVar.c(E, z, true);
            if (ioVar.getVisibility() != 0) {
                ioVar.setVisibility(0);
                ioVar.setAlpha(0.0f);
                ioVar.setScaleX(0.5f);
                ioVar.setScaleY(0.5f);
            }
            ioVar.animate().setListener(null).cancel();
            ioVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                hxb.U(ioVar, jwb.p7, j15Var.H0);
                return;
            } else {
                hxb.U(ioVar, jwb.y6, j15Var.H0);
                return;
            }
        }
        ioVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new ax4(this, (byte) 3));
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final void g1(CharSequence charSequence) {
        a(charSequence);
    }

    @Override
    public final boolean h1() {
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
    public final void A() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void O1(int i) {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void Q1(boolean z) {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m(float f) {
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
    public final void t1() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void x(float f, int i) {
    }

    @Override
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
