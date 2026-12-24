package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class j75 implements a22 {
    public final TL_stars.TL_starGiftUnique a;
    public final m75 b;

    public j75(m75 m75Var, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = m75Var;
        this.a = tL_starGiftUnique;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
        b(charSequence);
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final nx1 K() {
        return null;
    }

    @Override
    public final void W0(CharSequence charSequence) {
        b(charSequence);
    }

    @Override
    public final boolean Y0() {
        return false;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    public final void b(CharSequence charSequence) {
        int i;
        boolean z;
        m75 m75Var = this.b;
        kp kpVar = m75Var.u1;
        m75Var.k1.a(this.a, hwc.h(m75Var.a).e(), m75Var.q1.getTextWithEntities(), xo6.M0(2131749590, null), true);
        int codePointCount = Character.codePointCount(charSequence, 0, charSequence.length());
        m75Var.y1 = codePointCount;
        int i2 = m75Var.x1;
        if (i2 > 0 && (i = i2 - codePointCount) <= 15) {
            if (i < -9999) {
                i = -9999;
            }
            String E = xo6.E(i, ',');
            if (kpVar.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            kpVar.c(E, z, true);
            if (kpVar.getVisibility() != 0) {
                kpVar.setVisibility(0);
                kpVar.setAlpha(0.0f);
                kpVar.setScaleX(0.5f);
                kpVar.setScaleY(0.5f);
            }
            kpVar.animate().setListener(null).cancel();
            kpVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                n9c.U(kpVar, l8c.j7, m75Var.K0);
                return;
            } else {
                n9c.U(kpVar, l8c.s6, m75Var.K0);
                return;
            }
        }
        kpVar.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new so4(this, (byte) 6));
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int e() {
        return 0;
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override
    public final int w0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void H0() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void v1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    @Override
    public final void t(float f, int i) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }
}
