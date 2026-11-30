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
public class og5 implements ux2, ac9, q88, p5c, bl0, p30, hkc, yb2, i30, m23, sb6 {
    public static og5 F;
    public final byte a;
    public static final og5 b = new og5((byte) 1);
    public static final og5 c = new og5((byte) 2);
    public static final og5 d = new og5((byte) 3);
    public static final og5 e = new og5((byte) 4);
    public static final og5 f = new og5((byte) 5);
    public static final og5 h = new og5((byte) 6);
    public static final og5 n = new og5((byte) 7);
    public static final og5 r = new og5((byte) 8);
    public static final og5 s = new og5((byte) 9);
    public static final og5 w = new og5((byte) 10);
    public static final og5 x = new og5((byte) 11);
    public static final og5 y = new og5((byte) 12);
    public static final og5 E = new og5((byte) 13);

    public og5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean A1(gm gmVar) {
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
    public final boolean E(ec2 ec2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ec2 ec2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final Object J(sg9 sg9Var) {
        return Integer.valueOf(((z9e) sg9Var).b);
    }

    @Override
    public final fg8 J1() {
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
    public final String M0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ec2 ec2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final boolean V1(ec2 ec2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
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
        synchronized (okd.a) {
            Object obj = okd.b;
            synchronized (obj) {
                if (okd.c) {
                    return;
                }
                long b2 = okd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    okd.d = b2;
                    okd.c = true;
                }
            }
        }
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        mf6 mf6Var = omd.H;
        ((ned) ((yof) obj).k()).Z();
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

    public final void e(v34 v34Var) {
        v34Var.a(d1f.class, rfe.a);
        v34Var.a(r8f.class, wqe.a);
        v34Var.a(g1f.class, wfe.a);
        v34Var.a(t1f.class, gge.a);
        v34Var.a(zaa.class, cge.a);
        v34Var.a(p1f.class, lge.a);
        v34Var.a(lwe.class, kbe.a);
        v34Var.a(fwe.class, ebe.a);
        v34Var.a(zye.class, fee.a);
        v34Var.a(f8f.class, zoe.a);
        v34Var.a(cwe.class, yae.a);
        v34Var.a(wve.class, sae.a);
        v34Var.a(f3f.class, aje.a);
        v34Var.a(qaf.class, rce.a);
        v34Var.a(hye.class, ede.a);
        v34Var.a(qxe.class, lce.a);
        v34Var.a(k3f.class, fje.a);
        v34Var.a(v7f.class, loe.a);
        v34Var.a(z7f.class, roe.a);
        v34Var.a(j7f.class, foe.a);
        v34Var.a(k2f.class, uhe.a);
        v34Var.a(oaf.class, t5e.a);
        v34Var.a(q2f.class, aie.a);
        v34Var.a(p3f.class, lje.a);
        v34Var.a(y4f.class, qke.a);
        v34Var.a(p4f.class, kke.a);
        v34Var.a(e4f.class, dke.a);
        v34Var.a(p5f.class, ole.a);
        v34Var.a(s5f.class, ule.a);
        v34Var.a(z5f.class, gme.a);
        v34Var.a(v5f.class, ame.a);
        v34Var.a(g2f.class, phe.a);
        v34Var.a(c6f.class, lme.a);
        v34Var.a(f6f.class, pme.a);
        v34Var.a(i6f.class, tme.a);
        v34Var.a(n6f.class, zme.a);
        v34Var.a(f7f.class, xne.a);
        v34Var.a(c7f.class, coe.a);
        v34Var.a(l5f.class, uke.a);
        v34Var.a(a0f.class, jfe.a);
        v34Var.a(uec.class, cle.a);
        v34Var.a(b5f.class, yke.a);
        v34Var.a(i5f.class, hle.a);
        v34Var.a(a8f.class, voe.a);
        v34Var.a(b9f.class, pre.a);
        v34Var.a(jte.class, k7e.a);
        v34Var.a(bte.class, v6e.a);
        v34Var.a(xse.class, o6e.a);
        v34Var.a(fte.class, b7e.a);
        v34Var.a(qte.class, v7e.a);
        v34Var.a(ote.class, p7e.a);
        v34Var.a(ute.class, b8e.a);
        v34Var.a(xte.class, g8e.a);
        v34Var.a(rue.class, n9e.a);
        v34Var.a(zue.class, s9e.a);
        v34Var.a(cve.class, w9e.a);
        v34Var.a(nzd.class, y4e.a);
        v34Var.a(uzd.class, j5e.a);
        v34Var.a(qzd.class, d5e.a);
        v34Var.a(jze.class, xee.a);
        v34Var.a(rwe.class, rbe.a);
        v34Var.a(rs5.class, e0e.a);
        v34Var.a(jtd.class, l0e.a);
        v34Var.a(hxe.class, bce.a);
        v34Var.a(ztd.class, d1e.a);
        v34Var.a(utd.class, j1e.a);
        v34Var.a(zvd.class, k2e.a);
        v34Var.a(rvd.class, q2e.a);
        v34Var.a(kud.class, p1e.a);
        v34Var.a(fud.class, w1e.a);
        v34Var.a(bxd.class, v2e.a);
        v34Var.a(pwd.class, z2e.a);
        v34Var.a(oxd.class, e3e.a);
        v34Var.a(ixd.class, i3e.a);
        v34Var.a(izd.class, r4e.a);
        v34Var.a(dzd.class, v4e.a);
        v34Var.a(yxd.class, n3e.a);
        v34Var.a(uxd.class, s3e.a);
        v34Var.a(jyd.class, x3e.a);
        v34Var.a(fyd.class, b4e.a);
        v34Var.a(t9f.class, ype.a);
        v34Var.a(d9f.class, wbe.a);
        v34Var.a(l9f.class, hhe.a);
        v34Var.a(k9f.class, che.a);
        v34Var.a(f9f.class, zce.a);
        v34Var.a(q9f.class, rpe.a);
        v34Var.a(o9f.class, ope.a);
        v34Var.a(x9f.class, eqe.a);
        v34Var.a(i9f.class, lee.a);
        v34Var.a(faf.class, yre.a);
        v34Var.a(caf.class, dse.a);
        v34Var.a(z9f.class, vre.a);
        v34Var.a(g8f.class, iqe.a);
        v34Var.a(dze.class, ree.a);
        v34Var.a(f0f.class, nfe.a);
        v34Var.a(rse.class, z5e.a);
        v34Var.a(lye.class, yde.a);
        v34Var.a(wze.class, cfe.a);
        v34Var.a(lxe.class, gce.a);
        v34Var.a(d2f.class, wge.a);
        v34Var.a(x1f.class, rge.a);
        v34Var.a(s9.class, a0e.a);
        v34Var.a(u8f.class, cre.a);
        v34Var.a(z8f.class, lre.a);
        v34Var.a(w8f.class, hre.a);
        v34Var.a(mse.class, m5e.a);
        v34Var.a(rve.class, lae.a);
        v34Var.a(nve.class, hae.a);
        v34Var.a(hve.class, dae.a);
        v34Var.a(s2f.class, gie.a);
        v34Var.a(b3f.class, wie.a);
        v34Var.a(w2f.class, mie.a);
        v34Var.a(nvd.class, b2e.a);
        v34Var.a(hvd.class, f2e.a);
        v34Var.a(q6f.class, ene.a);
        v34Var.a(b7f.class, tne.a);
        v34Var.a(u6f.class, jne.a);
        v34Var.a(y6f.class, one.a);
        v34Var.a(wyd.class, g4e.a);
        v34Var.a(qyd.class, k4e.a);
        v34Var.a(l8f.class, rqe.a);
        v34Var.a(i8f.class, mqe.a);
    }

    public ekc f(Class cls) {
        switch (this.a) {
            case 21:
                return new xb6();
            default:
                return jte.a(cls);
        }
    }

    public ekc g(Class cls, n23 n23Var) {
        switch (this.a) {
            case 21:
                n23Var.getClass();
                return f(cls);
            default:
                n23Var.getClass();
                return f(cls);
        }
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final ekc j(si2 si2Var, n23 n23Var) {
        switch (this.a) {
            case 21:
                return mqb.a(this, si2Var, n23Var);
            default:
                n23Var.getClass();
                Class a = si2Var.a();
                a.getClass();
                return g(a, n23Var);
        }
    }

    @Override
    public final boolean j1(y57 y57Var) {
        return dp1.a(y57Var);
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        return false;
    }

    @Override
    public final boolean k0(ec2 ec2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        return false;
    }

    @Override
    public final rob l2() {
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
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            p30.o.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            p30.m.s(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            kr5.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean s0(ec2 ec2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(ec2Var.getContext(), str);
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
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
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(ec2 ec2Var) {
    }

    @Override
    public final void C0(ec2 ec2Var) {
    }

    @Override
    public final void G(ec2 ec2Var) {
    }

    @Override
    public final void G1(ec2 ec2Var) {
    }

    @Override
    public final void I1(ec2 ec2Var) {
    }

    @Override
    public final void J0(ec2 ec2Var) {
    }

    @Override
    public final void N0(ec2 ec2Var) {
    }

    @Override
    public final void N1(ec2 ec2Var) {
    }

    @Override
    public final void O(ec2 ec2Var) {
    }

    @Override
    public final void Q(ec2 ec2Var) {
    }

    @Override
    public final void T(y57 y57Var) {
    }

    @Override
    public final void U0(ec2 ec2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(ec2 ec2Var) {
    }

    @Override
    public final void a1(ec2 ec2Var) {
    }

    @Override
    public final void d0(y57 y57Var) {
    }

    @Override
    public final void e2(ec2 ec2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ec2 ec2Var) {
    }

    @Override
    public final void j0(ec2 ec2Var) {
    }

    @Override
    public final void l(ec2 ec2Var) {
    }

    @Override
    public final void m2(ec2 ec2Var) {
    }

    @Override
    public final void n1(v57 v57Var) {
    }

    @Override
    public final void v1(ec2 ec2Var) {
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void f1(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ec2 ec2Var, int i, int i2) {
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void v(ec2 ec2Var, float f2, float f3) {
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ec2 ec2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ec2 ec2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
