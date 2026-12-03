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
public class jj5 implements iz2, bf9, rb8, v8c, yl0, m40, rnc, fd2, f40, a43, ne6 {
    public static jj5 F;
    public final byte a;
    public static final jj5 b = new jj5((byte) 1);
    public static final jj5 c = new jj5((byte) 2);
    public static final jj5 d = new jj5((byte) 3);
    public static final jj5 e = new jj5((byte) 4);
    public static final jj5 f = new jj5((byte) 5);
    public static final jj5 h = new jj5((byte) 6);
    public static final jj5 n = new jj5((byte) 7);
    public static final jj5 r = new jj5((byte) 8);
    public static final jj5 s = new jj5((byte) 9);
    public static final jj5 w = new jj5((byte) 10);
    public static final jj5 x = new jj5((byte) 11);
    public static final jj5 y = new jj5((byte) 12);
    public static final jj5 E = new jj5((byte) 13);

    public jj5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean A1(om omVar) {
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final Object D(sj9 sj9Var) {
        return Integer.valueOf(((ude) sj9Var).b);
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final hj8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final boolean R1(s87 s87Var) {
        return true;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        synchronized (pod.a) {
            Object obj = pod.b;
            synchronized (obj) {
                if (pod.c) {
                    return;
                }
                long b2 = pod.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    pod.d = b2;
                    pod.c = true;
                }
            }
        }
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ii6 ii6Var = kqd.H;
        ((hid) ((ssf) obj).k()).Z();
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
    public onc c(Class cls, b43 b43Var) {
        switch (this.a) {
            case 21:
                b43Var.getClass();
                return j(cls);
            default:
                b43Var.getClass();
                return j(cls);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final onc f(zj2 zj2Var, b43 b43Var) {
        switch (this.a) {
            case 21:
                return ttb.a(this, zj2Var, b43Var);
            default:
                b43Var.getClass();
                Class a = zj2Var.a();
                a.getClass();
                return c(a, b43Var);
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    public final void i(p54 p54Var) {
        p54Var.a(w4f.class, lje.a);
        p54Var.a(lcf.class, pue.a);
        p54Var.a(z4f.class, qje.a);
        p54Var.a(m5f.class, ake.a);
        p54Var.a(e5f.class, wje.a);
        p54Var.a(i5f.class, fke.a);
        p54Var.a(e0f.class, ffe.a);
        p54Var.a(yze.class, zee.a);
        p54Var.a(s2f.class, zhe.a);
        p54Var.a(zbf.class, sse.a);
        p54Var.a(vze.class, tee.a);
        p54Var.a(qze.class, nee.a);
        p54Var.a(y6f.class, ume.a);
        p54Var.a(kef.class, mge.a);
        p54Var.a(a2f.class, zge.a);
        p54Var.a(j1f.class, gge.a);
        p54Var.a(d7f.class, zme.a);
        p54Var.a(pbf.class, ese.a);
        p54Var.a(tbf.class, kse.a);
        p54Var.a(dbf.class, yre.a);
        p54Var.a(d6f.class, ole.a);
        p54Var.a(ief.class, o9e.a);
        p54Var.a(j6f.class, ule.a);
        p54Var.a(i7f.class, fne.a);
        p54Var.a(s8f.class, joe.a);
        p54Var.a(i8f.class, doe.a);
        p54Var.a(x7f.class, wne.a);
        p54Var.a(j9f.class, hpe.a);
        p54Var.a(m9f.class, npe.a);
        p54Var.a(t9f.class, zpe.a);
        p54Var.a(p9f.class, tpe.a);
        p54Var.a(a6f.class, jle.a);
        p54Var.a(w9f.class, eqe.a);
        p54Var.a(z9f.class, iqe.a);
        p54Var.a(caf.class, mqe.a);
        p54Var.a(haf.class, sqe.a);
        p54Var.a(zaf.class, qre.a);
        p54Var.a(waf.class, vre.a);
        p54Var.a(f9f.class, noe.a);
        p54Var.a(t3f.class, dje.a);
        p54Var.a(z8f.class, voe.a);
        p54Var.a(v8f.class, roe.a);
        p54Var.a(dic.class, ape.a);
        p54Var.a(vbf.class, ose.a);
        p54Var.a(vcf.class, ive.a);
        p54Var.a(cxe.class, fbe.a);
        p54Var.a(uwe.class, qae.a);
        p54Var.a(qwe.class, jae.a);
        p54Var.a(ywe.class, wae.a);
        p54Var.a(jxe.class, qbe.a);
        p54Var.a(hxe.class, kbe.a);
        p54Var.a(nxe.class, wbe.a);
        p54Var.a(qxe.class, bce.a);
        p54Var.a(kye.class, ide.a);
        p54Var.a(sye.class, nde.a);
        p54Var.a(vye.class, rde.a);
        p54Var.a(j3e.class, t8e.a);
        p54Var.a(p3e.class, e9e.a);
        p54Var.a(kn2.class, y8e.a);
        p54Var.a(c3f.class, rie.a);
        p54Var.a(k0f.class, mfe.a);
        p54Var.a(kxd.class, z3e.a);
        p54Var.a(t9.class, g4e.a);
        p54Var.a(a1f.class, wfe.a);
        p54Var.a(uxd.class, y4e.a);
        p54Var.a(lv5.class, e5e.a);
        p54Var.a(vzd.class, f6e.a);
        p54Var.a(nzd.class, l6e.a);
        p54Var.a(fyd.class, k5e.a);
        p54Var.a(ayd.class, r5e.a);
        p54Var.a(w0e.class, q6e.a);
        p54Var.a(k0e.class, u6e.a);
        p54Var.a(j1e.class, z6e.a);
        p54Var.a(d1e.class, d7e.a);
        p54Var.a(e3e.class, m8e.a);
        p54Var.a(y2e.class, q8e.a);
        p54Var.a(t1e.class, i7e.a);
        p54Var.a(p1e.class, n7e.a);
        p54Var.a(e2e.class, s7e.a);
        p54Var.a(a2e.class, w7e.a);
        p54Var.a(ndf.class, rte.a);
        p54Var.a(xcf.class, rfe.a);
        p54Var.a(gdf.class, ble.a);
        p54Var.a(edf.class, wke.a);
        p54Var.a(zcf.class, uge.a);
        p54Var.a(kdf.class, kte.a);
        p54Var.a(idf.class, hte.a);
        p54Var.a(rdf.class, xte.a);
        p54Var.a(cdf.class, fie.a);
        p54Var.a(zdf.class, rve.a);
        p54Var.a(wdf.class, wve.a);
        p54Var.a(tdf.class, ove.a);
        p54Var.a(acf.class, bue.a);
        p54Var.a(w2f.class, lie.a);
        p54Var.a(y3f.class, hje.a);
        p54Var.a(kwe.class, u9e.a);
        p54Var.a(e2f.class, she.a);
        p54Var.a(p3f.class, wie.a);
        p54Var.a(e1f.class, bge.a);
        p54Var.a(w5f.class, qke.a);
        p54Var.a(q5f.class, lke.a);
        p54Var.a(axd.class, v3e.a);
        p54Var.a(ocf.class, vue.a);
        p54Var.a(tcf.class, eve.a);
        p54Var.a(qcf.class, ave.a);
        p54Var.a(fwe.class, h9e.a);
        p54Var.a(kze.class, gee.a);
        p54Var.a(gze.class, cee.a);
        p54Var.a(aze.class, yde.a);
        p54Var.a(m6f.class, ame.a);
        p54Var.a(u6f.class, qme.a);
        p54Var.a(p6f.class, gme.a);
        p54Var.a(jzd.class, w5e.a);
        p54Var.a(dzd.class, a6e.a);
        p54Var.a(kaf.class, xqe.a);
        p54Var.a(vaf.class, mre.a);
        p54Var.a(oaf.class, cre.a);
        p54Var.a(saf.class, hre.a);
        p54Var.a(r2e.class, b8e.a);
        p54Var.a(l2e.class, f8e.a);
        p54Var.a(fcf.class, kue.a);
        p54Var.a(ccf.class, fue.a);
    }

    @Override
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    public onc j(Class cls) {
        switch (this.a) {
            case 21:
                return new se6();
            default:
                return nxe.a(cls);
        }
    }

    @Override
    public final boolean j1(s87 s87Var) {
        return cq1.a(s87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
        return false;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final zrb l2() {
        return null;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            m40.o.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            m40.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            nf6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void C0(ld2 ld2Var) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void G1(ld2 ld2Var) {
    }

    @Override
    public final void I1(ld2 ld2Var) {
    }

    @Override
    public final void J0(ld2 ld2Var) {
    }

    @Override
    public final void N0(ld2 ld2Var) {
    }

    @Override
    public final void N1(ld2 ld2Var) {
    }

    @Override
    public final void O(ld2 ld2Var) {
    }

    @Override
    public final void Q(ld2 ld2Var) {
    }

    @Override
    public final void T(s87 s87Var) {
    }

    @Override
    public final void T0(ld2 ld2Var) {
    }

    @Override
    public final void X0(ld2 ld2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(ld2 ld2Var) {
    }

    @Override
    public final void d0(s87 s87Var) {
    }

    @Override
    public final void e2(ld2 ld2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void m2(ld2 ld2Var) {
    }

    @Override
    public final void n1(p87 p87Var) {
    }

    @Override
    public final void v1(ld2 ld2Var) {
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ld2 ld2Var, q88 q88Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void f1(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void v(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
