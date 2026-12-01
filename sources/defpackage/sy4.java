package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class sy4 implements mz1 {
    public final TL_stars.TL_starGiftUnique a;
    public final vy4 b;

    public sy4(vy4 vy4Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = vy4Var;
        this.a = tL_starGiftUnique;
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
        b(charSequence);
    }

    @Override
    public final dv1 J() {
        return null;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    public final void b(CharSequence charSequence) {
        int i;
        boolean z;
        vy4 vy4Var = this.b;
        hn hnVar = vy4Var.r1;
        vy4Var.h1.a(this.a, yfc.h(vy4Var.a).e(), vy4Var.n1.getTextWithEntities(), ue6.M0(2131749682, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        vy4Var.v1 = codePointCount;
        int i2 = vy4Var.u1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = ue6.E(i, ',');
            if (hnVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            hnVar.c(E, z, true);
            if (hnVar.getVisibility() != 0) {
                hnVar.setVisibility(0);
                hnVar.setAlpha(0.0f);
                hnVar.setScaleX(0.5f);
                hnVar.setScaleY(0.5f);
            }
            hnVar.animate().setListener(null).cancel();
            hnVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                xtb.U(hnVar, zsb.p7, vy4Var.H0);
                return;
            } else {
                xtb.U(hnVar, zsb.y6, vy4Var.H0);
                return;
            }
        }
        hnVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new rh2(this, (byte) 27));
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
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
