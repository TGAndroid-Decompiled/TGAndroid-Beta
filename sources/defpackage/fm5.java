package defpackage;

import android.text.Editable;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
public final class fm5 implements iz2, s0g, qs2, heh, e50, r50, d79, q22, u49, dpb {
    public static fm5 I;
    public final byte a;
    public static final fm5 b = new fm5((byte) 1);
    public static final String[] c = new String[0];
    public static final fm5 d = new fm5((byte) 3);
    public static final fm5 e = new fm5((byte) 4);
    public static final fm5 f = new fm5((byte) 5);
    public static final fm5 h = new fm5((byte) 6);
    public static final fm5 n = new fm5((byte) 7);
    public static final fm5 r = new fm5((byte) 8);
    public static final fm5 s = new fm5((byte) 9);
    public static final fm5 w = new fm5((byte) 10);
    public static final fm5 x = new fm5((byte) 11);
    public static final fm5 y = new fm5((byte) 12);
    public static final fm5 H = new fm5((byte) 13);

    public fm5(byte b2) {
        this.a = b2;
    }

    public static we6 n(gj9 gj9Var) {
        yr4 listIterator = gj9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((u07) listIterator.next()).b == null) {
                return uph.b(new UnsupportedOperationException());
            }
        }
        return uph.c(gj9Var);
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
    public final boolean L1() {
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
    public final void V(k2d k2dVar) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        if (z21.a) {
            ug4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final void b(String str, Throwable th) {
        ug4.e("AudioRecorderV2 ".concat(str), th);
    }

    public final void c(t64 t64Var) {
        t64Var.a(mbi.class, kmh.a);
        t64Var.a(vii.class, a4i.a);
        t64Var.a(pbi.class, nmh.a);
        t64Var.a(wbi.class, zmh.a);
        t64Var.a(rbi.class, tmh.a);
        t64Var.a(ubi.class, dnh.a);
        t64Var.a(pgg.class, ffh.a);
        t64Var.a(n7i.class, bfh.a);
        t64Var.a(w9i.class, ikh.a);
        t64Var.a(thi.class, r1i.a);
        t64Var.a(l7i.class, veh.a);
        t64Var.a(j7i.class, qeh.a);
        t64Var.a(fei.class, fuh.a);
        t64Var.a(zji.class, yih.a);
        t64Var.a(l9i.class, kjh.a);
        t64Var.a(d9i.class, sih.a);
        t64Var.a(gei.class, luh.a);
        t64Var.a(qhi.class, e1i.a);
        t64Var.a(rhi.class, j1i.a);
        t64Var.a(ohi.class, a1i.a);
        t64Var.a(fci.class, qoh.a);
        t64Var.a(xji.class, sah.a);
        t64Var.a(gci.class, uoh.a);
        t64Var.a(tei.class, yvh.a);
        t64Var.a(jfi.class, iwh.a);
        t64Var.a(wei.class, fwh.a);
        t64Var.a(vei.class, cwh.a);
        t64Var.a(wfi.class, iyh.a);
        t64Var.a(yfi.class, myh.a);
        t64Var.a(bgi.class, tyh.a);
        t64Var.a(zfi.class, oyh.a);
        t64Var.a(eci.class, moh.a);
        t64Var.a(cgi.class, zyh.a);
        t64Var.a(egi.class, bzh.a);
        t64Var.a(fgi.class, fzh.a);
        t64Var.a(hgi.class, kzh.a);
        t64Var.a(ngi.class, xzh.a);
        t64Var.a(lgi.class, b0i.a);
        t64Var.a(vfi.class, hxh.a);
        t64Var.a(dai.class, hlh.a);
        t64Var.a(sfi.class, rxh.a);
        t64Var.a(qfi.class, lxh.a);
        t64Var.a(tfi.class, eyh.a);
        t64Var.a(shi.class, n1i.a);
        t64Var.a(eji.class, v4i.a);
        t64Var.a(i6i.class, ich.a);
        t64Var.a(c6i.class, lbh.a);
        t64Var.a(n5i.class, dbh.a);
        t64Var.a(g6i.class, qbh.a);
        t64Var.a(o6i.class, vch.a);
        t64Var.a(k6i.class, pch.a);
        t64Var.a(q6i.class, bdh.a);
        t64Var.a(t6i.class, hdh.a);
        t64Var.a(v6i.class, mdh.a);
        t64Var.a(x6i.class, tdh.a);
        t64Var.a(z6i.class, xdh.a);
        t64Var.a(vzg.class, w9h.a);
        t64Var.a(i0h.class, iah.a);
        t64Var.a(b0h.class, dah.a);
        t64Var.a(u6h.class, xkh.a);
        t64Var.a(r7i.class, lfh.a);
        t64Var.a(lqg.class, r0h.a);
        t64Var.a(fqg.class, w0h.a);
        t64Var.a(y8i.class, uhh.a);
        t64Var.a(uqg.class, c1h.a);
        t64Var.a(qqg.class, h1h.a);
        t64Var.a(utg.class, h3h.a);
        t64Var.a(wsg.class, k3h.a);
        t64Var.a(frg.class, l1h.a);
        t64Var.a(zqg.class, q1h.a);
        t64Var.a(xug.class, l4h.a);
        t64Var.a(uug.class, a5h.a);
        t64Var.a(uvg.class, w5h.a);
        t64Var.a(nvg.class, b6h.a);
        t64Var.a(pzg.class, k9h.a);
        t64Var.a(yyg.class, q9h.a);
        t64Var.a(gwg.class, h6h.a);
        t64Var.a(awg.class, n6h.a);
        t64Var.a(rwg.class, s6h.a);
        t64Var.a(kwg.class, z7h.a);
        t64Var.a(pji.class, a2i.a);
        t64Var.a(gji.class, qfh.a);
        t64Var.a(lji.class, goh.a);
        t64Var.a(kji.class, znh.a);
        t64Var.a(iji.class, cjh.a);
        t64Var.a(oji.class, y1i.a);
        t64Var.a(mji.class, w1i.a);
        t64Var.a(qji.class, m2i.a);
        t64Var.a(jji.class, okh.a);
        t64Var.a(wji.class, c5i.a);
        t64Var.a(uji.class, g5i.a);
        t64Var.a(sji.class, y4i.a);
        t64Var.a(vhi.class, r2i.a);
        t64Var.a(y9i.class, tkh.a);
        t64Var.a(fai.class, mlh.a);
        t64Var.a(m5i.class, xah.a);
        t64Var.a(m9i.class, pjh.a);
        t64Var.a(bai.class, blh.a);
        t64Var.a(a9i.class, lih.a);
        t64Var.a(w7i.class, dgh.a);
        t64Var.a(y7i.class, jgh.a);
        t64Var.a(t7i.class, yfh.a);
        t64Var.a(b8i.class, pgh.a);
        t64Var.a(bci.class, wnh.a);
        t64Var.a(zbi.class, hnh.a);
        t64Var.a(zpg.class, n0h.a);
        t64Var.a(zii.class, k4i.a);
        t64Var.a(cji.class, q4i.a);
        t64Var.a(aji.class, n4i.a);
        t64Var.a(j5i.class, nah.a);
        t64Var.a(h7i.class, meh.a);
        t64Var.a(e7i.class, geh.a);
        t64Var.a(c7i.class, beh.a);
        t64Var.a(aei.class, pth.a);
        t64Var.a(dei.class, zth.a);
        t64Var.a(cei.class, vth.a);
        t64Var.a(rsg.class, w2h.a);
        t64Var.a(msg.class, d3h.a);
        t64Var.a(iei.class, ouh.a);
        t64Var.a(mei.class, dvh.a);
        t64Var.a(jei.class, uuh.a);
        t64Var.a(lei.class, avh.a);
        t64Var.a(eug.class, p3h.a);
        t64Var.a(aug.class, v3h.a);
        t64Var.a(bii.class, j3i.a);
        t64Var.a(aii.class, g3i.a);
        t64Var.a(wii.class, d4i.a);
        t64Var.a(xii.class, h4i.a);
        t64Var.a(kfi.class, pwh.a);
        t64Var.a(pfi.class, dxh.a);
        t64Var.a(mfi.class, twh.a);
        t64Var.a(nfi.class, xwh.a);
        t64Var.a(q9i.class, ckh.a);
        t64Var.a(gvg.class, h5h.a);
        t64Var.a(bvg.class, n5h.a);
        t64Var.a(o9i.class, wjh.a);
        t64Var.a(f9i.class, gjh.a);
        t64Var.a(oei.class, ivh.a);
        t64Var.a(sei.class, tvh.a);
        t64Var.a(qei.class, pvh.a);
        t64Var.a(qug.class, y3h.a);
        t64Var.a(mug.class, f4h.a);
        t64Var.a(ldi.class, jrh.a);
        t64Var.a(ndi.class, nrh.a);
        t64Var.a(odi.class, rrh.a);
        t64Var.a(yrg.class, e2h.a);
        t64Var.a(srg.class, j2h.a);
        t64Var.a(wci.class, uqh.a);
        t64Var.a(xci.class, zqh.a);
        t64Var.a(kdi.class, frh.a);
        t64Var.a(nrg.class, u1h.a);
        t64Var.a(irg.class, z1h.a);
        t64Var.a(qdi.class, wrh.a);
        t64Var.a(rdi.class, yrh.a);
        t64Var.a(tdi.class, csh.a);
        t64Var.a(udi.class, fsh.a);
        t64Var.a(hsg.class, n2h.a);
        t64Var.a(u9.class, s2h.a);
        t64Var.a(xhi.class, x2i.a);
        t64Var.a(whi.class, z2i.a);
        t64Var.a(hai.class, rlh.a);
        t64Var.a(mai.class, bmh.a);
        t64Var.a(jai.class, wlh.a);
        t64Var.a(oai.class, fmh.a);
        t64Var.a(ogi.class, f0i.a);
        t64Var.a(qgi.class, k0i.a);
        t64Var.a(pxg.class, p8h.a);
        t64Var.a(ixg.class, t8h.a);
        t64Var.a(cii.class, m3i.a);
        t64Var.a(igi.class, nzh.a);
        t64Var.a(kgi.class, szh.a);
        t64Var.a(cxg.class, e8h.a);
        t64Var.a(vwg.class, i8h.a);
        t64Var.a(yhi.class, c3i.a);
        t64Var.a(uci.class, eph.a);
        t64Var.a(tci.class, pqh.a);
        t64Var.a(oci.class, dqh.a);
        t64Var.a(w6i.class, xph.a);
        t64Var.a(qci.class, gqh.a);
        t64Var.a(rci.class, lqh.a);
        t64Var.a(nci.class, tph.a);
        t64Var.a(ici.class, zoh.a);
        t64Var.a(lci.class, pph.a);
        t64Var.a(kci.class, kph.a);
        t64Var.a(xdi.class, hth.a);
        t64Var.a(k8i.class, jhh.a);
        t64Var.a(wdi.class, zsh.a);
        t64Var.a(zdi.class, kth.a);
        t64Var.a(h8i.class, fhh.a);
        t64Var.a(n8i.class, ohh.a);
        t64Var.a(uhi.class, o2i.a);
        t64Var.a(sgi.class, o0i.a);
        t64Var.a(iii.class, x3i.a);
        t64Var.a(ghi.class, x0i.a);
        t64Var.a(dhi.class, s0i.a);
        t64Var.a(fii.class, q3i.a);
        t64Var.a(ryg.class, x8h.a);
        t64Var.a(hyg.class, e9h.a);
        t64Var.a(gii.class, t3i.a);
        t64Var.a(f8i.class, vgh.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public final java.lang.Object d(defpackage.nn4 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm5.d(nn4, xy2):java.lang.Object");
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
            ej6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final Object mo6get() {
        return upe.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean h(et4 et4Var) {
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override
    public final fpb m(et4 et4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final void o0() {
        byte b2 = this.a;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        return new h66((bch) vn2Var.b(bch.class), (x84) vn2Var.b(x84.class));
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final int x(et4 et4Var) {
        return 1;
    }

    @Override
    public final qgh zzb(Class cls) {
        if (a8h.class.isAssignableFrom(cls)) {
            try {
                return (qgh) a8h.h(cls.asSubclass(a8h.class)).d(3);
            } catch (Exception e2) {
                cze.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        ej6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return a8h.class.isAssignableFrom(cls);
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
    public final void T() {
    }

    private final void j(k2d k2dVar) {
    }

    private final void l(k2d k2dVar) {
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
