package defpackage;

import android.text.Editable;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
public final class dm5 implements gz2, ywf, ps2, nah, e50, r50, l59, p22, c39, vmb {
    public static dm5 I;
    public final byte a;
    public static final dm5 b = new dm5((byte) 1);
    public static final String[] c = new String[0];
    public static final dm5 d = new dm5((byte) 3);
    public static final dm5 e = new dm5((byte) 4);
    public static final dm5 f = new dm5((byte) 5);
    public static final dm5 h = new dm5((byte) 6);
    public static final dm5 n = new dm5((byte) 7);
    public static final dm5 r = new dm5((byte) 8);
    public static final dm5 s = new dm5((byte) 9);
    public static final dm5 w = new dm5((byte) 10);
    public static final dm5 x = new dm5((byte) 11);
    public static final dm5 y = new dm5((byte) 12);
    public static final dm5 H = new dm5((byte) 13);

    public dm5(byte b2) {
        this.a = b2;
    }

    public static se6 n(oh9 oh9Var) {
        xr4 listIterator = oh9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((nz6) listIterator.next()).b == null) {
                return bmh.b(new UnsupportedOperationException());
            }
        }
        return bmh.c(oh9Var);
    }

    @Override
    public final void B0() {
        byte b2 = this.a;
    }

    @Override
    public final void K0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final String[] U() {
        return c;
    }

    @Override
    public final void W(qzc qzcVar) {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (y21.a) {
            tg4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b(String str, Throwable th) {
        tg4.e("AudioRecorderV2 ".concat(str), th);
    }

    public final void c(s64 s64Var) {
        s64Var.a(t7i.class, qih.a);
        s64Var.a(bfi.class, h0i.a);
        s64Var.a(w7i.class, tih.a);
        s64Var.a(d8i.class, fjh.a);
        s64Var.a(y7i.class, zih.a);
        s64Var.a(b8i.class, jjh.a);
        s64Var.a(x3i.class, mbh.a);
        s64Var.a(u3i.class, hbh.a);
        s64Var.a(d6i.class, ogh.a);
        s64Var.a(zdi.class, zxh.a);
        s64Var.a(s3i.class, bbh.a);
        s64Var.a(q3i.class, wah.a);
        s64Var.a(mai.class, lqh.a);
        s64Var.a(fgi.class, efh.a);
        s64Var.a(s5i.class, qfh.a);
        s64Var.a(k5i.class, yeh.a);
        s64Var.a(nai.class, rqh.a);
        s64Var.a(wdi.class, lxh.a);
        s64Var.a(xdi.class, qxh.a);
        s64Var.a(udi.class, hxh.a);
        s64Var.a(m8i.class, wkh.a);
        s64Var.a(dgi.class, y6h.a);
        s64Var.a(n8i.class, alh.a);
        s64Var.a(abi.class, esh.a);
        s64Var.a(pbi.class, osh.a);
        s64Var.a(dbi.class, lsh.a);
        s64Var.a(cbi.class, ish.a);
        s64Var.a(cci.class, ouh.a);
        s64Var.a(eci.class, tuh.a);
        s64Var.a(hci.class, avh.a);
        s64Var.a(fci.class, vuh.a);
        s64Var.a(l8i.class, skh.a);
        s64Var.a(ici.class, gvh.a);
        s64Var.a(kci.class, ivh.a);
        s64Var.a(lci.class, mvh.a);
        s64Var.a(nci.class, rvh.a);
        s64Var.a(tci.class, ewh.a);
        s64Var.a(rci.class, iwh.a);
        s64Var.a(bci.class, nth.a);
        s64Var.a(k6i.class, nhh.a);
        s64Var.a(ybi.class, xth.a);
        s64Var.a(wbi.class, rth.a);
        s64Var.a(zbi.class, kuh.a);
        s64Var.a(ydi.class, uxh.a);
        s64Var.a(kfi.class, c1i.a);
        s64Var.a(p2i.class, o8h.a);
        s64Var.a(j2i.class, r7h.a);
        s64Var.a(u1i.class, j7h.a);
        s64Var.a(n2i.class, w7h.a);
        s64Var.a(v2i.class, b9h.a);
        s64Var.a(r2i.class, v8h.a);
        s64Var.a(x2i.class, h9h.a);
        s64Var.a(a3i.class, n9h.a);
        s64Var.a(c3i.class, s9h.a);
        s64Var.a(e3i.class, z9h.a);
        s64Var.a(g3i.class, dah.a);
        s64Var.a(bwg.class, c6h.a);
        s64Var.a(owg.class, o6h.a);
        s64Var.a(hwg.class, j6h.a);
        s64Var.a(h6i.class, dhh.a);
        s64Var.a(y3i.class, rbh.a);
        s64Var.a(rmg.class, xwg.a);
        s64Var.a(lmg.class, cxg.a);
        s64Var.a(f5i.class, aeh.a);
        s64Var.a(ang.class, ixg.a);
        s64Var.a(wmg.class, nxg.a);
        s64Var.a(zpg.class, nzg.a);
        s64Var.a(cpg.class, qzg.a);
        s64Var.a(lng.class, rxg.a);
        s64Var.a(fng.class, wxg.a);
        s64Var.a(crg.class, r0h.a);
        s64Var.a(zqg.class, g1h.a);
        s64Var.a(zrg.class, c2h.a);
        s64Var.a(srg.class, h2h.a);
        s64Var.a(vvg.class, q5h.a);
        s64Var.a(dvg.class, w5h.a);
        s64Var.a(lsg.class, n2h.a);
        s64Var.a(fsg.class, t2h.a);
        s64Var.a(wsg.class, y2h.a);
        s64Var.a(psg.class, f4h.a);
        s64Var.a(vfi.class, hyh.a);
        s64Var.a(mfi.class, wbh.a);
        s64Var.a(rfi.class, mkh.a);
        s64Var.a(qfi.class, fkh.a);
        s64Var.a(ofi.class, ifh.a);
        s64Var.a(ufi.class, fyh.a);
        s64Var.a(sfi.class, dyh.a);
        s64Var.a(wfi.class, syh.a);
        s64Var.a(pfi.class, ugh.a);
        s64Var.a(cgi.class, j1i.a);
        s64Var.a(agi.class, n1i.a);
        s64Var.a(yfi.class, f1i.a);
        s64Var.a(bei.class, yyh.a);
        s64Var.a(f6i.class, zgh.a);
        s64Var.a(m6i.class, shh.a);
        s64Var.a(t1i.class, d7h.a);
        s64Var.a(t5i.class, vfh.a);
        s64Var.a(a3h.class, hhh.a);
        s64Var.a(h5i.class, reh.a);
        s64Var.a(d4i.class, jch.a);
        s64Var.a(f4i.class, pch.a);
        s64Var.a(a4i.class, ech.a);
        s64Var.a(i4i.class, vch.a);
        s64Var.a(i8i.class, ckh.a);
        s64Var.a(g8i.class, njh.a);
        s64Var.a(fmg.class, twg.a);
        s64Var.a(ffi.class, r0i.a);
        s64Var.a(ifi.class, x0i.a);
        s64Var.a(gfi.class, u0i.a);
        s64Var.a(q1i.class, t6h.a);
        s64Var.a(o3i.class, sah.a);
        s64Var.a(l3i.class, mah.a);
        s64Var.a(j3i.class, hah.a);
        s64Var.a(hai.class, vph.a);
        s64Var.a(kai.class, fqh.a);
        s64Var.a(jai.class, bqh.a);
        s64Var.a(ry5.class, czg.a);
        s64Var.a(sog.class, jzg.a);
        s64Var.a(pai.class, uqh.a);
        s64Var.a(tai.class, krh.a);
        s64Var.a(qai.class, arh.a);
        s64Var.a(sai.class, grh.a);
        s64Var.a(jqg.class, vzg.a);
        s64Var.a(fqg.class, b0h.a);
        s64Var.a(hei.class, qzh.a);
        s64Var.a(gei.class, nzh.a);
        s64Var.a(cfi.class, k0i.a);
        s64Var.a(dfi.class, o0i.a);
        s64Var.a(qbi.class, vsh.a);
        s64Var.a(vbi.class, jth.a);
        s64Var.a(sbi.class, zsh.a);
        s64Var.a(tbi.class, dth.a);
        s64Var.a(x5i.class, igh.a);
        s64Var.a(lrg.class, n1h.a);
        s64Var.a(grg.class, t1h.a);
        s64Var.a(v5i.class, cgh.a);
        s64Var.a(m5i.class, mfh.a);
        s64Var.a(vai.class, orh.a);
        s64Var.a(zai.class, zrh.a);
        s64Var.a(xai.class, vrh.a);
        s64Var.a(vqg.class, e0h.a);
        s64Var.a(rqg.class, l0h.a);
        s64Var.a(s9i.class, pnh.a);
        s64Var.a(u9i.class, tnh.a);
        s64Var.a(v9i.class, xnh.a);
        s64Var.a(eog.class, kyg.a);
        s64Var.a(yng.class, pyg.a);
        s64Var.a(d9i.class, anh.a);
        s64Var.a(e9i.class, fnh.a);
        s64Var.a(r9i.class, lnh.a);
        s64Var.a(tng.class, ayg.a);
        s64Var.a(ong.class, fyg.a);
        s64Var.a(x9i.class, coh.a);
        s64Var.a(y9i.class, eoh.a);
        s64Var.a(aai.class, ioh.a);
        s64Var.a(bai.class, loh.a);
        s64Var.a(w9.class, tyg.a);
        s64Var.a(jog.class, yyg.a);
        s64Var.a(dei.class, ezh.a);
        s64Var.a(cei.class, gzh.a);
        s64Var.a(o6i.class, xhh.a);
        s64Var.a(t6i.class, hih.a);
        s64Var.a(q6i.class, cih.a);
        s64Var.a(v6i.class, lih.a);
        s64Var.a(uci.class, mwh.a);
        s64Var.a(wci.class, rwh.a);
        s64Var.a(utg.class, v4h.a);
        s64Var.a(ntg.class, z4h.a);
        s64Var.a(iei.class, tzh.a);
        s64Var.a(oci.class, uvh.a);
        s64Var.a(qci.class, zvh.a);
        s64Var.a(htg.class, k4h.a);
        s64Var.a(atg.class, o4h.a);
        s64Var.a(eei.class, jzh.a);
        s64Var.a(b9i.class, klh.a);
        s64Var.a(a9i.class, vmh.a);
        s64Var.a(d3i.class, jmh.a);
        s64Var.a(v8i.class, dmh.a);
        s64Var.a(x8i.class, mmh.a);
        s64Var.a(y8i.class, rmh.a);
        s64Var.a(u8i.class, zlh.a);
        s64Var.a(p8i.class, flh.a);
        s64Var.a(s8i.class, vlh.a);
        s64Var.a(r8i.class, qlh.a);
        s64Var.a(eai.class, nph.a);
        s64Var.a(r4i.class, pdh.a);
        s64Var.a(dai.class, fph.a);
        s64Var.a(gai.class, qph.a);
        s64Var.a(o4i.class, ldh.a);
        s64Var.a(u4i.class, udh.a);
        s64Var.a(aei.class, vyh.a);
        s64Var.a(yci.class, vwh.a);
        s64Var.a(oei.class, e0i.a);
        s64Var.a(mdi.class, fxh.a);
        s64Var.a(jdi.class, zwh.a);
        s64Var.a(lei.class, xzh.a);
        s64Var.a(wug.class, d5h.a);
        s64Var.a(mug.class, k5h.a);
        s64Var.a(mei.class, a0i.a);
        s64Var.a(m4i.class, bdh.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public final java.lang.Object d(defpackage.mn4 r8, defpackage.vy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm5.d(mn4, vy2):java.lang.Object");
    }

    @Override
    public final void e(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            r50.o.e(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            r50.m.e(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ji6.l("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final Object mo6get() {
        return tme.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean h(dt4 dt4Var) {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override
    public final xmb m(dt4 dt4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final void p0() {
        byte b2 = this.a;
    }

    @Override
    public final Object r0(un2 un2Var) {
        return new e66((h8h) un2Var.b(h8h.class), (w84) un2Var.b(w84.class));
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final int x(dt4 dt4Var) {
        return 1;
    }

    @Override
    public final wch zzb(Class cls) {
        if (g4h.class.isAssignableFrom(cls)) {
            try {
                return (wch) g4h.h(cls.asSubclass(g4h.class)).d(3);
            } catch (Exception e2) {
                wte.i("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        ji6.l("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return g4h.class.isAssignableFrom(cls);
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void s() {
    }

    private final void t() {
    }

    @Override
    public final void S() {
    }

    private final void j(qzc qzcVar) {
    }

    private final void l(qzc qzcVar) {
    }

    private final void q(Object obj) {
    }

    private final void r(Object obj) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    private final void u(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void v(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void g(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
