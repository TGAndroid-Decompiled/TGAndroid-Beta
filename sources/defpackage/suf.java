package defpackage;

import android.media.MediaDrmException;
import android.text.Editable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLRPC;
public final class suf implements sha, et2, boe, l40, sz2, b94, y59, v22, r39, rob, nqc {
    public static suf b;
    public final byte a;
    public static final suf c = new suf((byte) 1);
    public static final suf d = new suf((byte) 2);
    public static final qia e = new qia(null, null, null, null, null);
    public static final suf f = new suf((byte) 3);
    public static final suf h = new suf((byte) 4);
    public static final suf n = new suf((byte) 5);
    public static final suf r = new suf((byte) 6);
    public static final suf s = new suf((byte) 7);
    public static final suf w = new suf((byte) 8);
    public static final suf x = new suf((byte) 9);
    public static final suf y = new suf((byte) 10);
    public static final suf E = new suf((byte) 11);
    public static final suf F = new suf((byte) 12);

    public suf(byte b2) {
        this.a = b2;
    }

    public static ne6 I(ii9 ii9Var) {
        wu5 listIterator = ii9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((kz6) listIterator.next()).b == null) {
                return nye.b(new UnsupportedOperationException());
            }
        }
        return nye.c(ii9Var);
    }

    public static synchronized void S() {
        synchronized (suf.class) {
            if (b == null) {
                b = new suf((byte) 0);
            }
        }
    }

    @Override
    public final void A(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    public final java.lang.Object B(defpackage.rm4 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.suf.B(rm4, rz2):java.lang.Object");
    }

    @Override
    public final void B0() {
        byte b2 = this.a;
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 3:
                return new u56((vle) mo2Var.a(vle.class), (o84) mo2Var.a(o84.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void M0() {
        byte b2 = this.a;
    }

    public final java.lang.Object P(java.util.List r6, defpackage.ma3 r7, defpackage.rz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.suf.P(java.util.List, ma3, rz2):java.lang.Object");
    }

    @Override
    public final void T0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean V() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
            bg4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object d() {
        return e;
    }

    @Override
    public final a94 e() {
        throw new IllegalStateException();
    }

    @Override
    public final mv4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean g(hs4 hs4Var) {
        return false;
    }

    @Override
    public final Object mo22get() {
        return z1c.a;
    }

    @Override
    public final void h(Object obj, tic ticVar) {
        byte[] bytes = c36.d.b(qia.Companion.serializer(), (qia) obj).getBytes(wl1.a);
        bytes.getClass();
        ticVar.a.write(bytes);
    }

    @Override
    public final void i1(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            c36 c36Var = c36.d;
            String str = new String(c6e.b(fileInputStream), wl1.a);
            suf sufVar = c36Var.b;
            return (qia) c36Var.a(qia.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n(String str, Throwable th) {
        bg4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final tob p(hs4 hs4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final z84 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int v() {
        return 1;
    }

    @Override
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int y(hs4 hs4Var) {
        return 1;
    }

    public final void z(m64 m64Var) {
        m64Var.a(hlf.class, fwe.a);
        m64Var.a(rsf.class, vdf.a);
        m64Var.a(klf.class, iwe.a);
        m64Var.a(rlf.class, uwe.a);
        m64Var.a(mlf.class, owe.a);
        m64Var.a(plf.class, ywe.a);
        m64Var.a(lhf.class, ape.a);
        m64Var.a(ihf.class, voe.a);
        m64Var.a(rjf.class, due.a);
        m64Var.a(prf.class, nbf.a);
        m64Var.a(ghf.class, poe.a);
        m64Var.a(ehf.class, koe.a);
        m64Var.a(bof.class, a4f.a);
        m64Var.a(vtf.class, tse.a);
        m64Var.a(gjf.class, fte.a);
        m64Var.a(yif.class, nse.a);
        m64Var.a(cof.class, f4f.a);
        m64Var.a(mrf.class, abf.a);
        m64Var.a(nrf.class, ebf.a);
        m64Var.a(krf.class, waf.a);
        m64Var.a(amf.class, lye.a);
        m64Var.a(ttf.class, lke.a);
        m64Var.a(bmf.class, pye.a);
        m64Var.a(pof.class, t5f.a);
        m64Var.a(epf.class, d6f.a);
        m64Var.a(sof.class, a6f.a);
        m64Var.a(rof.class, x5f.a);
        m64Var.a(rpf.class, d8f.a);
        m64Var.a(tpf.class, i8f.a);
        m64Var.a(wpf.class, p8f.a);
        m64Var.a(upf.class, k8f.a);
        m64Var.a(zlf.class, hye.a);
        m64Var.a(xpf.class, v8f.a);
        m64Var.a(zpf.class, x8f.a);
        m64Var.a(aqf.class, b9f.a);
        m64Var.a(cqf.class, g9f.a);
        m64Var.a(iqf.class, t9f.a);
        m64Var.a(gqf.class, w9f.a);
        m64Var.a(qpf.class, c7f.a);
        m64Var.a(yjf.class, cve.a);
        m64Var.a(npf.class, m7f.a);
        m64Var.a(lpf.class, g7f.a);
        m64Var.a(opf.class, z7f.a);
        m64Var.a(orf.class, ibf.a);
        m64Var.a(atf.class, qef.a);
        m64Var.a(egf.class, cme.a);
        m64Var.a(yff.class, ele.a);
        m64Var.a(jff.class, wke.a);
        m64Var.a(cgf.class, jle.a);
        m64Var.a(gqd.class, pme.a);
        m64Var.a(ggf.class, jme.a);
        m64Var.a(lgf.class, vme.a);
        m64Var.a(ogf.class, bne.a);
        m64Var.a(qgf.class, gne.a);
        m64Var.a(sgf.class, nne.a);
        m64Var.a(ugf.class, rne.a);
        m64Var.a(o9e.class, pje.a);
        m64Var.a(bae.class, bke.a);
        m64Var.a(u9e.class, wje.a);
        m64Var.a(vjf.class, sue.a);
        m64Var.a(nhf.class, gpe.a);
        m64Var.a(d0e.class, kae.a);
        m64Var.a(xzd.class, pae.a);
        m64Var.a(tif.class, pre.a);
        m64Var.a(m0e.class, vae.a);
        m64Var.a(i0e.class, abe.a);
        m64Var.a(m3e.class, ade.a);
        m64Var.a(p2e.class, dde.a);
        m64Var.a(x0e.class, ebe.a);
        m64Var.a(r0e.class, jbe.a);
        m64Var.a(q4e.class, eee.a);
        m64Var.a(n4e.class, tee.a);
        m64Var.a(n5e.class, pfe.a);
        m64Var.a(g5e.class, ufe.a);
        m64Var.a(i9e.class, dje.a);
        m64Var.a(q8e.class, jje.a);
        m64Var.a(z5e.class, age.a);
        m64Var.a(t5e.class, gge.a);
        m64Var.a(k6e.class, lge.a);
        m64Var.a(d6e.class, she.a);
        m64Var.a(ltf.class, wbf.a);
        m64Var.a(ctf.class, lpe.a);
        m64Var.a(htf.class, bye.a);
        m64Var.a(gtf.class, uxe.a);
        m64Var.a(etf.class, xse.a);
        m64Var.a(ktf.class, ubf.a);
        m64Var.a(itf.class, sbf.a);
        m64Var.a(mtf.class, hcf.a);
        m64Var.a(ftf.class, jue.a);
        m64Var.a(stf.class, xef.a);
        m64Var.a(qtf.class, bff.a);
        m64Var.a(otf.class, tef.a);
        m64Var.a(rrf.class, mcf.a);
        m64Var.a(tjf.class, oue.a);
        m64Var.a(akf.class, hve.a);
        m64Var.a(iff.class, qke.a);
        m64Var.a(hjf.class, kte.a);
        m64Var.a(rgf.class, wue.a);
        m64Var.a(vif.class, gse.a);
        m64Var.a(shf.class, ype.a);
        m64Var.a(thf.class, eqe.a);
        m64Var.a(phf.class, tpe.a);
        m64Var.a(whf.class, kqe.a);
        m64Var.a(wlf.class, rxe.a);
        m64Var.a(ulf.class, cxe.a);
        m64Var.a(rzd.class, gae.a);
        m64Var.a(vsf.class, fef.a);
        m64Var.a(ysf.class, lef.a);
        m64Var.a(wsf.class, ief.a);
        m64Var.a(fff.class, gke.a);
        m64Var.a(chf.class, goe.a);
        m64Var.a(zgf.class, aoe.a);
        m64Var.a(xgf.class, vne.a);
        m64Var.a(wnf.class, k3f.a);
        m64Var.a(znf.class, u3f.a);
        m64Var.a(ynf.class, q3f.a);
        m64Var.a(k2e.class, pce.a);
        m64Var.a(e2e.class, wce.a);
        m64Var.a(eof.class, i4f.a);
        m64Var.a(iof.class, y4f.a);
        m64Var.a(fof.class, o4f.a);
        m64Var.a(hof.class, u4f.a);
        m64Var.a(x3e.class, ide.a);
        m64Var.a(s3e.class, ode.a);
        m64Var.a(xrf.class, edf.a);
        m64Var.a(wrf.class, bdf.a);
        m64Var.a(ssf.class, ydf.a);
        m64Var.a(tsf.class, cef.a);
        m64Var.a(fpf.class, k6f.a);
        m64Var.a(kpf.class, y6f.a);
        m64Var.a(hpf.class, o6f.a);
        m64Var.a(ipf.class, s6f.a);
        m64Var.a(ljf.class, xte.a);
        m64Var.a(z4e.class, afe.a);
        m64Var.a(u4e.class, gfe.a);
        m64Var.a(jjf.class, rte.a);
        m64Var.a(ajf.class, bte.a);
        m64Var.a(kof.class, d5f.a);
        m64Var.a(oof.class, o5f.a);
        m64Var.a(mof.class, k5f.a);
        m64Var.a(j4e.class, rde.a);
        m64Var.a(f4e.class, yde.a);
        m64Var.a(hnf.class, e1f.a);
        m64Var.a(jnf.class, i1f.a);
        m64Var.a(knf.class, m1f.a);
        m64Var.a(y9.class, xbe.a);
        m64Var.a(k1e.class, cce.a);
        m64Var.a(smf.class, p0f.a);
        m64Var.a(tmf.class, u0f.a);
        m64Var.a(gnf.class, a1f.a);
        m64Var.a(f1e.class, nbe.a);
        m64Var.a(a1e.class, sbe.a);
        m64Var.a(mnf.class, r1f.a);
        m64Var.a(nnf.class, t1f.a);
        m64Var.a(pnf.class, x1f.a);
        m64Var.a(qnf.class, a2f.a);
        m64Var.a(z1e.class, gce.a);
        m64Var.a(u1e.class, lce.a);
        m64Var.a(trf.class, scf.a);
        m64Var.a(srf.class, ucf.a);
        m64Var.a(ckf.class, mve.a);
        m64Var.a(hkf.class, wve.a);
        m64Var.a(ekf.class, rve.a);
        m64Var.a(jkf.class, awe.a);
        m64Var.a(jqf.class, aaf.a);
        m64Var.a(lqf.class, gaf.a);
        m64Var.a(i7e.class, iie.a);
        m64Var.a(b7e.class, mie.a);
        m64Var.a(yrf.class, idf.a);
        m64Var.a(dqf.class, j9f.a);
        m64Var.a(fqf.class, o9f.a);
        m64Var.a(v6e.class, xhe.a);
        m64Var.a(o6e.class, bie.a);
        m64Var.a(urf.class, xcf.a);
        m64Var.a(qmf.class, zye.a);
        m64Var.a(pmf.class, k0f.a);
        m64Var.a(kmf.class, yze.a);
        m64Var.a(jmf.class, sze.a);
        m64Var.a(mmf.class, b0f.a);
        m64Var.a(nmf.class, g0f.a);
        m64Var.a(imf.class, oze.a);
        m64Var.a(dmf.class, uye.a);
        m64Var.a(gmf.class, kze.a);
        m64Var.a(fmf.class, fze.a);
        m64Var.a(tnf.class, c3f.a);
        m64Var.a(fif.class, ere.a);
        m64Var.a(snf.class, u2f.a);
        m64Var.a(vnf.class, f3f.a);
        m64Var.a(cif.class, are.a);
        m64Var.a(iif.class, jre.a);
        m64Var.a(qrf.class, jcf.a);
        m64Var.a(nqf.class, kaf.a);
        m64Var.a(esf.class, sdf.a);
        m64Var.a(crf.class, taf.a);
        m64Var.a(zqf.class, oaf.a);
        m64Var.a(bsf.class, mdf.a);
        m64Var.a(j8e.class, qie.a);
        m64Var.a(z7e.class, xie.a);
        m64Var.a(csf.class, pdf.a);
        m64Var.a(aif.class, qqe.a);
    }

    @Override
    public final lqe zzb(Class cls) {
        if (the.class.isAssignableFrom(cls)) {
            try {
                return (lqe) the.h(cls.asSubclass(the.class)).d(3);
            } catch (Exception e2) {
                nfc.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        gi6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return the.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void t() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override
    public final void b(qqc qqcVar) {
    }

    @Override
    public final void k(pd3 pd3Var) {
    }

    @Override
    public final void o(byte[] bArr) {
    }

    @Override
    public final void i(int i, Serializable serializable) {
    }

    @Override
    public final void w(byte[] bArr, cp8 cp8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
