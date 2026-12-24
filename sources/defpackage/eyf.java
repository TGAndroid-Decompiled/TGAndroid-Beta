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
        l64Var.a(tof.class, rze.a);
        l64Var.a(dwf.class, hhf.a);
        l64Var.a(wof.class, uze.a);
        l64Var.a(dpf.class, g0f.a);
        l64Var.a(yof.class, a0f.a);
        l64Var.a(bpf.class, k0f.a);
        l64Var.a(xkf.class, mse.a);
        l64Var.a(ukf.class, hse.a);
        l64Var.a(dnf.class, pxe.a);
        l64Var.a(bvf.class, zef.a);
        l64Var.a(skf.class, bse.a);
        l64Var.a(qkf.class, wre.a);
        l64Var.a(nrf.class, m7f.a);
        l64Var.a(hxf.class, fwe.a);
        l64Var.a(smf.class, rwe.a);
        l64Var.a(kmf.class, zve.a);
        l64Var.a(orf.class, r7f.a);
        l64Var.a(yuf.class, lef.a);
        l64Var.a(zuf.class, qef.a);
        l64Var.a(wuf.class, ief.a);
        l64Var.a(mpf.class, x1f.a);
        l64Var.a(fxf.class, yne.a);
        l64Var.a(npf.class, b2f.a);
        l64Var.a(bsf.class, f9f.a);
        l64Var.a(qsf.class, p9f.a);
        l64Var.a(esf.class, m9f.a);
        l64Var.a(dsf.class, j9f.a);
        l64Var.a(etf.class, pbf.a);
        l64Var.a(gtf.class, ubf.a);
        l64Var.a(jtf.class, bcf.a);
        l64Var.a(htf.class, wbf.a);
        l64Var.a(lpf.class, t1f.a);
        l64Var.a(ktf.class, hcf.a);
        l64Var.a(mtf.class, jcf.a);
        l64Var.a(ntf.class, ncf.a);
        l64Var.a(ptf.class, scf.a);
        l64Var.a(vtf.class, edf.a);
        l64Var.a(ttf.class, idf.a);
        l64Var.a(dtf.class, oaf.a);
        l64Var.a(knf.class, oye.a);
        l64Var.a(atf.class, yaf.a);
        l64Var.a(ysf.class, saf.a);
        l64Var.a(btf.class, lbf.a);
        l64Var.a(avf.class, uef.a);
        l64Var.a(mwf.class, cif.a);
        l64Var.a(qjf.class, ope.a);
        l64Var.a(kjf.class, roe.a);
        l64Var.a(vif.class, joe.a);
        l64Var.a(ojf.class, woe.a);
        l64Var.a(vjf.class, bqe.a);
        l64Var.a(sjf.class, vpe.a);
        l64Var.a(xjf.class, hqe.a);
        l64Var.a(akf.class, nqe.a);
        l64Var.a(ckf.class, sqe.a);
        l64Var.a(ekf.class, zqe.a);
        l64Var.a(gkf.class, dre.a);
        l64Var.a(ade.class, cne.a);
        l64Var.a(nde.class, one.a);
        l64Var.a(gde.class, jne.a);
        l64Var.a(gnf.class, eye.a);
        l64Var.a(zkf.class, sse.a);
        l64Var.a(r3e.class, wde.a);
        l64Var.a(l3e.class, bee.a);
        l64Var.a(fmf.class, bve.a);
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
        l64Var.a(xwf.class, iff.a);
        l64Var.a(owf.class, xse.a);
        l64Var.a(twf.class, n1f.a);
        l64Var.a(swf.class, g1f.a);
        l64Var.a(qwf.class, jwe.a);
        l64Var.a(wwf.class, gff.a);
        l64Var.a(uwf.class, eff.a);
        l64Var.a(ywf.class, tff.a);
        l64Var.a(rwf.class, vxe.a);
        l64Var.a(exf.class, jif.a);
        l64Var.a(cxf.class, nif.a);
        l64Var.a(axf.class, fif.a);
        l64Var.a(dvf.class, yff.a);
        l64Var.a(dkf.class, aye.a);
        l64Var.a(mnf.class, tye.a);
        l64Var.a(uif.class, doe.a);
        l64Var.a(tmf.class, wwe.a);
        l64Var.a(inf.class, iye.a);
        l64Var.a(hmf.class, sve.a);
        l64Var.a(dlf.class, kte.a);
        l64Var.a(flf.class, qte.a);
        l64Var.a(blf.class, fte.a);
        l64Var.a(ilf.class, wte.a);
        l64Var.a(ipf.class, d1f.a);
        l64Var.a(gpf.class, o0f.a);
        l64Var.a(f3e.class, sde.a);
        l64Var.a(hwf.class, rhf.a);
        l64Var.a(kwf.class, xhf.a);
        l64Var.a(iwf.class, uhf.a);
        l64Var.a(rif.class, tne.a);
        l64Var.a(okf.class, sre.a);
        l64Var.a(lkf.class, mre.a);
        l64Var.a(jkf.class, hre.a);
        l64Var.a(irf.class, w6f.a);
        l64Var.a(lrf.class, g7f.a);
        l64Var.a(krf.class, c7f.a);
        l64Var.a(x5e.class, cge.a);
        l64Var.a(r5e.class, jge.a);
        l64Var.a(qrf.class, u7f.a);
        l64Var.a(urf.class, k8f.a);
        l64Var.a(rrf.class, a8f.a);
        l64Var.a(trf.class, g8f.a);
        l64Var.a(j7e.class, vge.a);
        l64Var.a(f7e.class, bhe.a);
        l64Var.a(jvf.class, qgf.a);
        l64Var.a(ivf.class, ngf.a);
        l64Var.a(ewf.class, khf.a);
        l64Var.a(fwf.class, ohf.a);
        l64Var.a(rsf.class, w9f.a);
        l64Var.a(xsf.class, kaf.a);
        l64Var.a(usf.class, aaf.a);
        l64Var.a(vsf.class, eaf.a);
        l64Var.a(xmf.class, jxe.a);
        l64Var.a(l8e.class, nie.a);
        l64Var.a(g8e.class, tie.a);
        l64Var.a(vmf.class, dxe.a);
        l64Var.a(mmf.class, nwe.a);
        l64Var.a(wrf.class, p8f.a);
        l64Var.a(asf.class, a9f.a);
        l64Var.a(yrf.class, w8f.a);
        l64Var.a(v7e.class, ehe.a);
        l64Var.a(r7e.class, lhe.a);
        l64Var.a(tqf.class, q4f.a);
        l64Var.a(vqf.class, u4f.a);
        l64Var.a(wqf.class, y4f.a);
        l64Var.a(c5e.class, jfe.a);
        l64Var.a(w9.class, ofe.a);
        l64Var.a(eqf.class, b4f.a);
        l64Var.a(fqf.class, g4f.a);
        l64Var.a(sqf.class, m4f.a);
        l64Var.a(t4e.class, zee.a);
        l64Var.a(o4e.class, efe.a);
        l64Var.a(yqf.class, d5f.a);
        l64Var.a(zqf.class, f5f.a);
        l64Var.a(brf.class, j5f.a);
        l64Var.a(crf.class, m5f.a);
        l64Var.a(m5e.class, sfe.a);
        l64Var.a(oy5.class, xfe.a);
        l64Var.a(fvf.class, egf.a);
        l64Var.a(evf.class, ggf.a);
        l64Var.a(onf.class, yye.a);
        l64Var.a(tnf.class, ize.a);
        l64Var.a(qnf.class, dze.a);
        l64Var.a(vnf.class, mze.a);
        l64Var.a(wtf.class, mdf.a);
        l64Var.a(ytf.class, sdf.a);
        l64Var.a(uae.class, vle.a);
        l64Var.a(nae.class, zle.a);
        l64Var.a(kvf.class, ugf.a);
        l64Var.a(qtf.class, vcf.a);
        l64Var.a(stf.class, adf.a);
        l64Var.a(hae.class, kle.a);
        l64Var.a(aae.class, ole.a);
        l64Var.a(gvf.class, jgf.a);
        l64Var.a(cqf.class, l2f.a);
        l64Var.a(bqf.class, w3f.a);
        l64Var.a(wpf.class, k3f.a);
        l64Var.a(vpf.class, e3f.a);
        l64Var.a(ypf.class, n3f.a);
        l64Var.a(zpf.class, s3f.a);
        l64Var.a(upf.class, a3f.a);
        l64Var.a(ppf.class, g2f.a);
        l64Var.a(spf.class, w2f.a);
        l64Var.a(rpf.class, r2f.a);
        l64Var.a(frf.class, o6f.a);
        l64Var.a(rlf.class, que.a);
        l64Var.a(erf.class, g6f.a);
        l64Var.a(hrf.class, r6f.a);
        l64Var.a(olf.class, mue.a);
        l64Var.a(ulf.class, vue.a);
        l64Var.a(cvf.class, vff.a);
        l64Var.a(auf.class, wdf.a);
        l64Var.a(qvf.class, ehf.a);
        l64Var.a(ouf.class, fef.a);
        l64Var.a(luf.class, zdf.a);
        l64Var.a(nvf.class, ygf.a);
        l64Var.a(vbe.class, dme.a);
        l64Var.a(lbe.class, kme.a);
        l64Var.a(ovf.class, ahf.a);
        l64Var.a(mlf.class, cue.a);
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
                gic.h("Unable to get message info for ".concat(cls.getName()), e2);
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
