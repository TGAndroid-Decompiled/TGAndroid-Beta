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
public final class pmf implements fba, cr2, yfe, d30, kx2, m64, zy8, q12, sw8, ghb, uic {
    public static pmf b;
    public final byte a;
    public static final pmf c = new pmf((byte) 1);
    public static final pmf d = new pmf((byte) 2);
    public static final yba e = new yba(null, null, null, null, null);
    public static final pmf f = new pmf((byte) 3);
    public static final pmf h = new pmf((byte) 4);
    public static final pmf n = new pmf((byte) 5);
    public static final pmf r = new pmf((byte) 6);
    public static final pmf s = new pmf((byte) 7);
    public static final pmf w = new pmf((byte) 8);
    public static final pmf x = new pmf((byte) 9);
    public static final pmf y = new pmf((byte) 10);
    public static final pmf E = new pmf((byte) 11);
    public static final pmf F = new pmf((byte) 12);

    public pmf(byte b2) {
        this.a = b2;
    }

    public static a96 G(rb9 rb9Var) {
        mp5 listIterator = rb9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((ju6) listIterator.next()).b == null) {
                return cqe.b(new UnsupportedOperationException());
            }
        }
        return cqe.c(rb9Var);
    }

    public static synchronized void S() {
        synchronized (pmf.class) {
            if (b == null) {
                b = new pmf((byte) 0);
            }
        }
    }

    public final void A(v34 v34Var) {
        v34Var.a(fdf.class, doe.a);
        v34Var.a(okf.class, t5f.a);
        v34Var.a(idf.class, goe.a);
        v34Var.a(pdf.class, soe.a);
        v34Var.a(kdf.class, moe.a);
        v34Var.a(ndf.class, woe.a);
        v34Var.a(j9f.class, xge.a);
        v34Var.a(g9f.class, sge.a);
        v34Var.a(obf.class, bme.a);
        v34Var.a(mjf.class, l3f.a);
        v34Var.a(e9f.class, mge.a);
        v34Var.a(c9f.class, hge.a);
        v34Var.a(zff.class, xve.a);
        v34Var.a(slf.class, rke.a);
        v34Var.a(dbf.class, dle.a);
        v34Var.a(waf.class, lke.a);
        v34Var.a(agf.class, dwe.a);
        v34Var.a(jjf.class, x2f.a);
        v34Var.a(kjf.class, c3f.a);
        v34Var.a(hjf.class, t2f.a);
        v34Var.a(ydf.class, jqe.a);
        v34Var.a(qlf.class, hce.a);
        v34Var.a(zdf.class, nqe.a);
        v34Var.a(ngf.class, rxe.a);
        v34Var.a(chf.class, bye.a);
        v34Var.a(qgf.class, yxe.a);
        v34Var.a(pgf.class, vxe.a);
        v34Var.a(phf.class, b0f.a);
        v34Var.a(rhf.class, g0f.a);
        v34Var.a(uhf.class, n0f.a);
        v34Var.a(shf.class, i0f.a);
        v34Var.a(xdf.class, fqe.a);
        v34Var.a(vhf.class, t0f.a);
        v34Var.a(xhf.class, v0f.a);
        v34Var.a(yhf.class, z0f.a);
        v34Var.a(aif.class, e1f.a);
        v34Var.a(gif.class, q1f.a);
        v34Var.a(eif.class, u1f.a);
        v34Var.a(ohf.class, aze.a);
        v34Var.a(wbf.class, ane.a);
        v34Var.a(lhf.class, kze.a);
        v34Var.a(jhf.class, eze.a);
        v34Var.a(mhf.class, xze.a);
        v34Var.a(ljf.class, g3f.a);
        v34Var.a(xkf.class, o6f.a);
        v34Var.a(b8f.class, zde.a);
        v34Var.a(w7f.class, ade.a);
        v34Var.a(h7f.class, sce.a);
        v34Var.a(cid.class, fde.a);
        v34Var.a(h8f.class, mee.a);
        v34Var.a(d8f.class, gee.a);
        v34Var.a(j8f.class, see.a);
        v34Var.a(m8f.class, yee.a);
        v34Var.a(o8f.class, dfe.a);
        v34Var.a(q8f.class, kfe.a);
        v34Var.a(s8f.class, ofe.a);
        v34Var.a(k1e.class, lbe.a);
        v34Var.a(x1e.class, xbe.a);
        v34Var.a(q1e.class, sbe.a);
        v34Var.a(sbf.class, qme.a);
        v34Var.a(j8e.class, dhe.a);
        v34Var.a(zrd.class, g2e.a);
        v34Var.a(trd.class, l2e.a);
        v34Var.a(raf.class, mje.a);
        v34Var.a(isd.class, r2e.a);
        v34Var.a(esd.class, w2e.a);
        v34Var.a(ivd.class, w4e.a);
        v34Var.a(lud.class, z4e.a);
        v34Var.a(tsd.class, a3e.a);
        v34Var.a(nsd.class, f3e.a);
        v34Var.a(mwd.class, a6e.a);
        v34Var.a(jwd.class, p6e.a);
        v34Var.a(jxd.class, l7e.a);
        v34Var.a(cxd.class, q7e.a);
        v34Var.a(e1e.class, zae.a);
        v34Var.a(m0e.class, fbe.a);
        v34Var.a(vxd.class, w7e.a);
        v34Var.a(pxd.class, c8e.a);
        v34Var.a(gyd.class, h8e.a);
        v34Var.a(zxd.class, o9e.a);
        v34Var.a(ilf.class, u3f.a);
        v34Var.a(zkf.class, ihe.a);
        v34Var.a(elf.class, zpe.a);
        v34Var.a(dlf.class, spe.a);
        v34Var.a(blf.class, vke.a);
        v34Var.a(hlf.class, s3f.a);
        v34Var.a(flf.class, q3f.a);
        v34Var.a(jlf.class, f4f.a);
        v34Var.a(clf.class, hme.a);
        v34Var.a(plf.class, v6f.a);
        v34Var.a(nlf.class, z6f.a);
        v34Var.a(llf.class, r6f.a);
        v34Var.a(ojf.class, k4f.a);
        v34Var.a(qbf.class, mme.a);
        v34Var.a(ybf.class, fne.a);
        v34Var.a(g7f.class, mce.a);
        v34Var.a(ebf.class, ile.a);
        v34Var.a(ubf.class, ume.a);
        v34Var.a(taf.class, eke.a);
        v34Var.a(p9f.class, vhe.a);
        v34Var.a(r9f.class, bie.a);
        v34Var.a(m9f.class, qhe.a);
        v34Var.a(u9f.class, hie.a);
        v34Var.a(udf.class, ppe.a);
        v34Var.a(sdf.class, ape.a);
        v34Var.a(nrd.class, c2e.a);
        v34Var.a(skf.class, d6f.a);
        v34Var.a(vkf.class, j6f.a);
        v34Var.a(tkf.class, g6f.a);
        v34Var.a(d7f.class, cce.a);
        v34Var.a(a9f.class, dge.a);
        v34Var.a(x8f.class, xfe.a);
        v34Var.a(v8f.class, sfe.a);
        v34Var.a(uff.class, ive.a);
        v34Var.a(xff.class, sve.a);
        v34Var.a(wff.class, ove.a);
        v34Var.a(gud.class, l4e.a);
        v34Var.a(aud.class, s4e.a);
        v34Var.a(cgf.class, gwe.a);
        v34Var.a(ggf.class, wwe.a);
        v34Var.a(dgf.class, mwe.a);
        v34Var.a(fgf.class, swe.a);
        v34Var.a(svd.class, e5e.a);
        v34Var.a(ovd.class, k5e.a);
        v34Var.a(ujf.class, c5f.a);
        v34Var.a(tjf.class, z4f.a);
        v34Var.a(pkf.class, w5f.a);
        v34Var.a(qkf.class, a6f.a);
        v34Var.a(dhf.class, iye.a);
        v34Var.a(ihf.class, wye.a);
        v34Var.a(fhf.class, mye.a);
        v34Var.a(ghf.class, qye.a);
        v34Var.a(ibf.class, vle.a);
        v34Var.a(vwd.class, w6e.a);
        v34Var.a(qwd.class, c7e.a);
        v34Var.a(gbf.class, ple.a);
        v34Var.a(p8f.class, zke.a);
        v34Var.a(igf.class, bxe.a);
        v34Var.a(mgf.class, mxe.a);
        v34Var.a(kgf.class, ixe.a);
        v34Var.a(fwd.class, n5e.a);
        v34Var.a(awd.class, u5e.a);
        v34Var.a(fff.class, cte.a);
        v34Var.a(hff.class, gte.a);
        v34Var.a(iff.class, kte.a);
        v34Var.a(ktd.class, t3e.a);
        v34Var.a(u9.class, y3e.a);
        v34Var.a(qef.class, nse.a);
        v34Var.a(ref.class, sse.a);
        v34Var.a(eff.class, yse.a);
        v34Var.a(btd.class, j3e.a);
        v34Var.a(wsd.class, o3e.a);
        v34Var.a(kff.class, pte.a);
        v34Var.a(lff.class, rte.a);
        v34Var.a(nff.class, vte.a);
        v34Var.a(off.class, yte.a);
        v34Var.a(vtd.class, c4e.a);
        v34Var.a(ptd.class, h4e.a);
        v34Var.a(qjf.class, q4f.a);
        v34Var.a(pjf.class, s4f.a);
        v34Var.a(acf.class, kne.a);
        v34Var.a(fcf.class, une.a);
        v34Var.a(ccf.class, pne.a);
        v34Var.a(hcf.class, yne.a);
        v34Var.a(hif.class, y1f.a);
        v34Var.a(jif.class, e2f.a);
        v34Var.a(cm2.class, eae.a);
        v34Var.a(xyd.class, iae.a);
        v34Var.a(vjf.class, f5f.a);
        v34Var.a(bif.class, h1f.a);
        v34Var.a(dif.class, l1f.a);
        v34Var.a(ryd.class, t9e.a);
        v34Var.a(kyd.class, x9e.a);
        v34Var.a(rjf.class, v4f.a);
        v34Var.a(oef.class, xqe.a);
        v34Var.a(nef.class, ise.a);
        v34Var.a(ief.class, wre.a);
        v34Var.a(hef.class, qre.a);
        v34Var.a(kef.class, zre.a);
        v34Var.a(lef.class, ese.a);
        v34Var.a(gef.class, mre.a);
        v34Var.a(bef.class, sqe.a);
        v34Var.a(eef.class, ire.a);
        v34Var.a(def.class, dre.a);
        v34Var.a(rff.class, ave.a);
        v34Var.a(daf.class, bje.a);
        v34Var.a(qff.class, sue.a);
        v34Var.a(tff.class, dve.a);
        v34Var.a(aaf.class, xie.a);
        v34Var.a(gaf.class, gje.a);
        v34Var.a(njf.class, h4f.a);
        v34Var.a(lif.class, h2f.a);
        v34Var.a(bkf.class, q5f.a);
        v34Var.a(zif.class, r2f.a);
        v34Var.a(wif.class, l2f.a);
        v34Var.a(yjf.class, j5f.a);
        v34Var.a(f0e.class, mae.a);
        v34Var.a(vzd.class, tae.a);
        v34Var.a(zjf.class, m5f.a);
        v34Var.a(y9f.class, nie.a);
    }

    public final java.lang.Object B(defpackage.oj4 r8, defpackage.jx2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmf.B(oj4, jx2):java.lang.Object");
    }

    @Override
    public final boolean E0() {
        byte b2 = this.a;
        return false;
    }

    public final java.lang.Object O(java.util.List r6, defpackage.a83 r7, defpackage.jx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pmf.O(java.util.List, a83, jx2):java.lang.Object");
    }

    @Override
    public final void O0(vq0 vq0Var) {
        byte b2 = this.a;
        vq0Var.run();
    }

    @Override
    public final void R() {
        byte b2 = this.a;
    }

    @Override
    public final void V() {
        byte b2 = this.a;
    }

    @Override
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 3:
                return new j06((qde) jm2Var.a(qde.class), (z54) jm2Var.a(z54.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void c(String str) {
        if (g11.a) {
            yc4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final l64 d() {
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
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final ls4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo24get() {
        return iub.a;
    }

    @Override
    public final byte[] h() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final void i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void i0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j(ip4 ip4Var) {
        return false;
    }

    @Override
    public final byte[] l(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n(Object obj, gbc gbcVar) {
        byte[] bytes = rx5.d.b(yba.Companion.serializer(), (yba) obj).getBytes(mk1.a);
        bytes.getClass();
        gbcVar.a.write(bytes);
    }

    @Override
    public final boolean o() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object q(FileInputStream fileInputStream) {
        try {
            rx5 rx5Var = rx5.d;
            String str = new String(pxd.b(fileInputStream), mk1.a);
            pmf pmfVar = rx5Var.b;
            return (yba) rx5Var.a(yba.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final ihb s(ip4 ip4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final void t(String str, Throwable th) {
        yc4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final k64 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int v() {
        return 1;
    }

    @Override
    public final int y(ip4 ip4Var) {
        return 1;
    }

    @Override
    public final boolean z(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final iie zzb(Class cls) {
        if (p9e.class.isAssignableFrom(cls)) {
            try {
                return (iie) p9e.h(cls.asSubclass(p9e.class)).d(3);
            } catch (Exception e2) {
                wtb.j("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        kr5.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return p9e.class.isAssignableFrom(cls);
    }

    private final void H() {
    }

    private final void J() {
    }

    private final void M() {
    }

    private final void N() {
    }

    @Override
    public final void I() {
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
    public final void w() {
    }

    private final void E(TLRPC.User user) {
    }

    private final void F(TLRPC.User user) {
    }

    private final void K(Object obj) {
    }

    private final void L(Object obj) {
    }

    @Override
    public final void a(xic xicVar) {
    }

    @Override
    public final void k(byte[] bArr) {
    }

    @Override
    public final void m(t05 t05Var) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void x(byte[] bArr, ki8 ki8Var) {
    }

    private final void P(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void C(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
