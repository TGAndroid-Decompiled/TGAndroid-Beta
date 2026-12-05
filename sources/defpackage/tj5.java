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
public class tj5 implements iz2, hg9, ad8, kac, zl0, n40, hpc, fd2, g40, a43, ze6 {
    public static tj5 F;
    public final byte a;
    public static final tj5 b = new tj5((byte) 1);
    public static final tj5 c = new tj5((byte) 2);
    public static final tj5 d = new tj5((byte) 3);
    public static final tj5 e = new tj5((byte) 4);
    public static final tj5 f = new tj5((byte) 5);
    public static final tj5 h = new tj5((byte) 6);
    public static final tj5 n = new tj5((byte) 7);
    public static final tj5 r = new tj5((byte) 8);
    public static final tj5 s = new tj5((byte) 9);
    public static final tj5 w = new tj5((byte) 10);
    public static final tj5 x = new tj5((byte) 11);
    public static final tj5 y = new tj5((byte) 12);
    public static final tj5 E = new tj5((byte) 13);

    public tj5(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override
    public final float C0() {
        return -1.0f;
    }

    @Override
    public final Object D(zk9 zk9Var) {
        return Integer.valueOf(((kfe) zk9Var).b);
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final qk8 K1() {
        return null;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    @Override
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        synchronized (fqd.a) {
            Object obj = fqd.b;
            synchronized (obj) {
                if (fqd.c) {
                    return;
                }
                long b2 = fqd.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    fqd.d = b2;
                    fqd.c = true;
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
        ui6 ui6Var = asd.H;
        ((wjd) ((iuf) obj).k()).Z();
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

    public epc c(Class cls, b43 b43Var) {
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
    public final epc f(zj2 zj2Var, b43 b43Var) {
        switch (this.a) {
            case 21:
                return wub.a(this, zj2Var, b43Var);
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

    public final void i(q54 q54Var) {
        q54Var.a(n6f.class, ale.a);
        q54Var.a(aef.class, fwe.a);
        q54Var.a(q6f.class, fle.a);
        q54Var.a(d7f.class, ple.a);
        q54Var.a(v6f.class, lle.a);
        q54Var.a(gfa.class, ule.a);
        q54Var.a(v1f.class, vge.a);
        q54Var.a(p1f.class, pge.a);
        q54Var.a(j4f.class, oje.a);
        q54Var.a(nnd.class, iue.a);
        q54Var.a(m1f.class, jge.a);
        q54Var.a(h1f.class, dge.a);
        q54Var.a(o8f.class, joe.a);
        q54Var.a(zff.class, cie.a);
        q54Var.a(r3f.class, pie.a);
        q54Var.a(a3f.class, whe.a);
        q54Var.a(t8f.class, ooe.a);
        q54Var.a(edf.class, ute.a);
        q54Var.a(idf.class, aue.a);
        q54Var.a(scf.class, ote.a);
        q54Var.a(okb.class, dne.a);
        q54Var.a(xff.class, ebe.a);
        q54Var.a(z7f.class, jne.a);
        q54Var.a(y8f.class, uoe.a);
        q54Var.a(haf.class, zpe.a);
        q54Var.a(y9f.class, tpe.a);
        q54Var.a(n9f.class, mpe.a);
        q54Var.a(yaf.class, xqe.a);
        q54Var.a(bbf.class, dre.a);
        q54Var.a(ibf.class, pre.a);
        q54Var.a(ebf.class, jre.a);
        q54Var.a(q7f.class, yme.a);
        q54Var.a(lbf.class, ure.a);
        q54Var.a(obf.class, yre.a);
        q54Var.a(rbf.class, cse.a);
        q54Var.a(wbf.class, ise.a);
        q54Var.a(ocf.class, gte.a);
        q54Var.a(lcf.class, lte.a);
        q54Var.a(tjc.class, dqe.a);
        q54Var.a(k5f.class, ske.a);
        q54Var.a(oaf.class, lqe.a);
        q54Var.a(kaf.class, hqe.a);
        q54Var.a(saf.class, qqe.a);
        q54Var.a(kdf.class, eue.a);
        q54Var.a(kef.class, zwe.a);
        q54Var.a(tye.class, vce.a);
        q54Var.a(lye.class, gce.a);
        q54Var.a(hye.class, zbe.a);
        q54Var.a(pye.class, mce.a);
        q54Var.a(aze.class, gde.a);
        q54Var.a(yye.class, ade.a);
        q54Var.a(eze.class, mde.a);
        q54Var.a(hze.class, rde.a);
        q54Var.a(b0f.class, yee.a);
        q54Var.a(j0f.class, dfe.a);
        q54Var.a(m0f.class, hfe.a);
        q54Var.a(z4e.class, jae.a);
        q54Var.a(f5e.class, uae.a);
        q54Var.a(kn2.class, oae.a);
        q54Var.a(t4f.class, gke.a);
        q54Var.a(b2f.class, che.a);
        q54Var.a(azd.class, p5e.a);
        q54Var.a(t9.class, w5e.a);
        q54Var.a(r2f.class, mhe.a);
        q54Var.a(kzd.class, o6e.a);
        q54Var.a(vv5.class, u6e.a);
        q54Var.a(l1e.class, v7e.a);
        q54Var.a(d1e.class, b8e.a);
        q54Var.a(vzd.class, a7e.a);
        q54Var.a(qzd.class, h7e.a);
        q54Var.a(m2e.class, g8e.a);
        q54Var.a(a2e.class, k8e.a);
        q54Var.a(z2e.class, p8e.a);
        q54Var.a(t2e.class, t8e.a);
        q54Var.a(u4e.class, cae.a);
        q54Var.a(o4e.class, gae.a);
        q54Var.a(j3e.class, y8e.a);
        q54Var.a(f3e.class, d9e.a);
        q54Var.a(u3e.class, i9e.a);
        q54Var.a(q3e.class, m9e.a);
        q54Var.a(cff.class, hve.a);
        q54Var.a(mef.class, hhe.a);
        q54Var.a(vef.class, qme.a);
        q54Var.a(tef.class, lme.a);
        q54Var.a(oef.class, kie.a);
        q54Var.a(zef.class, ave.a);
        q54Var.a(ude.class, xue.a);
        q54Var.a(gff.class, nve.a);
        q54Var.a(ref.class, uje.a);
        q54Var.a(off.class, ixe.a);
        q54Var.a(lff.class, nxe.a);
        q54Var.a(iff.class, fxe.a);
        q54Var.a(pdf.class, rve.a);
        q54Var.a(n4f.class, ake.a);
        q54Var.a(p5f.class, wke.a);
        q54Var.a(bye.class, kbe.a);
        q54Var.a(v3f.class, hje.a);
        q54Var.a(g5f.class, lke.a);
        q54Var.a(v2f.class, rhe.a);
        q54Var.a(m7f.class, fme.a);
        q54Var.a(h7f.class, ame.a);
        q54Var.a(qyd.class, l5e.a);
        q54Var.a(def.class, mwe.a);
        q54Var.a(ief.class, vwe.a);
        q54Var.a(fef.class, rwe.a);
        q54Var.a(wxe.class, xae.a);
        q54Var.a(b1f.class, wfe.a);
        q54Var.a(x0f.class, sfe.a);
        q54Var.a(r0f.class, ofe.a);
        q54Var.a(c8f.class, pne.a);
        q54Var.a(k8f.class, foe.a);
        q54Var.a(vpb.class, vne.a);
        q54Var.a(z0e.class, m7e.a);
        q54Var.a(t0e.class, q7e.a);
        q54Var.a(zbf.class, nse.a);
        q54Var.a(kcf.class, cte.a);
        q54Var.a(dcf.class, sse.a);
        q54Var.a(hcf.class, xse.a);
        q54Var.a(h4e.class, r9e.a);
        q54Var.a(b4e.class, v9e.a);
        q54Var.a(udf.class, awe.a);
        q54Var.a(rdf.class, vve.a);
    }

    @Override
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    public epc j(Class cls) {
        switch (this.a) {
            case 21:
                return new ef6();
            default:
                return eze.a(cls);
        }
    }

    @Override
    public final boolean j1() {
        return false;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override
    public final boolean k2(int i) {
        return false;
    }

    @Override
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final ntb n2() {
        return null;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int q1() {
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
            zf6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final int t1() {
        return 0;
    }

    @Override
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override
    public final int w0() {
        return 0;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void m2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void D0(ld2 ld2Var) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void H1(ld2 ld2Var) {
    }

    @Override
    public final void J1(ld2 ld2Var) {
    }

    @Override
    public final void K0(ld2 ld2Var) {
    }

    @Override
    public final void O0(ld2 ld2Var) {
    }

    @Override
    public final void O1(ld2 ld2Var) {
    }

    @Override
    public final void P(ld2 ld2Var) {
    }

    @Override
    public final void R(ld2 ld2Var) {
    }

    @Override
    public final void T(e97 e97Var) {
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
    public final void d0(e97 e97Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void g2(ld2 ld2Var) {
    }

    @Override
    public final void i1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void o1(b97 b97Var) {
    }

    @Override
    public final void o2(ld2 ld2Var) {
    }

    @Override
    public final void w1(ld2 ld2Var) {
    }

    @Override
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L0(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void b2(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void g1(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final int p1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(ld2 ld2Var, float f2, float f3) {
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
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
