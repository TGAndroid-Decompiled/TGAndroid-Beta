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
public class jh5 implements ry2, kc9, b98, z5c, bm0, p40, tkc, vc2, i40, j33, nc6 {
    public static jh5 F;
    public final byte a;
    public static final jh5 b = new jh5((byte) 1);
    public static final jh5 c = new jh5((byte) 2);
    public static final jh5 d = new jh5((byte) 3);
    public static final jh5 e = new jh5((byte) 4);
    public static final jh5 f = new jh5((byte) 5);
    public static final jh5 h = new jh5((byte) 6);
    public static final jh5 n = new jh5((byte) 7);
    public static final jh5 r = new jh5((byte) 8);
    public static final jh5 s = new jh5((byte) 9);
    public static final jh5 w = new jh5((byte) 10);
    public static final jh5 x = new jh5((byte) 11);
    public static final jh5 y = new jh5((byte) 12);
    public static final jh5 E = new jh5((byte) 13);

    public jh5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final og8 J1() {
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
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override
    public final iw1 S() {
        return null;
    }

    @Override
    public final Object V(ch9 ch9Var) {
        return Integer.valueOf(((nae) ch9Var).b);
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override
    public final int X() {
        return 0;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        synchronized (bld.a) {
            Object obj = bld.b;
            synchronized (obj) {
                if (bld.c) {
                    return;
                }
                long b2 = bld.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    bld.d = b2;
                    bld.c = true;
                }
            }
        }
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hg6 hg6Var = and.H;
        ((zed) ((kpf) obj).k()).Z();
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
    public final boolean c0() {
        return false;
    }

    public final void e(r44 r44Var) {
        r44Var.a(p1f.class, ege.a);
        r44Var.a(d9f.class, ire.a);
        r44Var.a(s1f.class, jge.a);
        r44Var.a(f2f.class, tge.a);
        r44Var.a(fba.class, pge.a);
        r44Var.a(b2f.class, yge.a);
        r44Var.a(xwe.class, ybe.a);
        r44Var.a(rwe.class, sbe.a);
        r44Var.a(lze.class, ree.a);
        r44Var.a(r8f.class, lpe.a);
        r44Var.a(owe.class, mbe.a);
        r44Var.a(um6.class, gbe.a);
        r44Var.a(r3f.class, nje.a);
        r44Var.a(cbf.class, fde.a);
        r44Var.a(tye.class, sde.a);
        r44Var.a(cye.class, zce.a);
        r44Var.a(w3f.class, sje.a);
        r44Var.a(h8f.class, xoe.a);
        r44Var.a(l8f.class, dpe.a);
        r44Var.a(v7f.class, roe.a);
        r44Var.a(w2f.class, hie.a);
        r44Var.a(abf.class, g6e.a);
        r44Var.a(c3f.class, nie.a);
        r44Var.a(b4f.class, yje.a);
        r44Var.a(k5f.class, cle.a);
        r44Var.a(b5f.class, wke.a);
        r44Var.a(q4f.class, pke.a);
        r44Var.a(b6f.class, ame.a);
        r44Var.a(e6f.class, gme.a);
        r44Var.a(l6f.class, sme.a);
        r44Var.a(h6f.class, mme.a);
        r44Var.a(s2f.class, cie.a);
        r44Var.a(o6f.class, xme.a);
        r44Var.a(r6f.class, bne.a);
        r44Var.a(u6f.class, fne.a);
        r44Var.a(z6f.class, lne.a);
        r44Var.a(r7f.class, joe.a);
        r44Var.a(o7f.class, ooe.a);
        r44Var.a(x5f.class, gle.a);
        r44Var.a(m0f.class, wfe.a);
        r44Var.a(ffc.class, ole.a);
        r44Var.a(n5f.class, kle.a);
        r44Var.a(u5f.class, tle.a);
        r44Var.a(m8f.class, hpe.a);
        r44Var.a(n9f.class, bse.a);
        r44Var.a(vte.class, y7e.a);
        r44Var.a(nte.class, j7e.a);
        r44Var.a(jte.class, c7e.a);
        r44Var.a(rte.class, p7e.a);
        r44Var.a(cue.class, j8e.a);
        r44Var.a(aue.class, d8e.a);
        r44Var.a(gue.class, p8e.a);
        r44Var.a(jue.class, u8e.a);
        r44Var.a(dve.class, bae.a);
        r44Var.a(lve.class, gae.a);
        r44Var.a(ove.class, kae.a);
        r44Var.a(a0e.class, l5e.a);
        r44Var.a(h0e.class, w5e.a);
        r44Var.a(d0e.class, q5e.a);
        r44Var.a(vze.class, kfe.a);
        r44Var.a(dxe.class, fce.a);
        r44Var.a(bud.class, r0e.a);
        r44Var.a(v9.class, y0e.a);
        r44Var.a(txe.class, pce.a);
        r44Var.a(lud.class, q1e.a);
        r44Var.a(gud.class, w1e.a);
        r44Var.a(nwd.class, x2e.a);
        r44Var.a(fwd.class, d3e.a);
        r44Var.a(wud.class, c2e.a);
        r44Var.a(rud.class, j2e.a);
        r44Var.a(oxd.class, i3e.a);
        r44Var.a(cxd.class, m3e.a);
        r44Var.a(byd.class, r3e.a);
        r44Var.a(vxd.class, v3e.a);
        r44Var.a(an2.class, e5e.a);
        r44Var.a(qzd.class, i5e.a);
        r44Var.a(lyd.class, a4e.a);
        r44Var.a(hyd.class, f4e.a);
        r44Var.a(wyd.class, k4e.a);
        r44Var.a(syd.class, o4e.a);
        r44Var.a(faf.class, kqe.a);
        r44Var.a(p9f.class, kce.a);
        r44Var.a(x9f.class, uhe.a);
        r44Var.a(w9f.class, phe.a);
        r44Var.a(r9f.class, nde.a);
        r44Var.a(caf.class, dqe.a);
        r44Var.a(aaf.class, aqe.a);
        r44Var.a(jaf.class, qqe.a);
        r44Var.a(u9f.class, xee.a);
        r44Var.a(raf.class, kse.a);
        r44Var.a(oaf.class, pse.a);
        r44Var.a(laf.class, hse.a);
        r44Var.a(s8f.class, uqe.a);
        r44Var.a(pze.class, efe.a);
        r44Var.a(r0f.class, age.a);
        r44Var.a(dte.class, m6e.a);
        r44Var.a(xye.class, kee.a);
        r44Var.a(i0f.class, pfe.a);
        r44Var.a(xxe.class, uce.a);
        r44Var.a(p2f.class, jhe.a);
        r44Var.a(j2f.class, ehe.a);
        r44Var.a(std.class, n0e.a);
        r44Var.a(g9f.class, ore.a);
        r44Var.a(l9f.class, xre.a);
        r44Var.a(i9f.class, tre.a);
        r44Var.a(yse.class, z5e.a);
        r44Var.a(dwe.class, zae.a);
        r44Var.a(zve.class, vae.a);
        r44Var.a(tve.class, rae.a);
        r44Var.a(e3f.class, tie.a);
        r44Var.a(n3f.class, jje.a);
        r44Var.a(i3f.class, zie.a);
        r44Var.a(awd.class, o2e.a);
        r44Var.a(uvd.class, s2e.a);
        r44Var.a(c7f.class, qne.a);
        r44Var.a(n7f.class, foe.a);
        r44Var.a(g7f.class, vne.a);
        r44Var.a(k7f.class, aoe.a);
        r44Var.a(jzd.class, t4e.a);
        r44Var.a(dzd.class, x4e.a);
        r44Var.a(x8f.class, dre.a);
        r44Var.a(u8f.class, yqe.a);
    }

    @Override
    public qkc f(Class cls, k33 k33Var) {
        switch (this.a) {
            case 21:
                k33Var.getClass();
                return j(cls);
            default:
                k33Var.getClass();
                return j(cls);
        }
    }

    @Override
    public final qkc g(rj2 rj2Var, k33 k33Var) {
        switch (this.a) {
            case 21:
                return yqb.a(this, rj2Var, k33Var);
            default:
                k33Var.getClass();
                Class a = rj2Var.a();
                a.getClass();
                return f(a, k33Var);
        }
    }

    @Override
    public final boolean h() {
        return true;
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

    public qkc j(Class cls) {
        switch (this.a) {
            case 21:
                return new sc6();
            default:
                return aue.a(cls);
        }
    }

    @Override
    public final boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override
    public final dpb l2() {
        return null;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            p40.o.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            p40.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            no5.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final int x0() {
        return 0;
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
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(bd2 bd2Var) {
    }

    @Override
    public final void C0(bd2 bd2Var) {
    }

    @Override
    public final void G(bd2 bd2Var) {
    }

    @Override
    public final void G1(bd2 bd2Var) {
    }

    @Override
    public final void I1(bd2 bd2Var) {
    }

    @Override
    public final void J0(bd2 bd2Var) {
    }

    @Override
    public final void N0(bd2 bd2Var) {
    }

    @Override
    public final void N1(bd2 bd2Var) {
    }

    @Override
    public final void O(bd2 bd2Var) {
    }

    @Override
    public final void Q(bd2 bd2Var) {
    }

    @Override
    public final void T(s67 s67Var) {
    }

    @Override
    public final void T0(bd2 bd2Var) {
    }

    @Override
    public final void X0(bd2 bd2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(bd2 bd2Var) {
    }

    @Override
    public final void d0(s67 s67Var) {
    }

    @Override
    public final void e2(bd2 bd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(bd2 bd2Var) {
    }

    @Override
    public final void j0(bd2 bd2Var) {
    }

    @Override
    public final void k(bd2 bd2Var) {
    }

    @Override
    public final void m2(bd2 bd2Var) {
    }

    @Override
    public final void n1(p67 p67Var) {
    }

    @Override
    public final void v1(bd2 bd2Var) {
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(bd2 bd2Var, float f2, float f3) {
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(bd2 bd2Var, float f2, float f3) {
    }

    @Override
    public final void f1(bd2 bd2Var, float f2, float f3) {
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void u(bd2 bd2Var, float f2, float f3) {
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
