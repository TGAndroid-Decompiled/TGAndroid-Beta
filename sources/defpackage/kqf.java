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
public final class kqf implements fea, js2, tje, a40, yy2, e84, d29, q22, wz8, mkb, fmc {
    public static kqf b;
    public final byte a;
    public static final kqf c = new kqf((byte) 1);
    public static final kqf d = new kqf((byte) 2);
    public static final yea e = new yea(null, null, null, null, null);
    public static final kqf f = new kqf((byte) 3);
    public static final kqf h = new kqf((byte) 4);
    public static final kqf n = new kqf((byte) 5);
    public static final kqf r = new kqf((byte) 6);
    public static final kqf s = new kqf((byte) 7);
    public static final kqf w = new kqf((byte) 8);
    public static final kqf x = new kqf((byte) 9);
    public static final kqf y = new kqf((byte) 10);
    public static final kqf E = new kqf((byte) 11);
    public static final kqf F = new kqf((byte) 12);

    public kqf(byte b2) {
        this.a = b2;
    }

    public static vb6 I(te9 te9Var) {
        hs5 listIterator = te9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((cx6) listIterator.next()).b == null) {
                return eue.b(new UnsupportedOperationException());
            }
        }
        return eue.c(te9Var);
    }

    public static synchronized void T() {
        synchronized (kqf.class) {
            if (b == null) {
                b = new kqf((byte) 0);
            }
        }
    }

    public final void A(p54 p54Var) {
        p54Var.a(ahf.class, xre.a);
        p54Var.a(jof.class, o9f.a);
        p54Var.a(dhf.class, ase.a);
        p54Var.a(khf.class, mse.a);
        p54Var.a(fhf.class, gse.a);
        p54Var.a(ihf.class, qse.a);
        p54Var.a(edf.class, ske.a);
        p54Var.a(bdf.class, nke.a);
        p54Var.a(jff.class, vpe.a);
        p54Var.a(hnf.class, f7f.a);
        p54Var.a(zcf.class, hke.a);
        p54Var.a(xcf.class, cke.a);
        p54Var.a(ujf.class, sze.a);
        p54Var.a(npf.class, loe.a);
        p54Var.a(zef.class, xoe.a);
        p54Var.a(ref.class, foe.a);
        p54Var.a(vjf.class, xze.a);
        p54Var.a(enf.class, r6f.a);
        p54Var.a(fnf.class, w6f.a);
        p54Var.a(cnf.class, o6f.a);
        p54Var.a(thf.class, due.a);
        p54Var.a(lpf.class, dge.a);
        p54Var.a(uhf.class, hue.a);
        p54Var.a(ikf.class, l1f.a);
        p54Var.a(xkf.class, v1f.a);
        p54Var.a(lkf.class, s1f.a);
        p54Var.a(kkf.class, p1f.a);
        p54Var.a(klf.class, v3f.a);
        p54Var.a(mlf.class, a4f.a);
        p54Var.a(plf.class, h4f.a);
        p54Var.a(nlf.class, c4f.a);
        p54Var.a(shf.class, zte.a);
        p54Var.a(qlf.class, n4f.a);
        p54Var.a(slf.class, p4f.a);
        p54Var.a(tlf.class, t4f.a);
        p54Var.a(vlf.class, y4f.a);
        p54Var.a(bmf.class, k5f.a);
        p54Var.a(zlf.class, o5f.a);
        p54Var.a(jlf.class, u2f.a);
        p54Var.a(rff.class, uqe.a);
        p54Var.a(glf.class, e3f.a);
        p54Var.a(elf.class, y2f.a);
        p54Var.a(hlf.class, r3f.a);
        p54Var.a(gnf.class, a7f.a);
        p54Var.a(sof.class, jaf.a);
        p54Var.a(yld.class, uhe.a);
        p54Var.a(rbf.class, wge.a);
        p54Var.a(cbf.class, oge.a);
        p54Var.a(vbf.class, bhe.a);
        p54Var.a(ccf.class, hie.a);
        p54Var.a(ybf.class, bie.a);
        p54Var.a(ecf.class, nie.a);
        p54Var.a(hcf.class, tie.a);
        p54Var.a(jcf.class, yie.a);
        p54Var.a(lcf.class, fje.a);
        p54Var.a(ncf.class, jje.a);
        p54Var.a(g5e.class, hfe.a);
        p54Var.a(t5e.class, tfe.a);
        p54Var.a(m5e.class, ofe.a);
        p54Var.a(nff.class, kqe.a);
        p54Var.a(gdf.class, yke.a);
        p54Var.a(vvd.class, c6e.a);
        p54Var.a(pvd.class, h6e.a);
        p54Var.a(mef.class, hne.a);
        p54Var.a(ewd.class, n6e.a);
        p54Var.a(awd.class, s6e.a);
        p54Var.a(fzd.class, s8e.a);
        p54Var.a(hyd.class, v8e.a);
        p54Var.a(pwd.class, w6e.a);
        p54Var.a(jwd.class, b7e.a);
        p54Var.a(i0e.class, w9e.a);
        p54Var.a(f0e.class, lae.a);
        p54Var.a(f1e.class, hbe.a);
        p54Var.a(y0e.class, mbe.a);
        p54Var.a(a5e.class, vee.a);
        p54Var.a(i4e.class, bfe.a);
        p54Var.a(r1e.class, sbe.a);
        p54Var.a(l1e.class, ybe.a);
        p54Var.a(c2e.class, dce.a);
        p54Var.a(v1e.class, kde.a);
        p54Var.a(dpf.class, o7f.a);
        p54Var.a(uof.class, dle.a);
        p54Var.a(zof.class, tte.a);
        p54Var.a(yof.class, mte.a);
        p54Var.a(wof.class, poe.a);
        p54Var.a(cpf.class, m7f.a);
        p54Var.a(apf.class, k7f.a);
        p54Var.a(epf.class, z7f.a);
        p54Var.a(xof.class, bqe.a);
        p54Var.a(kpf.class, qaf.a);
        p54Var.a(ipf.class, uaf.a);
        p54Var.a(gpf.class, maf.a);
        p54Var.a(jnf.class, e8f.a);
        p54Var.a(lff.class, gqe.a);
        p54Var.a(tff.class, zqe.a);
        p54Var.a(bbf.class, ige.a);
        p54Var.a(aff.class, cpe.a);
        p54Var.a(pff.class, oqe.a);
        p54Var.a(oef.class, yne.a);
        p54Var.a(kdf.class, qle.a);
        p54Var.a(mdf.class, wle.a);
        p54Var.a(fce.class, lle.a);
        p54Var.a(pdf.class, cme.a);
        p54Var.a(phf.class, jte.a);
        p54Var.a(nhf.class, use.a);
        p54Var.a(jvd.class, y5e.a);
        p54Var.a(nof.class, y9f.a);
        p54Var.a(qof.class, eaf.a);
        p54Var.a(oof.class, baf.a);
        p54Var.a(yaf.class, yfe.a);
        p54Var.a(vcf.class, yje.a);
        p54Var.a(scf.class, sje.a);
        p54Var.a(qcf.class, nje.a);
        p54Var.a(pjf.class, cze.a);
        p54Var.a(sjf.class, mze.a);
        p54Var.a(rjf.class, ize.a);
        p54Var.a(cyd.class, h8e.a);
        p54Var.a(wxd.class, o8e.a);
        p54Var.a(xjf.class, a0f.a);
        p54Var.a(bkf.class, q0f.a);
        p54Var.a(yjf.class, g0f.a);
        p54Var.a(akf.class, m0f.a);
        p54Var.a(pzd.class, a9e.a);
        p54Var.a(lzd.class, g9e.a);
        p54Var.a(pnf.class, x8f.a);
        p54Var.a(onf.class, u8f.a);
        p54Var.a(kof.class, r9f.a);
        p54Var.a(lof.class, v9f.a);
        p54Var.a(ykf.class, c2f.a);
        p54Var.a(dlf.class, q2f.a);
        p54Var.a(alf.class, g2f.a);
        p54Var.a(blf.class, k2f.a);
        p54Var.a(dff.class, ppe.a);
        p54Var.a(r0e.class, sae.a);
        p54Var.a(m0e.class, yae.a);
        p54Var.a(kcf.class, jpe.a);
        p54Var.a(tef.class, toe.a);
        p54Var.a(dkf.class, v0f.a);
        p54Var.a(hkf.class, g1f.a);
        p54Var.a(fkf.class, c1f.a);
        p54Var.a(b0e.class, j9e.a);
        p54Var.a(xzd.class, q9e.a);
        p54Var.a(ajf.class, wwe.a);
        p54Var.a(cjf.class, axe.a);
        p54Var.a(djf.class, exe.a);
        p54Var.a(v9.class, p7e.a);
        p54Var.a(cxd.class, u7e.a);
        p54Var.a(lif.class, hwe.a);
        p54Var.a(mif.class, mwe.a);
        p54Var.a(zif.class, swe.a);
        p54Var.a(xwd.class, f7e.a);
        p54Var.a(swd.class, k7e.a);
        p54Var.a(fjf.class, jxe.a);
        p54Var.a(gjf.class, lxe.a);
        p54Var.a(ijf.class, pxe.a);
        p54Var.a(jjf.class, sxe.a);
        p54Var.a(rxd.class, y7e.a);
        p54Var.a(mxd.class, d8e.a);
        p54Var.a(lnf.class, k8f.a);
        p54Var.a(knf.class, n8f.a);
        p54Var.a(vff.class, ere.a);
        p54Var.a(agf.class, ore.a);
        p54Var.a(xff.class, jre.a);
        p54Var.a(cgf.class, sre.a);
        p54Var.a(cmf.class, s5f.a);
        p54Var.a(emf.class, y5f.a);
        p54Var.a(a3e.class, aee.a);
        p54Var.a(t2e.class, eee.a);
        p54Var.a(qnf.class, b9f.a);
        p54Var.a(wlf.class, b5f.a);
        p54Var.a(ylf.class, g5f.a);
        p54Var.a(n2e.class, pde.a);
        p54Var.a(g2e.class, tde.a);
        p54Var.a(mnf.class, q8f.a);
        p54Var.a(jif.class, rue.a);
        p54Var.a(iif.class, cwe.a);
        p54Var.a(dif.class, qve.a);
        p54Var.a(cif.class, kve.a);
        p54Var.a(fif.class, tve.a);
        p54Var.a(gif.class, yve.a);
        p54Var.a(bif.class, gve.a);
        p54Var.a(whf.class, mue.a);
        p54Var.a(zhf.class, cve.a);
        p54Var.a(yhf.class, xue.a);
        p54Var.a(mjf.class, uye.a);
        p54Var.a(ydf.class, wme.a);
        p54Var.a(ljf.class, mye.a);
        p54Var.a(ojf.class, xye.a);
        p54Var.a(vdf.class, sme.a);
        p54Var.a(bef.class, bne.a);
        p54Var.a(inf.class, b8f.a);
        p54Var.a(gmf.class, c6f.a);
        p54Var.a(wnf.class, l9f.a);
        p54Var.a(umf.class, l6f.a);
        p54Var.a(rmf.class, f6f.a);
        p54Var.a(tnf.class, e9f.a);
        p54Var.a(b4e.class, iee.a);
        p54Var.a(r3e.class, pee.a);
        p54Var.a(unf.class, h9f.a);
        p54Var.a(tdf.class, ime.a);
    }

    @Override
    public final int B(dr4 dr4Var) {
        return 1;
    }

    public final java.lang.Object C(defpackage.ll4 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqf.C(ll4, xy2):java.lang.Object");
    }

    public final java.lang.Object P(java.util.List r6, defpackage.q93 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kqf.P(java.util.List, q93, xy2):java.lang.Object");
    }

    @Override
    public final void R() {
        byte b2 = this.a;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 3:
                return new e36((mhe) rn2Var.b(mhe.class), (r74) rn2Var.b(r74.class));
            default:
                return new Object();
        }
    }

    @Override
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void b0() {
        byte b2 = this.a;
    }

    @Override
    public final void c(String str) {
        if (d21.a) {
            ve4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final d84 d() {
        throw new IllegalStateException();
    }

    @Override
    public final Object e() {
        return e;
    }

    @Override
    public final void e0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final gu4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] g() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final Object mo11get() {
        return pxb.a;
    }

    @Override
    public final void h(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean k(dr4 dr4Var) {
        return false;
    }

    @Override
    public final void m(Object obj, pec pecVar) {
        byte[] bytes = m06.d.b(yea.Companion.serializer(), (yea) obj).getBytes(ll1.a);
        bytes.getClass();
        pecVar.a.write(bytes);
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
    public final void p0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            m06 m06Var = m06.d;
            String str = new String(u1e.b(fileInputStream), ll1.a);
            kqf kqfVar = m06Var.b;
            return (yea) m06Var.a(yea.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(String str, Throwable th) {
        ve4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final c84 t(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final int u() {
        return 1;
    }

    @Override
    public final okb w(dr4 dr4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final boolean x() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean z0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final dme zzb(Class cls) {
        if (lde.class.isAssignableFrom(cls)) {
            try {
                return (dme) lde.h(cls.asSubclass(lde.class)).d(3);
            } catch (Exception e2) {
                rkc.f("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        of6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return lde.class.isAssignableFrom(cls);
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
    public final void D() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void y() {
    }

    private final void G(TLRPC.User user) {
    }

    private final void H(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override
    public final void a(imc imcVar) {
    }

    @Override
    public final void j(byte[] bArr) {
    }

    @Override
    public final void l(sfd sfdVar) {
    }

    @Override
    public final void i(int i, Serializable serializable) {
    }

    @Override
    public final void v(byte[] bArr, ol8 ol8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void F(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
