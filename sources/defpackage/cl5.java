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
public class cl5 implements pz2, mh9, de8, ebc, jm0, x40, ypc, nd2, q40, j43, ig6 {
    public static cl5 F;
    public final byte a;
    public static final cl5 b = new cl5((byte) 1);
    public static final cl5 c = new cl5((byte) 2);
    public static final cl5 d = new cl5((byte) 3);
    public static final cl5 e = new cl5((byte) 4);
    public static final cl5 f = new cl5((byte) 5);
    public static final cl5 h = new cl5((byte) 6);
    public static final cl5 n = new cl5((byte) 7);
    public static final cl5 r = new cl5((byte) 8);
    public static final cl5 s = new cl5((byte) 9);
    public static final cl5 w = new cl5((byte) 10);
    public static final cl5 x = new cl5((byte) 11);
    public static final cl5 y = new cl5((byte) 12);
    public static final cl5 E = new cl5((byte) 13);

    public cl5(byte b2) {
        this.a = b2;
    }

    @Override
    public final Object B(wl9 wl9Var) {
        return Integer.valueOf(((bge) wl9Var).b);
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final int F0() {
        return 0;
    }

    @Override
    public final int F1() {
        return 0;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final ul8 J1() {
        return null;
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
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override
    public final void a() {
        synchronized (vqd.a) {
            Object obj = vqd.b;
            synchronized (obj) {
                if (vqd.c) {
                    return;
                }
                long b2 = vqd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    vqd.d = b2;
                    vqd.c = true;
                }
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        dk6 dk6Var = rsd.H;
        ((nkd) ((zuf) obj).k()).Z();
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
    public final boolean b0() {
        return false;
    }

    @Override
    public final int b2() {
        return 0;
    }

    public final void d(w54 w54Var) {
        w54Var.a(c7f.class, rle.a);
        w54Var.a(ref.class, vwe.a);
        w54Var.a(f7f.class, wle.a);
        w54Var.a(s7f.class, gme.a);
        w54Var.a(k7f.class, cme.a);
        w54Var.a(p7f.class, lme.a);
        w54Var.a(k2f.class, mhe.a);
        w54Var.a(e2f.class, ghe.a);
        w54Var.a(y4f.class, fke.a);
        w54Var.a(gef.class, yue.a);
        w54Var.a(b2f.class, ahe.a);
        w54Var.a(w1f.class, uge.a);
        w54Var.a(e9f.class, ape.a);
        w54Var.a(qgf.class, tie.a);
        w54Var.a(g4f.class, gje.a);
        w54Var.a(p3f.class, nie.a);
        w54Var.a(j9f.class, fpe.a);
        w54Var.a(vdf.class, kue.a);
        w54Var.a(zdf.class, que.a);
        w54Var.a(jdf.class, eue.a);
        w54Var.a(k8f.class, une.a);
        w54Var.a(ogf.class, vbe.a);
        w54Var.a(p8f.class, aoe.a);
        w54Var.a(o9f.class, lpe.a);
        w54Var.a(yaf.class, pqe.a);
        w54Var.a(oaf.class, jqe.a);
        w54Var.a(daf.class, cqe.a);
        w54Var.a(pbf.class, nre.a);
        w54Var.a(sbf.class, tre.a);
        w54Var.a(zbf.class, fse.a);
        w54Var.a(vbf.class, zre.a);
        w54Var.a(g8f.class, pne.a);
        w54Var.a(ccf.class, kse.a);
        w54Var.a(fcf.class, ose.a);
        w54Var.a(icf.class, sse.a);
        w54Var.a(ncf.class, yse.a);
        w54Var.a(fdf.class, wte.a);
        w54Var.a(cdf.class, bue.a);
        w54Var.a(mbf.class, tqe.a);
        w54Var.a(z5f.class, jle.a);
        w54Var.a(fbf.class, bre.a);
        w54Var.a(bbf.class, xqe.a);
        w54Var.a(jbf.class, gre.a);
        w54Var.a(bef.class, uue.a);
        w54Var.a(bff.class, oxe.a);
        w54Var.a(ize.class, mde.a);
        w54Var.a(aze.class, xce.a);
        w54Var.a(wye.class, qce.a);
        w54Var.a(eze.class, dde.a);
        w54Var.a(pze.class, xde.a);
        w54Var.a(nze.class, rde.a);
        w54Var.a(tze.class, dee.a);
        w54Var.a(wze.class, iee.a);
        w54Var.a(q0f.class, pfe.a);
        w54Var.a(y0f.class, ufe.a);
        w54Var.a(b1f.class, yfe.a);
        w54Var.a(q5e.class, abe.a);
        w54Var.a(w5e.class, lbe.a);
        w54Var.a(tn2.class, fbe.a);
        w54Var.a(i5f.class, xke.a);
        w54Var.a(q2f.class, the.a);
        w54Var.a(qzd.class, g6e.a);
        w54Var.a(v9.class, n6e.a);
        w54Var.a(g3f.class, die.a);
        w54Var.a(a0e.class, f7e.a);
        w54Var.a(cx5.class, l7e.a);
        w54Var.a(c2e.class, m8e.a);
        w54Var.a(u1e.class, s8e.a);
        w54Var.a(l0e.class, r7e.a);
        w54Var.a(g0e.class, y7e.a);
        w54Var.a(d3e.class, x8e.a);
        w54Var.a(r2e.class, b9e.a);
        w54Var.a(q3e.class, g9e.a);
        w54Var.a(k3e.class, k9e.a);
        w54Var.a(l5e.class, tae.a);
        w54Var.a(f5e.class, xae.a);
        w54Var.a(a4e.class, p9e.a);
        w54Var.a(w3e.class, u9e.a);
        w54Var.a(l4e.class, z9e.a);
        w54Var.a(h4e.class, dae.a);
        w54Var.a(tff.class, xve.a);
        w54Var.a(dff.class, yhe.a);
        w54Var.a(mff.class, hne.a);
        w54Var.a(kff.class, cne.a);
        w54Var.a(fff.class, bje.a);
        w54Var.a(qff.class, qve.a);
        w54Var.a(pff.class, nve.a);
        w54Var.a(xff.class, dwe.a);
        w54Var.a(iff.class, lke.a);
        w54Var.a(fgf.class, xxe.a);
        w54Var.a(cgf.class, cye.a);
        w54Var.a(zff.class, uxe.a);
        w54Var.a(eod.class, hwe.a);
        w54Var.a(c5f.class, rke.a);
        w54Var.a(e6f.class, nle.a);
        w54Var.a(qye.class, bce.a);
        w54Var.a(k4f.class, yje.a);
        w54Var.a(v5f.class, cle.a);
        w54Var.a(k3f.class, iie.a);
        w54Var.a(c8f.class, wme.a);
        w54Var.a(w7f.class, rme.a);
        w54Var.a(hzd.class, c6e.a);
        w54Var.a(uef.class, bxe.a);
        w54Var.a(zef.class, kxe.a);
        w54Var.a(wef.class, gxe.a);
        w54Var.a(lye.class, obe.a);
        w54Var.a(q1f.class, nge.a);
        w54Var.a(m1f.class, jge.a);
        w54Var.a(g1f.class, fge.a);
        w54Var.a(s8f.class, goe.a);
        w54Var.a(a9f.class, woe.a);
        w54Var.a(w8f.class, moe.a);
        w54Var.a(p1e.class, d8e.a);
        w54Var.a(j1e.class, h8e.a);
        w54Var.a(qcf.class, dte.a);
        w54Var.a(bdf.class, ste.a);
        w54Var.a(ucf.class, ite.a);
        w54Var.a(ycf.class, nte.a);
        w54Var.a(y4e.class, iae.a);
        w54Var.a(s4e.class, mae.a);
        w54Var.a(lef.class, qwe.a);
        w54Var.a(ief.class, lwe.a);
    }

    @Override
    public vpc e(Class cls, k43 k43Var) {
        switch (this.a) {
            case 21:
                k43Var.getClass();
                return h(cls);
            default:
                k43Var.getClass();
                return h(cls);
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    public vpc h(Class cls) {
        switch (this.a) {
            case 21:
                return new ng6();
            default:
                return wze.a(cls);
        }
    }

    @Override
    public final vpc i(ik2 ik2Var, k43 k43Var) {
        switch (this.a) {
            case 21:
                return gwb.a(this, ik2Var, k43Var);
            default:
                k43Var.getClass();
                Class a = ik2Var.a();
                a.getClass();
                return e(a, k43Var);
        }
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            x40.o.r(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            x40.m.r(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ih6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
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
    public final void c() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void u1(td2 td2Var, int i) {
    }

    @Override
    public final int A1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void a2(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void u(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
