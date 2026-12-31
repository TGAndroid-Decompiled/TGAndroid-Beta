package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Looper;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
public class jri implements ar2, zqa, OnFailureListener, q9f, i67, ek0, um0, r25, shb, pt3, r73, qka, yff, ac2, oqf {
    public static jri I;
    public static jri b;
    public final byte a;
    public static final jri c = new jri((byte) 1);
    public static final jri d = new jri((byte) 2);
    public static final jri e = new jri((byte) 3);
    public static final jri f = new jri((byte) 4);
    public static final jri h = new jri((byte) 5);
    public static final jri n = new jri((byte) 6);
    public static final jri r = new jri((byte) 7);
    public static final jri s = new jri((byte) 8);
    public static final jri w = new jri((byte) 9);
    public static final jri x = new jri((byte) 10);
    public static final jri y = new jri((byte) 11);
    public static final jri H = new jri((byte) 12);

    public jri(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final int C(qq4 qq4Var) {
        String str = qq4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                    return 1;
                case 6:
                    return 2;
                case 7:
                case '\b':
                    return 1;
            }
        }
        qf6.j(c50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    public final void E(v44 v44Var) {
        v44Var.a(ozh.class, v9h.a);
        v44Var.a(y9i.class, boh.a);
        v44Var.a(wzh.class, z9h.a);
        v44Var.a(a1i.class, iah.a);
        v44Var.a(l0i.class, eah.a);
        v44Var.a(t0i.class, pah.a);
        v44Var.a(puh.class, u4h.a);
        v44Var.a(luh.class, o4h.a);
        v44Var.a(pxh.class, o8h.a);
        v44Var.a(w8i.class, hmh.a);
        v44Var.a(fuh.class, h4h.a);
        v44Var.a(zth.class, d4h.a);
        v44Var.a(q2i.class, idh.a);
        v44Var.a(nci.class, h7h.a);
        v44Var.a(bxh.class, z7h.a);
        v44Var.a(lwh.class, b7h.a);
        v44Var.a(w2i.class, ndh.a);
        v44Var.a(k8i.class, slh.a);
        v44Var.a(n8i.class, ylh.a);
        v44Var.a(e8i.class, nlh.a);
        v44Var.a(r1i.class, rbh.a);
        v44Var.a(jci.class, e0h.a);
        v44Var.a(x1i.class, xbh.a);
        v44Var.a(f4i.class, fgh.a);
        v44Var.a(t4i.class, wgh.a);
        v44Var.a(q4i.class, qgh.a);
        v44Var.a(k4i.class, jgh.a);
        v44Var.a(o6i.class, xih.a);
        v44Var.a(s6i.class, cjh.a);
        v44Var.a(z6i.class, bkh.a);
        v44Var.a(w6i.class, ujh.a);
        v44Var.a(l1i.class, kbh.a);
        v44Var.a(e7i.class, hkh.a);
        v44Var.a(j7i.class, nkh.a);
        v44Var.a(n7i.class, tkh.a);
        v44Var.a(r7i.class, ykh.a);
        v44Var.a(a8i.class, flh.a);
        v44Var.a(w7i.class, jlh.a);
        v44Var.a(l6i.class, zhh.a);
        v44Var.a(vyh.class, l9h.a);
        v44Var.a(e6i.class, jih.a);
        v44Var.a(y5i.class, eih.a);
        v44Var.a(f6i.class, pih.a);
        v44Var.a(r8i.class, cmh.a);
        v44Var.a(agb.class, xph.a);
        v44Var.a(ash.class, y1h.a);
        v44Var.a(orh.class, m1h.a);
        v44Var.a(irh.class, g1h.a);
        v44Var.a(urh.class, q1h.a);
        v44Var.a(jsh.class, h2h.a);
        v44Var.a(fsh.class, d2h.a);
        v44Var.a(nsh.class, k2h.a);
        v44Var.a(tsh.class, n2h.a);
        v44Var.a(ysh.class, t2h.a);
        v44Var.a(dth.class, z2h.a);
        v44Var.a(ith.class, g3h.a);
        v44Var.a(asg.class, kzg.a);
        v44Var.a(msg.class, vzg.a);
        v44Var.a(fsg.class, pzg.a);
        v44Var.a(lyh.class, c9h.a);
        v44Var.a(tuh.class, b5h.a);
        v44Var.a(rmg.class, vsg.a);
        v44Var.a(omg.class, atg.a);
        v44Var.a(cwh.class, d6h.a);
        v44Var.a(jng.class, ftg.a);
        v44Var.a(zmg.class, ktg.a);
        v44Var.a(rog.class, ovg.a);
        v44Var.a(mog.class, uvg.a);
        v44Var.a(xng.class, otg.a);
        v44Var.a(png.class, utg.a);
        v44Var.a(iqg.class, wwg.a);
        v44Var.a(cqg.class, dxg.a);
        v44Var.a(brg.class, xxg.a);
        v44Var.a(vqg.class, dyg.a);
        v44Var.a(xrg.class, azg.a);
        v44Var.a(urg.class, ezg.a);
        v44Var.a(irg.class, gyg.a);
        v44Var.a(frg.class, myg.a);
        v44Var.a(qrg.class, syg.a);
        v44Var.a(lrg.class, vyg.a);
        v44Var.a(tbi.class, ymh.a);
        v44Var.a(uai.class, h5h.a);
        v44Var.a(jbi.class, hbh.a);
        v44Var.a(fbi.class, bbh.a);
        v44Var.a(yai.class, n7h.a);
        v44Var.a(pbi.class, smh.a);
        v44Var.a(mbi.class, nmh.a);
        v44Var.a(wbi.class, dnh.a);
        v44Var.a(cbi.class, t8h.a);
        v44Var.a(spe.class, kqh.a);
        v44Var.a(fci.class, oqh.a);
        v44Var.a(zbi.class, eqh.a);
        v44Var.a(z8i.class, lnh.a);
        v44Var.a(gyh.class, x8h.a);
        v44Var.a(zyh.class, q9h.a);
        v44Var.a(brh.class, i0h.a);
        v44Var.a(fxh.class, d8h.a);
        v44Var.a(ryh.class, g9h.a);
        v44Var.a(gwh.class, k6h.a);
        v44Var.a(lvh.class, p5h.a);
        v44Var.a(svh.class, t5h.a);
        v44Var.a(ivh.class, m5h.a);
        v44Var.a(yvh.class, z5h.a);
        v44Var.a(h1i.class, wah.a);
        v44Var.a(b1i.class, tah.a);
        v44Var.a(lmg.class, ssg.a);
        v44Var.a(jai.class, voh.a);
        v44Var.a(pai.class, gph.a);
        v44Var.a(mai.class, aph.a);
        v44Var.a(wqh.class, yzg.a);
        v44Var.a(wth.class, w3h.a);
        v44Var.a(rth.class, s3h.a);
        v44Var.a(nth.class, m3h.a);
        v44Var.a(a2i.class, mch.a);
        v44Var.a(m2i.class, zch.a);
        v44Var.a(g2i.class, tch.a);
        v44Var.a(iog.class, bvg.a);
        v44Var.a(dog.class, hvg.a);
        v44Var.a(c3i.class, tdh.a);
        v44Var.a(p3i.class, lfh.a);
        v44Var.a(g3i.class, zdh.a);
        v44Var.a(k3i.class, eeh.a);
        v44Var.a(opg.class, yvg.a);
        v44Var.a(jpg.class, dwg.a);
        v44Var.a(j9i.class, vnh.a);
        v44Var.a(e9i.class, qnh.a);
        v44Var.a(eai.class, hoh.a);
        v44Var.a(hai.class, roh.a);
        v44Var.a(x4i.class, chh.a);
        v44Var.a(u5i.class, uhh.a);
        v44Var.a(d5i.class, ihh.a);
        v44Var.a(q5i.class, phh.a);
        v44Var.a(qqg.class, lxg.a);
        v44Var.a(oqg.class, rxg.a);
        v44Var.a(jxh.class, i8h.a);
        v44Var.a(qwh.class, u7h.a);
        v44Var.a(r3i.class, qfh.a);
        v44Var.a(b4i.class, bgh.a);
        v44Var.a(v3i.class, ufh.a);
        v44Var.a(zpg.class, mwg.a);
        v44Var.a(tpg.class, qwg.a);
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override
    public final boolean K() {
        return false;
    }

    public boolean L(CharSequence charSequence) {
        return false;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final int a0() {
        return 0;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final jt3 b(mt3 mt3Var, qq4 qq4Var) {
        if (qq4Var.x == null) {
            return null;
        }
        return new z54(new it3(6001, new Exception()));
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
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final t73 createDataSource() {
        return new kh0(false);
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final ot3 e(mt3 mt3Var, qq4 qq4Var) {
        return ot3.t;
    }

    @Override
    public final rb9 f() {
        return null;
    }

    @Override
    public final int f1() {
        return 0;
    }

    @Override
    public final iqb g() {
        return null;
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final boolean h0() {
        return false;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final boolean l(qq4 qq4Var) {
        String str = qq4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean l0(p57 p57Var) {
        return false;
    }

    @Override
    public final boolean n(ksb ksbVar, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void onFailure(Exception exc) {
        k5 k5Var = ck7.e;
        if (Log.isLoggable(k5Var.a, 6)) {
            String str = k5Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 1:
                Object l = hm2Var.l(new k59(jm0.class, Executor.class));
                l.getClass();
                return new v64((Executor) l);
            default:
                ArrayList arrayList = new ArrayList(hm2Var.M(phg.class));
                z6i.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, ey6.e);
                return new pjh((Context) hm2Var.b(Context.class), (phg) arrayList.get(0));
        }
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final uhb v(qq4 qq4Var) {
        String str = qq4Var.t;
        List list = qq4Var.w;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new er2(list);
                case 1:
                    return new r7g((byte) 14);
                case 2:
                    return new fx6((byte) 2);
                case 3:
                    return new k49((byte) 21);
                case 4:
                    return new oef(list);
                case 5:
                    return new dta(list);
                case 6:
                    return new gwf(list);
                case 7:
                    return new hhb();
                case '\b':
                    return new qdf();
            }
        }
        qf6.j(c50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final kqf y(Class cls, m23 m23Var) {
        m23Var.getClass();
        return new tx9();
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final int z(qq4 qq4Var) {
        if (qq4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final long h(long j) {
        return j;
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void F(t25 t25Var, long j) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void d(p57 p57Var, boolean z) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void r(Looper looper, sl8 sl8Var) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
