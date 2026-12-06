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
public final class esf implements xfa, os2, nle, g40, dz2, i84, t39, v22, n19, hmb, coc {
    public static esf b;
    public final byte a;
    public static final esf c = new esf((byte) 1);
    public static final esf d = new esf((byte) 2);
    public static final qga e = new qga(null, null, null, null, null);
    public static final esf f = new esf((byte) 3);
    public static final esf h = new esf((byte) 4);
    public static final esf n = new esf((byte) 5);
    public static final esf r = new esf((byte) 6);
    public static final esf s = new esf((byte) 7);
    public static final esf w = new esf((byte) 8);
    public static final esf x = new esf((byte) 9);
    public static final esf y = new esf((byte) 10);
    public static final esf E = new esf((byte) 11);
    public static final esf F = new esf((byte) 12);

    public esf(byte b2) {
        this.a = b2;
    }

    public static lc6 H(ig9 ig9Var) {
        ws5 listIterator = ig9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((tx6) listIterator.next()).b == null) {
                return yve.b(new UnsupportedOperationException());
            }
        }
        return yve.c(ig9Var);
    }

    public static synchronized void T() {
        synchronized (esf.class) {
            if (b == null) {
                b = new esf((byte) 0);
            }
        }
    }

    public final void A(u54 u54Var) {
        u54Var.a(uif.class, rte.a);
        u54Var.a(dqf.class, ibf.a);
        u54Var.a(xif.class, ute.a);
        u54Var.a(ejf.class, gue.a);
        u54Var.a(zif.class, aue.a);
        u54Var.a(cjf.class, kue.a);
        u54Var.a(yef.class, mme.a);
        u54Var.a(vef.class, hme.a);
        u54Var.a(ehf.class, pre.a);
        u54Var.a(bpf.class, z8f.a);
        u54Var.a(tef.class, bme.a);
        u54Var.a(ref.class, wle.a);
        u54Var.a(olf.class, m1f.a);
        u54Var.a(hrf.class, fqe.a);
        u54Var.a(tgf.class, rqe.a);
        u54Var.a(lgf.class, zpe.a);
        u54Var.a(plf.class, r1f.a);
        u54Var.a(yof.class, l8f.a);
        u54Var.a(zof.class, q8f.a);
        u54Var.a(wof.class, i8f.a);
        u54Var.a(njf.class, xve.a);
        u54Var.a(frf.class, xhe.a);
        u54Var.a(ojf.class, bwe.a);
        u54Var.a(cmf.class, f3f.a);
        u54Var.a(rmf.class, p3f.a);
        u54Var.a(fmf.class, m3f.a);
        u54Var.a(emf.class, j3f.a);
        u54Var.a(enf.class, p5f.a);
        u54Var.a(gnf.class, u5f.a);
        u54Var.a(jnf.class, b6f.a);
        u54Var.a(hnf.class, w5f.a);
        u54Var.a(mjf.class, tve.a);
        u54Var.a(knf.class, h6f.a);
        u54Var.a(mnf.class, j6f.a);
        u54Var.a(nnf.class, n6f.a);
        u54Var.a(pnf.class, s6f.a);
        u54Var.a(vnf.class, e7f.a);
        u54Var.a(tnf.class, i7f.a);
        u54Var.a(dnf.class, o4f.a);
        u54Var.a(lhf.class, ose.a);
        u54Var.a(anf.class, y4f.a);
        u54Var.a(ymf.class, s4f.a);
        u54Var.a(bnf.class, l5f.a);
        u54Var.a(apf.class, u8f.a);
        u54Var.a(mqf.class, dcf.a);
        u54Var.a(rdf.class, oje.a);
        u54Var.a(ldf.class, qie.a);
        u54Var.a(wcf.class, iie.a);
        u54Var.a(pdf.class, vie.a);
        u54Var.a(wdf.class, bke.a);
        u54Var.a(tdf.class, vje.a);
        u54Var.a(ydf.class, hke.a);
        u54Var.a(bef.class, nke.a);
        u54Var.a(def.class, ske.a);
        u54Var.a(fef.class, zke.a);
        u54Var.a(hef.class, dle.a);
        u54Var.a(a7e.class, bhe.a);
        u54Var.a(n7e.class, nhe.a);
        u54Var.a(g7e.class, ihe.a);
        u54Var.a(hhf.class, ese.a);
        u54Var.a(aff.class, sme.a);
        u54Var.a(pxd.class, w7e.a);
        u54Var.a(jxd.class, b8e.a);
        u54Var.a(ggf.class, bpe.a);
        u54Var.a(yxd.class, h8e.a);
        u54Var.a(uxd.class, m8e.a);
        u54Var.a(y0e.class, mae.a);
        u54Var.a(a0e.class, pae.a);
        u54Var.a(jyd.class, q8e.a);
        u54Var.a(dyd.class, v8e.a);
        u54Var.a(c2e.class, qbe.a);
        u54Var.a(z1e.class, fce.a);
        u54Var.a(z2e.class, bde.a);
        u54Var.a(s2e.class, gde.a);
        u54Var.a(u6e.class, pge.a);
        u54Var.a(c6e.class, vge.a);
        u54Var.a(l3e.class, mde.a);
        u54Var.a(f3e.class, sde.a);
        u54Var.a(w3e.class, xde.a);
        u54Var.a(p3e.class, efe.a);
        u54Var.a(xqf.class, i9f.a);
        u54Var.a(oqf.class, xme.a);
        u54Var.a(tqf.class, nve.a);
        u54Var.a(sqf.class, gve.a);
        u54Var.a(qqf.class, jqe.a);
        u54Var.a(wqf.class, g9f.a);
        u54Var.a(uqf.class, e9f.a);
        u54Var.a(yqf.class, t9f.a);
        u54Var.a(rqf.class, vre.a);
        u54Var.a(erf.class, kcf.a);
        u54Var.a(crf.class, ocf.a);
        u54Var.a(arf.class, gcf.a);
        u54Var.a(dpf.class, y9f.a);
        u54Var.a(eef.class, ase.a);
        u54Var.a(nhf.class, tse.a);
        u54Var.a(vcf.class, cie.a);
        u54Var.a(ugf.class, wqe.a);
        u54Var.a(jhf.class, ise.a);
        u54Var.a(igf.class, spe.a);
        u54Var.a(eff.class, kne.a);
        u54Var.a(gff.class, qne.a);
        u54Var.a(cff.class, fne.a);
        u54Var.a(jff.class, wne.a);
        u54Var.a(jjf.class, dve.a);
        u54Var.a(hjf.class, oue.a);
        u54Var.a(dxd.class, s7e.a);
        u54Var.a(hqf.class, sbf.a);
        u54Var.a(kqf.class, ybf.a);
        u54Var.a(iqf.class, vbf.a);
        u54Var.a(scf.class, she.a);
        u54Var.a(pef.class, sle.a);
        u54Var.a(mef.class, mle.a);
        u54Var.a(kef.class, hle.a);
        u54Var.a(jlf.class, w0f.a);
        u54Var.a(mlf.class, g1f.a);
        u54Var.a(llf.class, c1f.a);
        u54Var.a(vzd.class, bae.a);
        u54Var.a(pzd.class, iae.a);
        u54Var.a(rlf.class, u1f.a);
        u54Var.a(vlf.class, k2f.a);
        u54Var.a(slf.class, a2f.a);
        u54Var.a(ulf.class, g2f.a);
        u54Var.a(j1e.class, uae.a);
        u54Var.a(e1e.class, abe.a);
        u54Var.a(jpf.class, raf.a);
        u54Var.a(ipf.class, oaf.a);
        u54Var.a(eqf.class, lbf.a);
        u54Var.a(fqf.class, pbf.a);
        u54Var.a(smf.class, w3f.a);
        u54Var.a(xmf.class, k4f.a);
        u54Var.a(umf.class, a4f.a);
        u54Var.a(vmf.class, e4f.a);
        u54Var.a(ygf.class, jre.a);
        u54Var.a(l2e.class, mce.a);
        u54Var.a(g2e.class, sce.a);
        u54Var.a(wgf.class, dre.a);
        u54Var.a(ngf.class, nqe.a);
        u54Var.a(xlf.class, p2f.a);
        u54Var.a(bmf.class, a3f.a);
        u54Var.a(zlf.class, w2f.a);
        u54Var.a(v1e.class, dbe.a);
        u54Var.a(r1e.class, kbe.a);
        u54Var.a(ukf.class, qye.a);
        u54Var.a(wkf.class, uye.a);
        u54Var.a(xkf.class, yye.a);
        u54Var.a(x9.class, j9e.a);
        u54Var.a(wyd.class, o9e.a);
        u54Var.a(fkf.class, bye.a);
        u54Var.a(gkf.class, gye.a);
        u54Var.a(tkf.class, mye.a);
        u54Var.a(ryd.class, z8e.a);
        u54Var.a(myd.class, e9e.a);
        u54Var.a(zkf.class, dze.a);
        u54Var.a(alf.class, fze.a);
        u54Var.a(clf.class, jze.a);
        u54Var.a(dlf.class, mze.a);
        u54Var.a(kzd.class, s9e.a);
        u54Var.a(fzd.class, x9e.a);
        u54Var.a(fpf.class, eaf.a);
        u54Var.a(epf.class, haf.a);
        u54Var.a(phf.class, yse.a);
        u54Var.a(uhf.class, ite.a);
        u54Var.a(rhf.class, dte.a);
        u54Var.a(whf.class, mte.a);
        u54Var.a(wnf.class, m7f.a);
        u54Var.a(ynf.class, s7f.a);
        u54Var.a(u4e.class, ufe.a);
        u54Var.a(n4e.class, yfe.a);
        u54Var.a(kpf.class, vaf.a);
        u54Var.a(qnf.class, v6f.a);
        u54Var.a(snf.class, a7f.a);
        u54Var.a(h4e.class, jfe.a);
        u54Var.a(a4e.class, nfe.a);
        u54Var.a(gpf.class, kaf.a);
        u54Var.a(dkf.class, lwe.a);
        u54Var.a(ckf.class, wxe.a);
        u54Var.a(xjf.class, kxe.a);
        u54Var.a(wjf.class, exe.a);
        u54Var.a(zjf.class, nxe.a);
        u54Var.a(akf.class, sxe.a);
        u54Var.a(vjf.class, axe.a);
        u54Var.a(qjf.class, gwe.a);
        u54Var.a(tjf.class, wwe.a);
        u54Var.a(sjf.class, rwe.a);
        u54Var.a(glf.class, o0f.a);
        u54Var.a(sff.class, qoe.a);
        u54Var.a(flf.class, g0f.a);
        u54Var.a(ilf.class, r0f.a);
        u54Var.a(pff.class, moe.a);
        u54Var.a(vff.class, voe.a);
        u54Var.a(cpf.class, v9f.a);
        u54Var.a(aof.class, w7f.a);
        u54Var.a(qpf.class, fbf.a);
        u54Var.a(oof.class, f8f.a);
        u54Var.a(lof.class, z7f.a);
        u54Var.a(npf.class, zaf.a);
        u54Var.a(v5e.class, cge.a);
        u54Var.a(l5e.class, jge.a);
        u54Var.a(opf.class, bbf.a);
        u54Var.a(nff.class, coe.a);
    }

    public final java.lang.Object C(defpackage.xl4 r8, defpackage.cz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esf.C(xl4, cz2):java.lang.Object");
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I0() {
        byte b2 = this.a;
        return false;
    }

    public final java.lang.Object P(java.util.List r6, defpackage.v93 r7, defpackage.cz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esf.P(java.util.List, v93, cz2):java.lang.Object");
    }

    @Override
    public final void Q() {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (j21.a) {
            if4.b("AudioRecorderV2 ".concat(str));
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
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 3:
                return new t36((gje) vn2Var.b(gje.class), (v74) vn2Var.b(v74.class));
            default:
                return new Object();
        }
    }

    @Override
    public final h84 e() {
        throw new IllegalStateException();
    }

    @Override
    public final void e0() {
        byte b2 = this.a;
    }

    @Override
    public final tu4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo0get() {
        return mzb.a;
    }

    @Override
    public final void h0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] i() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final boolean j(or4 or4Var) {
        return false;
    }

    @Override
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void l(Object obj, lgc lgcVar) {
        byte[] bytes = b16.d.b(qga.Companion.serializer(), (qga) obj).getBytes(rl1.a);
        bytes.getClass();
        lgcVar.a.write(bytes);
    }

    @Override
    public final void n(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            b16 b16Var = b16.d;
            String str = new String(o3e.b(fileInputStream), rl1.a);
            esf esfVar = b16Var.b;
            return (qga) b16Var.a(qga.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void q(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void r(String str, Throwable th) {
        if4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final g84 s(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int t() {
        return 1;
    }

    @Override
    public final jmb v(or4 or4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int y(or4 or4Var) {
        return 1;
    }

    @Override
    public final void y0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final xne zzb(Class cls) {
        if (ffe.class.isAssignableFrom(cls)) {
            try {
                return (xne) ffe.h(cls.asSubclass(ffe.class)).d(3);
            } catch (Exception e2) {
                lec.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        eg6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return ffe.class.isAssignableFrom(cls);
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
    public final void B() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void w() {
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
    public final void b(foc focVar) {
    }

    @Override
    public final void f(in6 in6Var) {
    }

    @Override
    public final void m(byte[] bArr) {
    }

    @Override
    public final void h(int i, Serializable serializable) {
    }

    @Override
    public final void u(byte[] bArr, cn8 cn8Var) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
