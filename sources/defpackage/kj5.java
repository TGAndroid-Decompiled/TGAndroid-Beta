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
public class kj5 implements iz2, cf9, sb8, w8c, yl0, m40, snc, fd2, f40, a43, oe6 {
    public static kj5 F;
    public final byte a;
    public static final kj5 b = new kj5((byte) 1);
    public static final kj5 c = new kj5((byte) 2);
    public static final kj5 d = new kj5((byte) 3);
    public static final kj5 e = new kj5((byte) 4);
    public static final kj5 f = new kj5((byte) 5);
    public static final kj5 h = new kj5((byte) 6);
    public static final kj5 n = new kj5((byte) 7);
    public static final kj5 r = new kj5((byte) 8);
    public static final kj5 s = new kj5((byte) 9);
    public static final kj5 w = new kj5((byte) 10);
    public static final kj5 x = new kj5((byte) 11);
    public static final kj5 y = new kj5((byte) 12);
    public static final kj5 E = new kj5((byte) 13);

    public kj5(byte b2) {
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
    public final Object D(tj9 tj9Var) {
        return Integer.valueOf(((vde) tj9Var).b);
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
    public final boolean R1(t87 t87Var) {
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
        synchronized (qod.a) {
            Object obj = qod.b;
            synchronized (obj) {
                if (qod.c) {
                    return;
                }
                long b2 = qod.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    qod.d = b2;
                    qod.c = true;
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
        ji6 ji6Var = lqd.H;
        ((iid) ((tsf) obj).k()).Z();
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
    public pnc c(Class cls, b43 b43Var) {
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
    public final pnc f(zj2 zj2Var, b43 b43Var) {
        switch (this.a) {
            case 21:
                return utb.a(this, zj2Var, b43Var);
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
        p54Var.a(x4f.class, mje.a);
        p54Var.a(mcf.class, que.a);
        p54Var.a(a5f.class, rje.a);
        p54Var.a(n5f.class, bke.a);
        p54Var.a(f5f.class, xje.a);
        p54Var.a(j5f.class, gke.a);
        p54Var.a(f0f.class, gfe.a);
        p54Var.a(zze.class, afe.a);
        p54Var.a(t2f.class, aie.a);
        p54Var.a(acf.class, tse.a);
        p54Var.a(wze.class, uee.a);
        p54Var.a(rze.class, oee.a);
        p54Var.a(z6f.class, vme.a);
        p54Var.a(lef.class, nge.a);
        p54Var.a(b2f.class, ahe.a);
        p54Var.a(k1f.class, hge.a);
        p54Var.a(e7f.class, ane.a);
        p54Var.a(qbf.class, fse.a);
        p54Var.a(ubf.class, lse.a);
        p54Var.a(ebf.class, zre.a);
        p54Var.a(e6f.class, ple.a);
        p54Var.a(jef.class, p9e.a);
        p54Var.a(k6f.class, vle.a);
        p54Var.a(j7f.class, gne.a);
        p54Var.a(t8f.class, koe.a);
        p54Var.a(j8f.class, eoe.a);
        p54Var.a(y7f.class, xne.a);
        p54Var.a(k9f.class, ipe.a);
        p54Var.a(n9f.class, ope.a);
        p54Var.a(u9f.class, aqe.a);
        p54Var.a(q9f.class, upe.a);
        p54Var.a(b6f.class, kle.a);
        p54Var.a(x9f.class, fqe.a);
        p54Var.a(aaf.class, jqe.a);
        p54Var.a(daf.class, nqe.a);
        p54Var.a(iaf.class, tqe.a);
        p54Var.a(abf.class, rre.a);
        p54Var.a(xaf.class, wre.a);
        p54Var.a(g9f.class, ooe.a);
        p54Var.a(u3f.class, eje.a);
        p54Var.a(a9f.class, woe.a);
        p54Var.a(w8f.class, soe.a);
        p54Var.a(eic.class, bpe.a);
        p54Var.a(wbf.class, pse.a);
        p54Var.a(wcf.class, jve.a);
        p54Var.a(dxe.class, gbe.a);
        p54Var.a(vwe.class, rae.a);
        p54Var.a(rwe.class, kae.a);
        p54Var.a(zwe.class, xae.a);
        p54Var.a(kxe.class, rbe.a);
        p54Var.a(ixe.class, lbe.a);
        p54Var.a(oxe.class, xbe.a);
        p54Var.a(rxe.class, cce.a);
        p54Var.a(lye.class, jde.a);
        p54Var.a(tye.class, ode.a);
        p54Var.a(wye.class, sde.a);
        p54Var.a(k3e.class, u8e.a);
        p54Var.a(q3e.class, f9e.a);
        p54Var.a(kn2.class, z8e.a);
        p54Var.a(d3f.class, sie.a);
        p54Var.a(l0f.class, nfe.a);
        p54Var.a(lxd.class, a4e.a);
        p54Var.a(t9.class, h4e.a);
        p54Var.a(b1f.class, xfe.a);
        p54Var.a(vxd.class, z4e.a);
        p54Var.a(mv5.class, f5e.a);
        p54Var.a(wzd.class, g6e.a);
        p54Var.a(ozd.class, m6e.a);
        p54Var.a(gyd.class, l5e.a);
        p54Var.a(byd.class, s5e.a);
        p54Var.a(x0e.class, r6e.a);
        p54Var.a(l0e.class, v6e.a);
        p54Var.a(k1e.class, a7e.a);
        p54Var.a(e1e.class, e7e.a);
        p54Var.a(f3e.class, n8e.a);
        p54Var.a(z2e.class, r8e.a);
        p54Var.a(u1e.class, j7e.a);
        p54Var.a(q1e.class, o7e.a);
        p54Var.a(f2e.class, t7e.a);
        p54Var.a(b2e.class, x7e.a);
        p54Var.a(odf.class, ste.a);
        p54Var.a(ycf.class, sfe.a);
        p54Var.a(hdf.class, cle.a);
        p54Var.a(fdf.class, xke.a);
        p54Var.a(adf.class, vge.a);
        p54Var.a(ldf.class, lte.a);
        p54Var.a(jdf.class, ite.a);
        p54Var.a(sdf.class, yte.a);
        p54Var.a(ddf.class, gie.a);
        p54Var.a(aef.class, sve.a);
        p54Var.a(xdf.class, xve.a);
        p54Var.a(udf.class, pve.a);
        p54Var.a(bcf.class, cue.a);
        p54Var.a(x2f.class, mie.a);
        p54Var.a(z3f.class, ije.a);
        p54Var.a(lwe.class, v9e.a);
        p54Var.a(f2f.class, the.a);
        p54Var.a(q3f.class, xie.a);
        p54Var.a(f1f.class, cge.a);
        p54Var.a(x5f.class, rke.a);
        p54Var.a(r5f.class, mke.a);
        p54Var.a(bxd.class, w3e.a);
        p54Var.a(pcf.class, wue.a);
        p54Var.a(ucf.class, fve.a);
        p54Var.a(rcf.class, bve.a);
        p54Var.a(gwe.class, i9e.a);
        p54Var.a(lze.class, hee.a);
        p54Var.a(hze.class, dee.a);
        p54Var.a(bze.class, zde.a);
        p54Var.a(n6f.class, bme.a);
        p54Var.a(v6f.class, rme.a);
        p54Var.a(q6f.class, hme.a);
        p54Var.a(kzd.class, x5e.a);
        p54Var.a(ezd.class, b6e.a);
        p54Var.a(laf.class, yqe.a);
        p54Var.a(waf.class, nre.a);
        p54Var.a(paf.class, dre.a);
        p54Var.a(taf.class, ire.a);
        p54Var.a(s2e.class, c8e.a);
        p54Var.a(m2e.class, g8e.a);
        p54Var.a(gcf.class, lue.a);
        p54Var.a(dcf.class, gue.a);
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
                return new te6();
            default:
                return oxe.a(cls);
        }
    }

    @Override
    public final boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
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
            of6.i("Illegal use of PassThroughAudioResampler");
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
    public final void T(t87 t87Var) {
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
    public final void d0(t87 t87Var) {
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
    public final void n1(q87 q87Var) {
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
    public final void M1(ld2 ld2Var, r88 r88Var) {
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
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
