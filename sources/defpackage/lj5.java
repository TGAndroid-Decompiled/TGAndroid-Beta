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
public class lj5 implements jz2, cf9, sb8, w8c, zl0, n40, snc, gd2, g40, b43, pe6 {
    public static lj5 F;
    public final byte a;
    public static final lj5 b = new lj5((byte) 1);
    public static final lj5 c = new lj5((byte) 2);
    public static final lj5 d = new lj5((byte) 3);
    public static final lj5 e = new lj5((byte) 4);
    public static final lj5 f = new lj5((byte) 5);
    public static final lj5 h = new lj5((byte) 6);
    public static final lj5 n = new lj5((byte) 7);
    public static final lj5 r = new lj5((byte) 8);
    public static final lj5 s = new lj5((byte) 9);
    public static final lj5 w = new lj5((byte) 10);
    public static final lj5 x = new lj5((byte) 11);
    public static final lj5 y = new lj5((byte) 12);
    public static final lj5 E = new lj5((byte) 13);

    public lj5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final Object D(tj9 tj9Var) {
        return Integer.valueOf(((ude) tj9Var).b);
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final ij8 J1() {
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
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override
    public final lw1 S() {
        return null;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(md2 md2Var) {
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
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ki6 ki6Var = kqd.H;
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
    public pnc c(Class cls, c43 c43Var) {
        switch (this.a) {
            case 21:
                c43Var.getClass();
                return j(cls);
            default:
                c43Var.getClass();
                return j(cls);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final pnc f(ak2 ak2Var, c43 c43Var) {
        switch (this.a) {
            case 21:
                return zzb.a(this, ak2Var, c43Var);
            default:
                c43Var.getClass();
                Class a = ak2Var.a();
                a.getClass();
                return c(a, c43Var);
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    public final void i(q54 q54Var) {
        q54Var.a(w4f.class, lje.a);
        q54Var.a(lcf.class, pue.a);
        q54Var.a(z4f.class, qje.a);
        q54Var.a(m5f.class, ake.a);
        q54Var.a(e5f.class, wje.a);
        q54Var.a(i5f.class, fke.a);
        q54Var.a(e0f.class, ffe.a);
        q54Var.a(yze.class, zee.a);
        q54Var.a(s2f.class, zhe.a);
        q54Var.a(zbf.class, sse.a);
        q54Var.a(vze.class, tee.a);
        q54Var.a(qze.class, nee.a);
        q54Var.a(y6f.class, ume.a);
        q54Var.a(kef.class, mge.a);
        q54Var.a(a2f.class, zge.a);
        q54Var.a(j1f.class, gge.a);
        q54Var.a(d7f.class, zme.a);
        q54Var.a(pbf.class, ese.a);
        q54Var.a(tbf.class, kse.a);
        q54Var.a(dbf.class, yre.a);
        q54Var.a(d6f.class, ole.a);
        q54Var.a(ief.class, o9e.a);
        q54Var.a(j6f.class, ule.a);
        q54Var.a(i7f.class, fne.a);
        q54Var.a(s8f.class, joe.a);
        q54Var.a(i8f.class, doe.a);
        q54Var.a(x7f.class, wne.a);
        q54Var.a(j9f.class, hpe.a);
        q54Var.a(m9f.class, npe.a);
        q54Var.a(t9f.class, zpe.a);
        q54Var.a(p9f.class, tpe.a);
        q54Var.a(a6f.class, jle.a);
        q54Var.a(w9f.class, eqe.a);
        q54Var.a(z9f.class, iqe.a);
        q54Var.a(caf.class, mqe.a);
        q54Var.a(haf.class, sqe.a);
        q54Var.a(zaf.class, qre.a);
        q54Var.a(waf.class, vre.a);
        q54Var.a(f9f.class, noe.a);
        q54Var.a(t3f.class, dje.a);
        q54Var.a(z8f.class, voe.a);
        q54Var.a(v8f.class, roe.a);
        q54Var.a(eic.class, ape.a);
        q54Var.a(vbf.class, ose.a);
        q54Var.a(vcf.class, ive.a);
        q54Var.a(cxe.class, fbe.a);
        q54Var.a(uwe.class, qae.a);
        q54Var.a(qwe.class, jae.a);
        q54Var.a(ywe.class, wae.a);
        q54Var.a(jxe.class, qbe.a);
        q54Var.a(hxe.class, kbe.a);
        q54Var.a(nxe.class, wbe.a);
        q54Var.a(qxe.class, bce.a);
        q54Var.a(kye.class, ide.a);
        q54Var.a(sye.class, nde.a);
        q54Var.a(vye.class, rde.a);
        q54Var.a(j3e.class, t8e.a);
        q54Var.a(p3e.class, e9e.a);
        q54Var.a(ln2.class, y8e.a);
        q54Var.a(c3f.class, rie.a);
        q54Var.a(k0f.class, mfe.a);
        q54Var.a(kxd.class, z3e.a);
        q54Var.a(t9.class, g4e.a);
        q54Var.a(a1f.class, wfe.a);
        q54Var.a(uxd.class, y4e.a);
        q54Var.a(nv5.class, e5e.a);
        q54Var.a(vzd.class, f6e.a);
        q54Var.a(nzd.class, l6e.a);
        q54Var.a(fyd.class, k5e.a);
        q54Var.a(ayd.class, r5e.a);
        q54Var.a(w0e.class, q6e.a);
        q54Var.a(k0e.class, u6e.a);
        q54Var.a(j1e.class, z6e.a);
        q54Var.a(d1e.class, d7e.a);
        q54Var.a(e3e.class, m8e.a);
        q54Var.a(y2e.class, q8e.a);
        q54Var.a(t1e.class, i7e.a);
        q54Var.a(p1e.class, n7e.a);
        q54Var.a(e2e.class, s7e.a);
        q54Var.a(a2e.class, w7e.a);
        q54Var.a(ndf.class, rte.a);
        q54Var.a(xcf.class, rfe.a);
        q54Var.a(gdf.class, ble.a);
        q54Var.a(edf.class, wke.a);
        q54Var.a(zcf.class, uge.a);
        q54Var.a(kdf.class, kte.a);
        q54Var.a(idf.class, hte.a);
        q54Var.a(rdf.class, xte.a);
        q54Var.a(cdf.class, fie.a);
        q54Var.a(zdf.class, rve.a);
        q54Var.a(wdf.class, wve.a);
        q54Var.a(tdf.class, ove.a);
        q54Var.a(acf.class, bue.a);
        q54Var.a(w2f.class, lie.a);
        q54Var.a(y3f.class, hje.a);
        q54Var.a(kwe.class, u9e.a);
        q54Var.a(e2f.class, she.a);
        q54Var.a(p3f.class, wie.a);
        q54Var.a(e1f.class, bge.a);
        q54Var.a(w5f.class, qke.a);
        q54Var.a(q5f.class, lke.a);
        q54Var.a(axd.class, v3e.a);
        q54Var.a(ocf.class, vue.a);
        q54Var.a(tcf.class, eve.a);
        q54Var.a(qcf.class, ave.a);
        q54Var.a(fwe.class, h9e.a);
        q54Var.a(kze.class, gee.a);
        q54Var.a(gze.class, cee.a);
        q54Var.a(aze.class, yde.a);
        q54Var.a(m6f.class, ame.a);
        q54Var.a(u6f.class, qme.a);
        q54Var.a(p6f.class, gme.a);
        q54Var.a(jzd.class, w5e.a);
        q54Var.a(dzd.class, a6e.a);
        q54Var.a(kaf.class, xqe.a);
        q54Var.a(vaf.class, mre.a);
        q54Var.a(oaf.class, cre.a);
        q54Var.a(saf.class, hre.a);
        q54Var.a(r2e.class, b8e.a);
        q54Var.a(l2e.class, f8e.a);
        q54Var.a(fcf.class, kue.a);
        q54Var.a(ccf.class, fue.a);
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

    public pnc j(Class cls) {
        switch (this.a) {
            case 21:
                return new ue6();
            default:
                return nxe.a(cls);
        }
    }

    @Override
    public final boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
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
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            n40.o.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            n40.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            pf6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean w0(md2 md2Var) {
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
    public final void A(md2 md2Var) {
    }

    @Override
    public final void C0(md2 md2Var) {
    }

    @Override
    public final void G(md2 md2Var) {
    }

    @Override
    public final void G1(md2 md2Var) {
    }

    @Override
    public final void I1(md2 md2Var) {
    }

    @Override
    public final void J0(md2 md2Var) {
    }

    @Override
    public final void N0(md2 md2Var) {
    }

    @Override
    public final void N1(md2 md2Var) {
    }

    @Override
    public final void O(md2 md2Var) {
    }

    @Override
    public final void Q(md2 md2Var) {
    }

    @Override
    public final void T(u87 u87Var) {
    }

    @Override
    public final void T0(md2 md2Var) {
    }

    @Override
    public final void X0(md2 md2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(md2 md2Var) {
    }

    @Override
    public final void d0(u87 u87Var) {
    }

    @Override
    public final void e2(md2 md2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(md2 md2Var) {
    }

    @Override
    public final void j0(md2 md2Var) {
    }

    @Override
    public final void l(md2 md2Var) {
    }

    @Override
    public final void m2(md2 md2Var) {
    }

    @Override
    public final void n1(r87 r87Var) {
    }

    @Override
    public final void v1(md2 md2Var) {
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(md2 md2Var, int i) {
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override
    public final void q1(md2 md2Var, int i) {
    }

    @Override
    public final void u0(md2 md2Var, long j) {
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void f1(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void v(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
