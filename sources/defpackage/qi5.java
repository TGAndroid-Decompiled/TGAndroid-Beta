package defpackage;

import android.graphics.RectF;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public class qi5 implements py2, le9, bb8, b8c, ml0, z30, tmc, sc2, s30, h33, ud6 {
    public static qi5 F;
    public final byte a;
    public static final qi5 b = new qi5((byte) 1);
    public static final qi5 c = new qi5((byte) 2);
    public static final qi5 d = new qi5((byte) 3);
    public static final qi5 e = new qi5((byte) 4);
    public static final qi5 f = new qi5((byte) 5);
    public static final qi5 h = new qi5((byte) 6);
    public static final qi5 n = new qi5((byte) 7);
    public static final qi5 r = new qi5((byte) 8);
    public static final qi5 s = new qi5((byte) 9);
    public static final qi5 w = new qi5((byte) 10);
    public static final qi5 x = new qi5((byte) 11);
    public static final qi5 y = new qi5((byte) 12);
    public static final qi5 E = new qi5((byte) 13);

    public qi5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean A0(long j) {
        return false;
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final Object J(dj9 dj9Var) {
        return Integer.valueOf(((vce) dj9Var).b);
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final ri8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        return false;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void a() {
        synchronized (pnd.a) {
            Object obj = pnd.b;
            synchronized (obj) {
                if (pnd.c) {
                    return;
                }
                long b2 = pnd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    pnd.d = b2;
                    pnd.c = true;
                }
            }
        }
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ph6 ph6Var = kpd.H;
        ((ihd) ((srf) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public qmc c(Class cls, i33 i33Var) {
        switch (this.a) {
            case 21:
                i33Var.getClass();
                return i(cls);
            default:
                i33Var.getClass();
                return i(cls);
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void f(v44 v44Var) {
        v44Var.a(y3f.class, mie.a);
        v44Var.a(lbf.class, qte.a);
        v44Var.a(b4f.class, rie.a);
        v44Var.a(o4f.class, bje.a);
        v44Var.a(g4f.class, xie.a);
        v44Var.a(k4f.class, gje.a);
        v44Var.a(gze.class, gee.a);
        v44Var.a(aze.class, aee.a);
        v44Var.a(u1f.class, ahe.a);
        v44Var.a(zaf.class, tre.a);
        v44Var.a(xye.class, ude.a);
        v44Var.a(sye.class, ode.a);
        v44Var.a(z5f.class, vle.a);
        v44Var.a(kdf.class, nfe.a);
        v44Var.a(c1f.class, age.a);
        v44Var.a(l0f.class, hfe.a);
        v44Var.a(e6f.class, ame.a);
        v44Var.a(paf.class, fre.a);
        v44Var.a(taf.class, lre.a);
        v44Var.a(daf.class, zqe.a);
        v44Var.a(e5f.class, pke.a);
        v44Var.a(idf.class, p8e.a);
        v44Var.a(k5f.class, vke.a);
        v44Var.a(j6f.class, gme.a);
        v44Var.a(s7f.class, kne.a);
        v44Var.a(j7f.class, ene.a);
        v44Var.a(y6f.class, xme.a);
        v44Var.a(j8f.class, ioe.a);
        v44Var.a(m8f.class, ooe.a);
        v44Var.a(t8f.class, ape.a);
        v44Var.a(p8f.class, uoe.a);
        v44Var.a(b5f.class, kke.a);
        v44Var.a(w8f.class, fpe.a);
        v44Var.a(z8f.class, jpe.a);
        v44Var.a(c9f.class, npe.a);
        v44Var.a(h9f.class, tpe.a);
        v44Var.a(z9f.class, rqe.a);
        v44Var.a(w9f.class, wqe.a);
        v44Var.a(f8f.class, one.a);
        v44Var.a(v2f.class, eie.a);
        v44Var.a(z7f.class, wne.a);
        v44Var.a(v7f.class, sne.a);
        v44Var.a(ghc.class, boe.a);
        v44Var.a(vaf.class, pre.a);
        v44Var.a(vbf.class, kue.a);
        v44Var.a(ewe.class, gae.a);
        v44Var.a(wve.class, r9e.a);
        v44Var.a(sve.class, k9e.a);
        v44Var.a(awe.class, x9e.a);
        v44Var.a(lwe.class, rae.a);
        v44Var.a(jwe.class, lae.a);
        v44Var.a(pwe.class, xae.a);
        v44Var.a(swe.class, cbe.a);
        v44Var.a(mxe.class, jce.a);
        v44Var.a(uxe.class, oce.a);
        v44Var.a(xxe.class, sce.a);
        v44Var.a(j2e.class, u7e.a);
        v44Var.a(p2e.class, f8e.a);
        v44Var.a(wm2.class, z7e.a);
        v44Var.a(e2f.class, she.a);
        v44Var.a(mze.class, nee.a);
        v44Var.a(kwd.class, z2e.a);
        v44Var.a(s9.class, g3e.a);
        v44Var.a(c0f.class, xee.a);
        v44Var.a(uwd.class, z3e.a);
        v44Var.a(su5.class, f4e.a);
        v44Var.a(vyd.class, g5e.a);
        v44Var.a(nyd.class, m5e.a);
        v44Var.a(fxd.class, l4e.a);
        v44Var.a(axd.class, s4e.a);
        v44Var.a(wzd.class, r5e.a);
        v44Var.a(kzd.class, v5e.a);
        v44Var.a(j0e.class, a6e.a);
        v44Var.a(d0e.class, e6e.a);
        v44Var.a(e2e.class, n7e.a);
        v44Var.a(y1e.class, r7e.a);
        v44Var.a(t0e.class, j6e.a);
        v44Var.a(p0e.class, o6e.a);
        v44Var.a(e1e.class, t6e.a);
        v44Var.a(a1e.class, x6e.a);
        v44Var.a(ncf.class, sse.a);
        v44Var.a(xbf.class, see.a);
        v44Var.a(gcf.class, cke.a);
        v44Var.a(ecf.class, xje.a);
        v44Var.a(zbf.class, vfe.a);
        v44Var.a(kcf.class, lse.a);
        v44Var.a(icf.class, ise.a);
        v44Var.a(rcf.class, yse.a);
        v44Var.a(ccf.class, ghe.a);
        v44Var.a(zcf.class, tue.a);
        v44Var.a(wcf.class, yue.a);
        v44Var.a(tcf.class, que.a);
        v44Var.a(abf.class, cte.a);
        v44Var.a(y1f.class, mhe.a);
        v44Var.a(a3f.class, iie.a);
        v44Var.a(mve.class, v8e.a);
        v44Var.a(g1f.class, tge.a);
        v44Var.a(r2f.class, xhe.a);
        v44Var.a(g0f.class, cfe.a);
        v44Var.a(x4f.class, rje.a);
        v44Var.a(s4f.class, mje.a);
        v44Var.a(bwd.class, v2e.a);
        v44Var.a(obf.class, xte.a);
        v44Var.a(tbf.class, gue.a);
        v44Var.a(qbf.class, cue.a);
        v44Var.a(hve.class, i8e.a);
        v44Var.a(mye.class, hde.a);
        v44Var.a(iye.class, dde.a);
        v44Var.a(cye.class, zce.a);
        v44Var.a(n5f.class, ble.a);
        v44Var.a(v5f.class, rle.a);
        v44Var.a(q5f.class, hle.a);
        v44Var.a(jyd.class, x4e.a);
        v44Var.a(dyd.class, b5e.a);
        v44Var.a(k9f.class, ype.a);
        v44Var.a(v9f.class, nqe.a);
        v44Var.a(o9f.class, dqe.a);
        v44Var.a(s9f.class, iqe.a);
        v44Var.a(r1e.class, c7e.a);
        v44Var.a(l1e.class, g7e.a);
        v44Var.a(fbf.class, lte.a);
        v44Var.a(cbf.class, gte.a);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float g1() {
        return 0.0f;
    }

    @Override
    public final int h1() {
        return 0;
    }

    public qmc i(Class cls) {
        switch (this.a) {
            case 21:
                return new zd6();
            default:
                return pwe.a(cls);
        }
    }

    @Override
    public final qmc j(mj2 mj2Var, i33 i33Var) {
        switch (this.a) {
            case 21:
                return nsb.a(this, mj2Var, i33Var);
            default:
                i33Var.getClass();
                Class a = mj2Var.a();
                a.getClass();
                return c(a, i33Var);
        }
    }

    @Override
    public final void j0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        return false;
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final frb p2() {
        return null;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            z30.o.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            z30.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ue6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int u0() {
        return 0;
    }

    @Override
    public final float w0() {
        return -1.0f;
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final float y0() {
        return -1.0f;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void T(a87 a87Var) {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(yc2 yc2Var) {
    }

    @Override
    public final void e0(a87 a87Var) {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void q1(x77 x77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, a88 a88Var) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void d2(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final int p1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void u(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
