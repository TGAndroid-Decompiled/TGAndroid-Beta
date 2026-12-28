package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public class g8h implements xh9, ff8, dye, f71, qs2, u9a, an0, oef, hd2, k50, y33, jh6 {
    public static final g8h a = new Object();
    public static final g8h b = new Object();
    public static final g8h c = new Object();
    public static final g8h d = new Object();
    public static final g8h e = new Object();
    public static final g8h f = new Object();
    public static final g8h h = new Object();
    public static final g8h n = new Object();
    public static final g8h r = new Object();
    public static final g8h s = new Object();
    public static final g8h w = new Object();
    public static final g8h x = new Object();
    public static final g8h y = new Object();

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final void I0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        shortBuffer2.put(shortBuffer);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return new oh6();
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final int M1() {
        return 0;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final void a() {
        synchronized (qfg.a) {
            Object obj = qfg.b;
            synchronized (obj) {
                if (qfg.c) {
                    return;
                }
                long b2 = qfg.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    qfg.d = b2;
                    qfg.c = true;
                }
            }
        }
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        el6 el6Var = ghg.H;
        ((g9g) ((lji) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final List b(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (bs2 bs2Var : componentRegistrar.getComponents()) {
            String str = bs2Var.a;
            if (str != null) {
                e92 e92Var = new e92(str, bs2Var, (byte) 9);
                Set set = bs2Var.b;
                Set set2 = bs2Var.c;
                byte b2 = bs2Var.d;
                boolean z = bs2Var.e;
                bs2Var = new bs2(str, set, set2, b2, z ? 1 : 0, e92Var, bs2Var.g);
            }
            arrayList.add(bs2Var);
        }
        return arrayList;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final byte[] d(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final Object f(km9 km9Var) {
        return Integer.valueOf(((q4h) km9Var).b);
    }

    public final void g(s64 s64Var) {
        s64Var.a(qvh.class, gah.a);
        s64Var.a(f3i.class, jlh.a);
        s64Var.a(tvh.class, lah.a);
        s64Var.a(hwh.class, vah.a);
        s64Var.a(yvh.class, rah.a);
        s64Var.a(dwh.class, abh.a);
        s64Var.a(zqh.class, b6h.a);
        s64Var.a(tqh.class, v5h.a);
        s64Var.a(mth.class, u8h.a);
        s64Var.a(t2i.class, mjh.a);
        s64Var.a(qqh.class, p5h.a);
        s64Var.a(kqh.class, j5h.a);
        s64Var.a(txh.class, odh.a);
        s64Var.a(e5i.class, i7h.a);
        s64Var.a(ush.class, v7h.a);
        s64Var.a(dsh.class, c7h.a);
        s64Var.a(yxh.class, tdh.a);
        s64Var.a(i2i.class, yih.a);
        s64Var.a(m2i.class, ejh.a);
        s64Var.a(w1i.class, sih.a);
        s64Var.a(ywh.class, ich.a);
        s64Var.a(c5i.class, k0h.a);
        s64Var.a(exh.class, och.a);
        s64Var.a(cyh.class, zdh.a);
        s64Var.a(mzh.class, dfh.a);
        s64Var.a(dzh.class, xeh.a);
        s64Var.a(ryh.class, qeh.a);
        s64Var.a(d0i.class, bgh.a);
        s64Var.a(g0i.class, hgh.a);
        s64Var.a(n0i.class, tgh.a);
        s64Var.a(j0i.class, ngh.a);
        s64Var.a(uwh.class, dch.a);
        s64Var.a(q0i.class, ygh.a);
        s64Var.a(t0i.class, chh.a);
        s64Var.a(w0i.class, ghh.a);
        s64Var.a(b1i.class, mhh.a);
        s64Var.a(s1i.class, kih.a);
        s64Var.a(q7f.class, pih.a);
        s64Var.a(zzh.class, hfh.a);
        s64Var.a(nuh.class, y9h.a);
        s64Var.a(tde.class, pfh.a);
        s64Var.a(pzh.class, lfh.a);
        s64Var.a(wzh.class, ufh.a);
        s64Var.a(o2i.class, ijh.a);
        s64Var.a(p3i.class, cmh.a);
        s64Var.a(wnh.class, b2h.a);
        s64Var.a(onh.class, m1h.a);
        s64Var.a(knh.class, f1h.a);
        s64Var.a(snh.class, s1h.a);
        s64Var.a(doh.class, m2h.a);
        s64Var.a(boh.class, g2h.a);
        s64Var.a(hoh.class, s2h.a);
        s64Var.a(koh.class, x2h.a);
        s64Var.a(eph.class, e4h.a);
        s64Var.a(mph.class, j4h.a);
        s64Var.a(pph.class, n4h.a);
        s64Var.a(eug.class, pzg.a);
        s64Var.a(lug.class, a0h.a);
        s64Var.a(hug.class, uzg.a);
        s64Var.a(wth.class, m9h.a);
        s64Var.a(frh.class, i6h.a);
        s64Var.a(iog.class, vug.a);
        s64Var.a(dog.class, cvg.a);
        s64Var.a(urh.class, s6h.a);
        s64Var.a(rog.class, uvg.a);
        s64Var.a(u9.class, awg.a);
        s64Var.a(qqg.class, bxg.a);
        s64Var.a(iqg.class, hxg.a);
        s64Var.a(bpg.class, gwg.a);
        s64Var.a(xog.class, nwg.a);
        s64Var.a(rrg.class, mxg.a);
        s64Var.a(frg.class, qxg.a);
        s64Var.a(esg.class, vxg.a);
        s64Var.a(yrg.class, zxg.a);
        s64Var.a(ztg.class, izg.a);
        s64Var.a(ttg.class, mzg.a);
        s64Var.a(osg.class, eyg.a);
        s64Var.a(ksg.class, jyg.a);
        s64Var.a(zsg.class, oyg.a);
        s64Var.a(vsg.class, syg.a);
        s64Var.a(h4i.class, lkh.a);
        s64Var.a(r3i.class, n6h.a);
        s64Var.a(z3i.class, vbh.a);
        s64Var.a(vcg.class, qbh.a);
        s64Var.a(t3i.class, q7h.a);
        s64Var.a(e4i.class, ekh.a);
        s64Var.a(c4i.class, bkh.a);
        s64Var.a(l4i.class, rkh.a);
        s64Var.a(w3i.class, a9h.a);
        s64Var.a(t4i.class, lmh.a);
        s64Var.a(q4i.class, qmh.a);
        s64Var.a(n4i.class, imh.a);
        s64Var.a(u2i.class, vkh.a);
        s64Var.a(qth.class, g9h.a);
        s64Var.a(suh.class, cah.a);
        s64Var.a(enh.class, q0h.a);
        s64Var.a(ysh.class, n8h.a);
        s64Var.a(juh.class, r9h.a);
        s64Var.a(yrh.class, x6h.a);
        s64Var.a(qwh.class, lbh.a);
        s64Var.a(lwh.class, gbh.a);
        s64Var.a(xng.class, rug.a);
        s64Var.a(i3i.class, plh.a);
        s64Var.a(n3i.class, ylh.a);
        s64Var.a(k3i.class, ulh.a);
        s64Var.a(zmh.class, d0h.a);
        s64Var.a(eqh.class, c5h.a);
        s64Var.a(aqh.class, y4h.a);
        s64Var.a(uph.class, u4h.a);
        s64Var.a(gxh.class, uch.a);
        s64Var.a(pxh.class, kdh.a);
        s64Var.a(kxh.class, adh.a);
        s64Var.a(eqg.class, swg.a);
        s64Var.a(ypg.class, wwg.a);
        s64Var.a(e1i.class, rhh.a);
        s64Var.a(p1i.class, gih.a);
        s64Var.a(i1i.class, whh.a);
        s64Var.a(m1i.class, bih.a);
        s64Var.a(mtg.class, xyg.a);
        s64Var.a(gtg.class, bzg.a);
        s64Var.a(z2i.class, elh.a);
        s64Var.a(w2i.class, zkh.a);
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    public Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final int l0() {
        return 0;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        return emb.a(this, ek2Var, z33Var);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final int F1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void b2(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
