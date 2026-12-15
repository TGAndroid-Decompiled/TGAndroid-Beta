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
public class am5 implements c03, si9, jf8, gdc, jm0, y40, bsc, sd2, r40, w43, hh6 {
    public static am5 F;
    public final byte a;
    public static final am5 b = new am5((byte) 1);
    public static final am5 c = new am5((byte) 2);
    public static final am5 d = new am5((byte) 3);
    public static final am5 e = new am5((byte) 4);
    public static final am5 f = new am5((byte) 5);
    public static final am5 h = new am5((byte) 6);
    public static final am5 n = new am5((byte) 7);
    public static final am5 r = new am5((byte) 8);
    public static final am5 s = new am5((byte) 9);
    public static final am5 w = new am5((byte) 10);
    public static final am5 x = new am5((byte) 11);
    public static final am5 y = new am5((byte) 12);
    public static final am5 E = new am5((byte) 13);

    public am5(byte b2) {
        this.a = b2;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(bb7 bb7Var) {
        return ds1.a(bb7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final iwb B2() {
        return null;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final ym8 Y1() {
        return null;
    }

    @Override
    public final void a() {
        synchronized (zsd.a) {
            Object obj = zsd.b;
            synchronized (obj) {
                if (zsd.c) {
                    return;
                }
                long b2 = zsd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    zsd.d = b2;
                    zsd.c = true;
                }
            }
        }
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cl6 cl6Var = uud.H;
        ((smd) ((dxf) obj).k()).Z();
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
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    public final void d(n64 n64Var) {
        n64Var.a(h9f.class, wne.a);
        n64Var.a(vgf.class, aze.a);
        n64Var.a(k9f.class, boe.a);
        n64Var.a(nha.class, loe.a);
        n64Var.a(p9f.class, hoe.a);
        n64Var.a(u9f.class, qoe.a);
        n64Var.a(p4f.class, qje.a);
        n64Var.a(j4f.class, kje.a);
        n64Var.a(d7f.class, kme.a);
        n64Var.a(kgf.class, dxe.a);
        n64Var.a(or6.class, eje.a);
        n64Var.a(b4f.class, yie.a);
        n64Var.a(jbf.class, fre.a);
        n64Var.a(uif.class, xke.a);
        n64Var.a(l6f.class, kle.a);
        n64Var.a(u5f.class, rke.a);
        n64Var.a(obf.class, kre.a);
        n64Var.a(zff.class, pwe.a);
        n64Var.a(dgf.class, vwe.a);
        n64Var.a(nff.class, jwe.a);
        n64Var.a(paf.class, zpe.a);
        n64Var.a(sif.class, zde.a);
        n64Var.a(uaf.class, fqe.a);
        n64Var.a(tbf.class, qre.a);
        n64Var.a(cdf.class, use.a);
        n64Var.a(tcf.class, ose.a);
        n64Var.a(icf.class, hse.a);
        n64Var.a(mmc.class, ste.a);
        n64Var.a(wdf.class, yte.a);
        n64Var.a(def.class, kue.a);
        n64Var.a(zdf.class, eue.a);
        n64Var.a(laf.class, upe.a);
        n64Var.a(gef.class, pue.a);
        n64Var.a(jef.class, tue.a);
        n64Var.a(mef.class, xue.a);
        n64Var.a(ref.class, dve.a);
        n64Var.a(jff.class, bwe.a);
        n64Var.a(gff.class, gwe.a);
        n64Var.a(qdf.class, yse.a);
        n64Var.a(e8f.class, one.a);
        n64Var.a(jdf.class, gte.a);
        n64Var.a(fdf.class, cte.a);
        n64Var.a(ndf.class, lte.a);
        n64Var.a(fgf.class, zwe.a);
        n64Var.a(fhf.class, tze.a);
        n64Var.a(n1f.class, qfe.a);
        n64Var.a(f1f.class, bfe.a);
        n64Var.a(b1f.class, uee.a);
        n64Var.a(j1f.class, hfe.a);
        n64Var.a(u1f.class, bge.a);
        n64Var.a(s1f.class, vfe.a);
        n64Var.a(y1f.class, hge.a);
        n64Var.a(b2f.class, mge.a);
        n64Var.a(v2f.class, the.a);
        n64Var.a(d3f.class, yhe.a);
        n64Var.a(g3f.class, cie.a);
        n64Var.a(u7e.class, ede.a);
        n64Var.a(fo2.class, pde.a);
        n64Var.a(x7e.class, jde.a);
        n64Var.a(n7f.class, cne.a);
        n64Var.a(v4f.class, xje.a);
        n64Var.a(v1e.class, k8e.a);
        n64Var.a(w9.class, r8e.a);
        n64Var.a(l5f.class, hke.a);
        n64Var.a(f2e.class, j9e.a);
        n64Var.a(by5.class, p9e.a);
        n64Var.a(g4e.class, qae.a);
        n64Var.a(y3e.class, wae.a);
        n64Var.a(q2e.class, v9e.a);
        n64Var.a(l2e.class, cae.a);
        n64Var.a(h5e.class, bbe.a);
        n64Var.a(v4e.class, fbe.a);
        n64Var.a(u5e.class, kbe.a);
        n64Var.a(o5e.class, obe.a);
        n64Var.a(p7e.class, xce.a);
        n64Var.a(j7e.class, bde.a);
        n64Var.a(e6e.class, tbe.a);
        n64Var.a(a6e.class, ybe.a);
        n64Var.a(p6e.class, dce.a);
        n64Var.a(l6e.class, hce.a);
        n64Var.a(xhf.class, cye.a);
        n64Var.a(hhf.class, cke.a);
        n64Var.a(qhf.class, mpe.a);
        n64Var.a(ohf.class, hpe.a);
        n64Var.a(jhf.class, fle.a);
        n64Var.a(pge.class, vxe.a);
        n64Var.a(thf.class, sxe.a);
        n64Var.a(bif.class, iye.a);
        n64Var.a(mhf.class, qme.a);
        n64Var.a(jif.class, c0f.a);
        n64Var.a(gif.class, h0f.a);
        n64Var.a(dif.class, zze.a);
        n64Var.a(lgf.class, mye.a);
        n64Var.a(h7f.class, wme.a);
        n64Var.a(j8f.class, sne.a);
        n64Var.a(v0f.class, fee.a);
        n64Var.a(p6f.class, dme.a);
        n64Var.a(a8f.class, hne.a);
        n64Var.a(p5f.class, mke.a);
        n64Var.a(haf.class, bpe.a);
        n64Var.a(baf.class, woe.a);
        n64Var.a(l1e.class, g8e.a);
        n64Var.a(ygf.class, gze.a);
        n64Var.a(dhf.class, pze.a);
        n64Var.a(ahf.class, lze.a);
        n64Var.a(q0f.class, sde.a);
        n64Var.a(v3f.class, rie.a);
        n64Var.a(r3f.class, nie.a);
        n64Var.a(l3f.class, jie.a);
        n64Var.a(xaf.class, lqe.a);
        n64Var.a(fbf.class, bre.a);
        n64Var.a(bbf.class, rqe.a);
        n64Var.a(t3e.class, hae.a);
        n64Var.a(n3e.class, lae.a);
        n64Var.a(uef.class, ive.a);
        n64Var.a(fff.class, xve.a);
        n64Var.a(yef.class, nve.a);
        n64Var.a(cff.class, sve.a);
        n64Var.a(c7e.class, mce.a);
        n64Var.a(w6e.class, qce.a);
        n64Var.a(pgf.class, vye.a);
        n64Var.a(mgf.class, qye.a);
    }

    @Override
    public yrc e(Class cls, x43 x43Var) {
        switch (this.a) {
            case 21:
                x43Var.getClass();
                return g(cls);
            default:
                x43Var.getClass();
                return g(cls);
        }
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final yrc f(uk2 uk2Var, x43 x43Var) {
        switch (this.a) {
            case 21:
                return l4c.a(this, uk2Var, x43Var);
            default:
                x43Var.getClass();
                Class a = uk2Var.a();
                a.getClass();
                return e(a, x43Var);
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(bb7 bb7Var) {
        return true;
    }

    public yrc g(Class cls) {
        switch (this.a) {
            case 21:
                return new mh6();
            default:
                return f2f.a(cls);
        }
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            y40.o.h(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            y40.m.h(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            hi6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final Object w(en9 en9Var) {
        return Integer.valueOf(((fie) en9Var).b);
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(ya7 ya7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(bb7 bb7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void l0(bb7 bb7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
