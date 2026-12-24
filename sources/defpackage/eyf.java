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
public final class eyf implements rja, ct2, nre, l40, pz2, z84, v79, o22, l59, drb, ytc {
    public static eyf b;
    public final byte a;
    public static final eyf c = new eyf((byte) 1);
    public static final eyf d = new eyf((byte) 2);
    public static final pka e = new pka(null, null, null, null, null);
    public static final eyf f = new eyf((byte) 3);
    public static final eyf h = new eyf((byte) 4);
    public static final eyf n = new eyf((byte) 5);
    public static final eyf r = new eyf((byte) 6);
    public static final eyf s = new eyf((byte) 7);
    public static final eyf w = new eyf((byte) 8);
    public static final eyf x = new eyf((byte) 9);
    public static final eyf y = new eyf((byte) 10);
    public static final eyf E = new eyf((byte) 11);
    public static final eyf F = new eyf((byte) 12);

    public eyf(byte b2) {
        this.a = b2;
    }

    public static cf6 H(gk9 gk9Var) {
        jv5 listIterator = gk9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((p07) listIterator.next()).b == null) {
                return v1f.b(new UnsupportedOperationException());
            }
        }
        return v1f.c(gk9Var);
    }

    public static synchronized void V() {
        synchronized (eyf.class) {
            if (b == null) {
                b = new eyf((byte) 0);
            }
        }
    }

    public final void A(l64 l64Var) {
        l64Var.a(uof.class, rze.a);
        l64Var.a(dwf.class, ihf.a);
        l64Var.a(xof.class, uze.a);
        l64Var.a(epf.class, g0f.a);
        l64Var.a(zof.class, a0f.a);
        l64Var.a(cpf.class, k0f.a);
        l64Var.a(ykf.class, mse.a);
        l64Var.a(vkf.class, hse.a);
        l64Var.a(enf.class, pxe.a);
        l64Var.a(bvf.class, aff.a);
        l64Var.a(tkf.class, bse.a);
        l64Var.a(rkf.class, wre.a);
        l64Var.a(orf.class, n7f.a);
        l64Var.a(hxf.class, fwe.a);
        l64Var.a(tmf.class, rwe.a);
        l64Var.a(lmf.class, zve.a);
        l64Var.a(prf.class, s7f.a);
        l64Var.a(yuf.class, mef.a);
        l64Var.a(zuf.class, ref.a);
        l64Var.a(wuf.class, jef.a);
        l64Var.a(npf.class, x1f.a);
        l64Var.a(fxf.class, yne.a);
        l64Var.a(opf.class, b2f.a);
        l64Var.a(csf.class, g9f.a);
        l64Var.a(rsf.class, q9f.a);
        l64Var.a(fsf.class, n9f.a);
        l64Var.a(esf.class, k9f.a);
        l64Var.a(etf.class, qbf.a);
        l64Var.a(gtf.class, vbf.a);
        l64Var.a(jtf.class, ccf.a);
        l64Var.a(htf.class, xbf.a);
        l64Var.a(mpf.class, t1f.a);
        l64Var.a(ktf.class, icf.a);
        l64Var.a(mtf.class, kcf.a);
        l64Var.a(ntf.class, ocf.a);
        l64Var.a(ptf.class, tcf.a);
        l64Var.a(vtf.class, fdf.a);
        l64Var.a(ttf.class, jdf.a);
        l64Var.a(dtf.class, paf.a);
        l64Var.a(lnf.class, oye.a);
        l64Var.a(atf.class, zaf.a);
        l64Var.a(ysf.class, taf.a);
        l64Var.a(btf.class, mbf.a);
        l64Var.a(avf.class, vef.a);
        l64Var.a(mwf.class, dif.a);
        l64Var.a(rjf.class, ope.a);
        l64Var.a(ljf.class, roe.a);
        l64Var.a(wif.class, joe.a);
        l64Var.a(pjf.class, woe.a);
        l64Var.a(wjf.class, bqe.a);
        l64Var.a(tjf.class, vpe.a);
        l64Var.a(yjf.class, hqe.a);
        l64Var.a(bkf.class, nqe.a);
        l64Var.a(dkf.class, sqe.a);
        l64Var.a(fkf.class, zqe.a);
        l64Var.a(hkf.class, dre.a);
        l64Var.a(ade.class, cne.a);
        l64Var.a(nde.class, one.a);
        l64Var.a(gde.class, jne.a);
        l64Var.a(hnf.class, eye.a);
        l64Var.a(alf.class, sse.a);
        l64Var.a(r3e.class, wde.a);
        l64Var.a(l3e.class, bee.a);
        l64Var.a(gmf.class, bve.a);
        l64Var.a(a4e.class, hee.a);
        l64Var.a(w3e.class, mee.a);
        l64Var.a(z6e.class, nge.a);
        l64Var.a(c6e.class, qge.a);
        l64Var.a(l4e.class, qee.a);
        l64Var.a(f4e.class, vee.a);
        l64Var.a(c8e.class, rhe.a);
        l64Var.a(z7e.class, gie.a);
        l64Var.a(z8e.class, cje.a);
        l64Var.a(s8e.class, hje.a);
        l64Var.a(uce.class, qme.a);
        l64Var.a(cce.class, wme.a);
        l64Var.a(l9e.class, nje.a);
        l64Var.a(f9e.class, tje.a);
        l64Var.a(w9e.class, yje.a);
        l64Var.a(p9e.class, fle.a);
        l64Var.a(xwf.class, jff.a);
        l64Var.a(owf.class, xse.a);
        l64Var.a(twf.class, n1f.a);
        l64Var.a(swf.class, g1f.a);
        l64Var.a(qwf.class, jwe.a);
        l64Var.a(wwf.class, hff.a);
        l64Var.a(uwf.class, fff.a);
        l64Var.a(ywf.class, uff.a);
        l64Var.a(rwf.class, vxe.a);
        l64Var.a(exf.class, kif.a);
        l64Var.a(cxf.class, oif.a);
        l64Var.a(axf.class, gif.a);
        l64Var.a(dvf.class, zff.a);
        l64Var.a(ekf.class, aye.a);
        l64Var.a(nnf.class, tye.a);
        l64Var.a(vif.class, doe.a);
        l64Var.a(umf.class, wwe.a);
        l64Var.a(jnf.class, iye.a);
        l64Var.a(imf.class, sve.a);
        l64Var.a(elf.class, kte.a);
        l64Var.a(glf.class, qte.a);
        l64Var.a(clf.class, fte.a);
        l64Var.a(jlf.class, wte.a);
        l64Var.a(jpf.class, d1f.a);
        l64Var.a(hpf.class, o0f.a);
        l64Var.a(f3e.class, sde.a);
        l64Var.a(hwf.class, shf.a);
        l64Var.a(kwf.class, yhf.a);
        l64Var.a(iwf.class, vhf.a);
        l64Var.a(sif.class, tne.a);
        l64Var.a(pkf.class, sre.a);
        l64Var.a(mkf.class, mre.a);
        l64Var.a(kkf.class, hre.a);
        l64Var.a(jrf.class, x6f.a);
        l64Var.a(mrf.class, h7f.a);
        l64Var.a(lrf.class, d7f.a);
        l64Var.a(x5e.class, cge.a);
        l64Var.a(r5e.class, jge.a);
        l64Var.a(rrf.class, v7f.a);
        l64Var.a(vrf.class, l8f.a);
        l64Var.a(srf.class, b8f.a);
        l64Var.a(urf.class, h8f.a);
        l64Var.a(j7e.class, vge.a);
        l64Var.a(f7e.class, bhe.a);
        l64Var.a(jvf.class, rgf.a);
        l64Var.a(ivf.class, ogf.a);
        l64Var.a(ewf.class, lhf.a);
        l64Var.a(fwf.class, phf.a);
        l64Var.a(ssf.class, x9f.a);
        l64Var.a(xsf.class, laf.a);
        l64Var.a(usf.class, baf.a);
        l64Var.a(vsf.class, faf.a);
        l64Var.a(ymf.class, jxe.a);
        l64Var.a(l8e.class, nie.a);
        l64Var.a(g8e.class, tie.a);
        l64Var.a(wmf.class, dxe.a);
        l64Var.a(nmf.class, nwe.a);
        l64Var.a(xrf.class, q8f.a);
        l64Var.a(bsf.class, b9f.a);
        l64Var.a(zrf.class, x8f.a);
        l64Var.a(v7e.class, ehe.a);
        l64Var.a(r7e.class, lhe.a);
        l64Var.a(uqf.class, r4f.a);
        l64Var.a(wqf.class, v4f.a);
        l64Var.a(xqf.class, z4f.a);
        l64Var.a(c5e.class, jfe.a);
        l64Var.a(w9.class, ofe.a);
        l64Var.a(fqf.class, c4f.a);
        l64Var.a(gqf.class, h4f.a);
        l64Var.a(tqf.class, n4f.a);
        l64Var.a(t4e.class, zee.a);
        l64Var.a(o4e.class, efe.a);
        l64Var.a(zqf.class, e5f.a);
        l64Var.a(arf.class, g5f.a);
        l64Var.a(crf.class, k5f.a);
        l64Var.a(drf.class, n5f.a);
        l64Var.a(m5e.class, sfe.a);
        l64Var.a(oy5.class, xfe.a);
        l64Var.a(fvf.class, fgf.a);
        l64Var.a(evf.class, hgf.a);
        l64Var.a(pnf.class, yye.a);
        l64Var.a(unf.class, ize.a);
        l64Var.a(rnf.class, dze.a);
        l64Var.a(wnf.class, mze.a);
        l64Var.a(wtf.class, ndf.a);
        l64Var.a(ytf.class, tdf.a);
        l64Var.a(uae.class, vle.a);
        l64Var.a(nae.class, zle.a);
        l64Var.a(kvf.class, vgf.a);
        l64Var.a(qtf.class, wcf.a);
        l64Var.a(stf.class, bdf.a);
        l64Var.a(hae.class, kle.a);
        l64Var.a(aae.class, ole.a);
        l64Var.a(gvf.class, kgf.a);
        l64Var.a(dqf.class, l2f.a);
        l64Var.a(cqf.class, x3f.a);
        l64Var.a(xpf.class, k3f.a);
        l64Var.a(wpf.class, e3f.a);
        l64Var.a(zpf.class, n3f.a);
        l64Var.a(aqf.class, s3f.a);
        l64Var.a(vpf.class, a3f.a);
        l64Var.a(qpf.class, g2f.a);
        l64Var.a(tpf.class, w2f.a);
        l64Var.a(spf.class, r2f.a);
        l64Var.a(grf.class, p6f.a);
        l64Var.a(slf.class, que.a);
        l64Var.a(frf.class, h6f.a);
        l64Var.a(irf.class, s6f.a);
        l64Var.a(plf.class, mue.a);
        l64Var.a(vlf.class, vue.a);
        l64Var.a(cvf.class, wff.a);
        l64Var.a(auf.class, xdf.a);
        l64Var.a(qvf.class, fhf.a);
        l64Var.a(ouf.class, gef.a);
        l64Var.a(luf.class, aef.a);
        l64Var.a(nvf.class, zgf.a);
        l64Var.a(vbe.class, dme.a);
        l64Var.a(lbe.class, kme.a);
        l64Var.a(ovf.class, bhf.a);
        l64Var.a(nlf.class, cue.a);
    }

    public final java.lang.Object B(defpackage.lm4 r8, defpackage.oz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eyf.B(lm4, oz2):java.lang.Object");
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean I0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 3:
                return new j66((hpe) ko2Var.b(hpe.class), (m84) ko2Var.b(m84.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void Q() {
        byte b2 = this.a;
    }

    public final java.lang.Object R(java.util.List r6, defpackage.ha3 r7, defpackage.oz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eyf.R(java.util.List, ha3, oz2):java.lang.Object");
    }

    @Override
    public final void T() {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (l21.a) {
            zf4.b("AudioRecorderV2 ".concat(str));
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
    public final y84 f() {
        throw new IllegalStateException();
    }

    @Override
    public final boolean g(is4 is4Var) {
        return false;
    }

    @Override
    public final Object mo8get() {
        return q4c.a;
    }

    @Override
    public final void h(Object obj, llc llcVar) {
        byte[] bytes = q36.d.b(pka.Companion.serializer(), (pka) obj).getBytes(tl1.a);
        bytes.getClass();
        llcVar.a.write(bytes);
    }

    @Override
    public final uv4 i(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final void j0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final Object m(FileInputStream fileInputStream) {
        try {
            q36 q36Var = q36.d;
            String str = new String(k9e.b(fileInputStream), tl1.a);
            eyf eyfVar = q36Var.b;
            return (pka) q36Var.a(pka.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final frb n(is4 is4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void q(String str, Throwable th) {
        zf4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final void s(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override
    public final void t(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final x84 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final void u0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final int w() {
        return 1;
    }

    @Override
    public final int y(is4 is4Var) {
        return 1;
    }

    @Override
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final xte zzb(Class cls) {
        if (gle.class.isAssignableFrom(cls)) {
            try {
                return (xte) gle.h(cls.asSubclass(gle.class)).d(3);
            } catch (Exception e2) {
                xhc.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        vi6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return gle.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void L() {
    }

    private final void O() {
    }

    private final void P() {
    }

    @Override
    public final void D() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void v() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void M(Object obj) {
    }

    private final void N(Object obj) {
    }

    @Override
    public final void b(buc bucVar) {
    }

    @Override
    public final void l(byte[] bArr) {
    }

    @Override
    public final void p(d65 d65Var) {
    }

    @Override
    public final void e(int i, Serializable serializable) {
    }

    @Override
    public final void x(byte[] bArr, vq8 vq8Var) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void U(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void C(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
