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
public class cm5 implements c03, ui9, lf8, idc, jm0, y40, dsc, sd2, r40, w43, jh6 {
    public static cm5 F;
    public final byte a;
    public static final cm5 b = new cm5((byte) 1);
    public static final cm5 c = new cm5((byte) 2);
    public static final cm5 d = new cm5((byte) 3);
    public static final cm5 e = new cm5((byte) 4);
    public static final cm5 f = new cm5((byte) 5);
    public static final cm5 h = new cm5((byte) 6);
    public static final cm5 n = new cm5((byte) 7);
    public static final cm5 r = new cm5((byte) 8);
    public static final cm5 s = new cm5((byte) 9);
    public static final cm5 w = new cm5((byte) 10);
    public static final cm5 x = new cm5((byte) 11);
    public static final cm5 y = new cm5((byte) 12);
    public static final cm5 E = new cm5((byte) 13);

    public cm5(byte b2) {
        this.a = b2;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final kwb B2() {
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
    public final an8 Y1() {
        return null;
    }

    @Override
    public final void a() {
        synchronized (btd.a) {
            Object obj = btd.b;
            synchronized (obj) {
                if (btd.c) {
                    return;
                }
                long b2 = btd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    btd.d = b2;
                    btd.c = true;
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
        el6 el6Var = wud.H;
        ((umd) ((fxf) obj).k()).Z();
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
        n64Var.a(j9f.class, yne.a);
        n64Var.a(xgf.class, cze.a);
        n64Var.a(m9f.class, doe.a);
        n64Var.a(pha.class, noe.a);
        n64Var.a(r9f.class, joe.a);
        n64Var.a(w9f.class, soe.a);
        n64Var.a(r4f.class, sje.a);
        n64Var.a(l4f.class, mje.a);
        n64Var.a(f7f.class, mme.a);
        n64Var.a(mgf.class, fxe.a);
        n64Var.a(qr6.class, gje.a);
        n64Var.a(d4f.class, aje.a);
        n64Var.a(lbf.class, hre.a);
        n64Var.a(wif.class, zke.a);
        n64Var.a(n6f.class, mle.a);
        n64Var.a(w5f.class, tke.a);
        n64Var.a(qbf.class, mre.a);
        n64Var.a(bgf.class, rwe.a);
        n64Var.a(fgf.class, xwe.a);
        n64Var.a(pff.class, lwe.a);
        n64Var.a(raf.class, bqe.a);
        n64Var.a(uif.class, bee.a);
        n64Var.a(waf.class, hqe.a);
        n64Var.a(vbf.class, sre.a);
        n64Var.a(edf.class, wse.a);
        n64Var.a(vcf.class, qse.a);
        n64Var.a(kcf.class, jse.a);
        n64Var.a(pmc.class, ute.a);
        n64Var.a(ydf.class, aue.a);
        n64Var.a(fef.class, mue.a);
        n64Var.a(bef.class, gue.a);
        n64Var.a(naf.class, wpe.a);
        n64Var.a(ief.class, rue.a);
        n64Var.a(lef.class, vue.a);
        n64Var.a(oef.class, zue.a);
        n64Var.a(tef.class, fve.a);
        n64Var.a(lff.class, dwe.a);
        n64Var.a(iff.class, iwe.a);
        n64Var.a(sdf.class, ate.a);
        n64Var.a(g8f.class, qne.a);
        n64Var.a(ldf.class, ite.a);
        n64Var.a(hdf.class, ete.a);
        n64Var.a(pdf.class, nte.a);
        n64Var.a(hgf.class, bxe.a);
        n64Var.a(hhf.class, vze.a);
        n64Var.a(p1f.class, sfe.a);
        n64Var.a(h1f.class, dfe.a);
        n64Var.a(d1f.class, wee.a);
        n64Var.a(l1f.class, jfe.a);
        n64Var.a(w1f.class, dge.a);
        n64Var.a(u1f.class, xfe.a);
        n64Var.a(a2f.class, jge.a);
        n64Var.a(d2f.class, oge.a);
        n64Var.a(x2f.class, vhe.a);
        n64Var.a(f3f.class, aie.a);
        n64Var.a(i3f.class, eie.a);
        n64Var.a(w7e.class, gde.a);
        n64Var.a(fo2.class, rde.a);
        n64Var.a(z7e.class, lde.a);
        n64Var.a(p7f.class, ene.a);
        n64Var.a(x4f.class, zje.a);
        n64Var.a(x1e.class, m8e.a);
        n64Var.a(w9.class, t8e.a);
        n64Var.a(n5f.class, jke.a);
        n64Var.a(h2e.class, l9e.a);
        n64Var.a(dy5.class, r9e.a);
        n64Var.a(i4e.class, sae.a);
        n64Var.a(a4e.class, yae.a);
        n64Var.a(s2e.class, x9e.a);
        n64Var.a(n2e.class, eae.a);
        n64Var.a(j5e.class, dbe.a);
        n64Var.a(x4e.class, hbe.a);
        n64Var.a(w5e.class, mbe.a);
        n64Var.a(q5e.class, qbe.a);
        n64Var.a(r7e.class, zce.a);
        n64Var.a(l7e.class, dde.a);
        n64Var.a(g6e.class, vbe.a);
        n64Var.a(c6e.class, ace.a);
        n64Var.a(r6e.class, fce.a);
        n64Var.a(n6e.class, jce.a);
        n64Var.a(zhf.class, eye.a);
        n64Var.a(jhf.class, eke.a);
        n64Var.a(shf.class, ope.a);
        n64Var.a(qhf.class, jpe.a);
        n64Var.a(lhf.class, hle.a);
        n64Var.a(rge.class, xxe.a);
        n64Var.a(vhf.class, uxe.a);
        n64Var.a(dif.class, kye.a);
        n64Var.a(ohf.class, sme.a);
        n64Var.a(lif.class, e0f.a);
        n64Var.a(iif.class, j0f.a);
        n64Var.a(fif.class, b0f.a);
        n64Var.a(ngf.class, oye.a);
        n64Var.a(j7f.class, yme.a);
        n64Var.a(l8f.class, une.a);
        n64Var.a(x0f.class, hee.a);
        n64Var.a(r6f.class, fme.a);
        n64Var.a(c8f.class, jne.a);
        n64Var.a(r5f.class, oke.a);
        n64Var.a(jaf.class, dpe.a);
        n64Var.a(daf.class, yoe.a);
        n64Var.a(n1e.class, i8e.a);
        n64Var.a(ahf.class, ize.a);
        n64Var.a(fhf.class, rze.a);
        n64Var.a(chf.class, nze.a);
        n64Var.a(s0f.class, ude.a);
        n64Var.a(x3f.class, tie.a);
        n64Var.a(t3f.class, pie.a);
        n64Var.a(n3f.class, lie.a);
        n64Var.a(zaf.class, nqe.a);
        n64Var.a(hbf.class, dre.a);
        n64Var.a(dbf.class, tqe.a);
        n64Var.a(v3e.class, jae.a);
        n64Var.a(p3e.class, nae.a);
        n64Var.a(wef.class, kve.a);
        n64Var.a(hff.class, zve.a);
        n64Var.a(aff.class, pve.a);
        n64Var.a(eff.class, uve.a);
        n64Var.a(e7e.class, oce.a);
        n64Var.a(y6e.class, sce.a);
        n64Var.a(rgf.class, xye.a);
        n64Var.a(ogf.class, sye.a);
    }

    @Override
    public asc e(Class cls, x43 x43Var) {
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
    public final asc f(uk2 uk2Var, x43 x43Var) {
        switch (this.a) {
            case 21:
                return n4c.a(this, uk2Var, x43Var);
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
    public final boolean f2(db7 db7Var) {
        return true;
    }

    public asc g(Class cls) {
        switch (this.a) {
            case 21:
                return new oh6();
            default:
                return h2f.a(cls);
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
            ji6.j("Illegal use of PassThroughAudioResampler");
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
    public final Object w(gn9 gn9Var) {
        return Integer.valueOf(((hie) gn9Var).b);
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
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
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
    public final void E1(ab7 ab7Var) {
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
    public final void b0(db7 db7Var) {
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
    public final void l0(db7 db7Var) {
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
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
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
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
