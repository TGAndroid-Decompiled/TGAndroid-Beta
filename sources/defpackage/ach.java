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
public class ach implements pj9, xg8, g1f, g71, rs2, pba, an0, lif, id2, k50, z33, nh6 {
    public static final ach a = new Object();
    public static final ach b = new Object();
    public static final ach c = new Object();
    public static final ach d = new Object();
    public static final ach e = new Object();
    public static final ach f = new Object();
    public static final ach h = new Object();
    public static final ach n = new Object();
    public static final ach r = new Object();
    public static final ach s = new Object();
    public static final ach w = new Object();
    public static final ach x = new Object();
    public static final ach y = new Object();

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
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
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return new sh6();
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int N1() {
        return 0;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final float Q0() {
        return -1.0f;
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
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void a() {
        synchronized (jjg.a) {
            Object obj = jjg.b;
            synchronized (obj) {
                if (jjg.c) {
                    return;
                }
                long b2 = jjg.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    jjg.d = b2;
                    jjg.c = true;
                }
            }
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zl6 zl6Var = alg.H;
        ((adg) ((fni) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final List b(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (cs2 cs2Var : componentRegistrar.getComponents()) {
            String str = cs2Var.a;
            if (str != null) {
                f92 f92Var = new f92(str, cs2Var, (byte) 9);
                Set set = cs2Var.b;
                Set set2 = cs2Var.c;
                byte b2 = cs2Var.d;
                boolean z = cs2Var.e;
                cs2Var = new cs2(str, set, set2, b2, z ? 1 : 0, f92Var, cs2Var.g);
            }
            arrayList.add(cs2Var);
        }
        return arrayList;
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
    public final Object f(do9 do9Var) {
        return Integer.valueOf(((k8h) do9Var).b);
    }

    public final void g(t64 t64Var) {
        t64Var.a(jzh.class, aeh.a);
        t64Var.a(y6i.class, dph.a);
        t64Var.a(mzh.class, feh.a);
        t64Var.a(a0i.class, peh.a);
        t64Var.a(rzh.class, leh.a);
        t64Var.a(wzh.class, ueh.a);
        t64Var.a(tuh.class, v9h.a);
        t64Var.a(nuh.class, p9h.a);
        t64Var.a(gxh.class, och.a);
        t64Var.a(m6i.class, gnh.a);
        t64Var.a(kuh.class, j9h.a);
        t64Var.a(euh.class, d9h.a);
        t64Var.a(m1i.class, ihh.a);
        t64Var.a(x8i.class, cbh.a);
        t64Var.a(owh.class, pbh.a);
        t64Var.a(xvh.class, wah.a);
        t64Var.a(jnb.class, nhh.a);
        t64Var.a(b6i.class, smh.a);
        t64Var.a(f6i.class, ymh.a);
        t64Var.a(p5i.class, mmh.a);
        t64Var.a(r0i.class, cgh.a);
        t64Var.a(v8i.class, e4h.a);
        t64Var.a(mia.class, igh.a);
        t64Var.a(v1i.class, thh.a);
        t64Var.a(f3i.class, xih.a);
        t64Var.a(w2i.class, rih.a);
        t64Var.a(l2i.class, kih.a);
        t64Var.a(w3i.class, vjh.a);
        t64Var.a(z3i.class, bkh.a);
        t64Var.a(g4i.class, nkh.a);
        t64Var.a(c4i.class, hkh.a);
        t64Var.a(n0i.class, xfh.a);
        t64Var.a(j4i.class, skh.a);
        t64Var.a(m4i.class, wkh.a);
        t64Var.a(p4i.class, alh.a);
        t64Var.a(u4i.class, glh.a);
        t64Var.a(l5i.class, emh.a);
        t64Var.a(i5i.class, jmh.a);
        t64Var.a(s3i.class, bjh.a);
        t64Var.a(hyh.class, sdh.a);
        t64Var.a(l3i.class, jjh.a);
        t64Var.a(i3i.class, fjh.a);
        t64Var.a(p3i.class, ojh.a);
        t64Var.a(h6i.class, cnh.a);
        t64Var.a(i7i.class, wph.a);
        t64Var.a(qrh.class, v5h.a);
        t64Var.a(irh.class, g5h.a);
        t64Var.a(erh.class, z4h.a);
        t64Var.a(mrh.class, m5h.a);
        t64Var.a(xrh.class, g6h.a);
        t64Var.a(vrh.class, a6h.a);
        t64Var.a(bsh.class, m6h.a);
        t64Var.a(esh.class, r6h.a);
        t64Var.a(ysh.class, y7h.a);
        t64Var.a(gth.class, d8h.a);
        t64Var.a(jth.class, h8h.a);
        t64Var.a(zxg.class, j3h.a);
        t64Var.a(gyg.class, u3h.a);
        t64Var.a(cyg.class, o3h.a);
        t64Var.a(qxh.class, gdh.a);
        t64Var.a(zuh.class, cah.a);
        t64Var.a(csg.class, qyg.a);
        t64Var.a(xrg.class, xyg.a);
        t64Var.a(ovh.class, mah.a);
        t64Var.a(lsg.class, ozg.a);
        t64Var.a(w9.class, uzg.a);
        t64Var.a(lug.class, v0h.a);
        t64Var.a(dug.class, b1h.a);
        t64Var.a(vsg.class, a0h.a);
        t64Var.a(sy5.class, h0h.a);
        t64Var.a(mvg.class, g1h.a);
        t64Var.a(avg.class, k1h.a);
        t64Var.a(zvg.class, p1h.a);
        t64Var.a(tvg.class, t1h.a);
        t64Var.a(uxg.class, c3h.a);
        t64Var.a(oxg.class, g3h.a);
        t64Var.a(jwg.class, y1h.a);
        t64Var.a(fwg.class, d2h.a);
        t64Var.a(uwg.class, i2h.a);
        t64Var.a(qwg.class, m2h.a);
        t64Var.a(a8i.class, foh.a);
        t64Var.a(k7i.class, hah.a);
        t64Var.a(s7i.class, pfh.a);
        t64Var.a(q7i.class, kfh.a);
        t64Var.a(m7i.class, kbh.a);
        t64Var.a(x7i.class, ynh.a);
        t64Var.a(v7i.class, vnh.a);
        t64Var.a(e8i.class, loh.a);
        t64Var.a(p7i.class, uch.a);
        t64Var.a(m8i.class, fqh.a);
        t64Var.a(j8i.class, kqh.a);
        t64Var.a(g8i.class, cqh.a);
        t64Var.a(n6i.class, poh.a);
        t64Var.a(kxh.class, adh.a);
        t64Var.a(lyh.class, wdh.a);
        t64Var.a(yqh.class, k4h.a);
        t64Var.a(swh.class, hch.a);
        t64Var.a(dyh.class, ldh.a);
        t64Var.a(svh.class, rah.a);
        t64Var.a(j0i.class, efh.a);
        t64Var.a(e0i.class, afh.a);
        t64Var.a(rrg.class, myg.a);
        t64Var.a(b7i.class, jph.a);
        t64Var.a(g7i.class, sph.a);
        t64Var.a(d7i.class, oph.a);
        t64Var.a(tqh.class, x3h.a);
        t64Var.a(yth.class, w8h.a);
        t64Var.a(uth.class, s8h.a);
        t64Var.a(oth.class, o8h.a);
        t64Var.a(z0i.class, ogh.a);
        t64Var.a(i1i.class, ehh.a);
        t64Var.a(d1i.class, ugh.a);
        t64Var.a(ztg.class, m0h.a);
        t64Var.a(ttg.class, q0h.a);
        t64Var.a(x4i.class, llh.a);
        t64Var.a(ibf.class, amh.a);
        t64Var.a(b5i.class, qlh.a);
        t64Var.a(f5i.class, vlh.a);
        t64Var.a(hxg.class, r2h.a);
        t64Var.a(bxg.class, v2h.a);
        t64Var.a(s6i.class, yoh.a);
        t64Var.a(p6i.class, toh.a);
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    public Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int k0() {
        return 0;
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        return mob.a(this, fk2Var, a43Var);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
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
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void J1() {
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
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final int F1(int i, int i2, int i3) {
        return i;
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
