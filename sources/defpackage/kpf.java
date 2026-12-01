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
public final class kpf implements qda, wr2, uie, n30, fy2, j74, m19, d22, fz8, tjb, klc {
    public static kpf b;
    public final byte a;
    public static final kpf c = new kpf((byte) 1);
    public static final kpf d = new kpf((byte) 2);
    public static final jea e = new jea(null, null, null, null, null);
    public static final kpf f = new kpf((byte) 3);
    public static final kpf h = new kpf((byte) 4);
    public static final kpf n = new kpf((byte) 5);
    public static final kpf r = new kpf((byte) 6);
    public static final kpf s = new kpf((byte) 7);
    public static final kpf w = new kpf((byte) 8);
    public static final kpf x = new kpf((byte) 9);
    public static final kpf y = new kpf((byte) 10);
    public static final kpf E = new kpf((byte) 11);
    public static final kpf F = new kpf((byte) 12);

    public kpf(byte b2) {
        this.a = b2;
    }

    public static bb6 I(de9 de9Var) {
        mr5 listIterator = de9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((iw6) listIterator.next()).b == null) {
                return fte.b(new UnsupportedOperationException());
            }
        }
        return fte.c(de9Var);
    }

    public static synchronized void T() {
        synchronized (kpf.class) {
            if (b == null) {
                b = new kpf((byte) 0);
            }
        }
    }

    public final void A(u44 u44Var) {
        u44Var.a(agf.class, yqe.a);
        u44Var.a(jnf.class, o8f.a);
        u44Var.a(dgf.class, bre.a);
        u44Var.a(kgf.class, nre.a);
        u44Var.a(fgf.class, hre.a);
        u44Var.a(igf.class, rre.a);
        u44Var.a(ecf.class, tje.a);
        u44Var.a(bcf.class, oje.a);
        u44Var.a(jef.class, woe.a);
        u44Var.a(hmf.class, g6f.a);
        u44Var.a(zbf.class, ije.a);
        u44Var.a(xbf.class, dje.a);
        u44Var.a(uif.class, uye.a);
        u44Var.a(nof.class, mne.a);
        u44Var.a(zdf.class, yne.a);
        u44Var.a(rdf.class, gne.a);
        u44Var.a(vif.class, zye.a);
        u44Var.a(emf.class, s5f.a);
        u44Var.a(fmf.class, x5f.a);
        u44Var.a(cmf.class, p5f.a);
        u44Var.a(tgf.class, ete.a);
        u44Var.a(lof.class, efe.a);
        u44Var.a(ugf.class, ite.a);
        u44Var.a(ijf.class, n0f.a);
        u44Var.a(xjf.class, x0f.a);
        u44Var.a(ljf.class, u0f.a);
        u44Var.a(kjf.class, r0f.a);
        u44Var.a(kkf.class, x2f.a);
        u44Var.a(mkf.class, c3f.a);
        u44Var.a(pkf.class, j3f.a);
        u44Var.a(nkf.class, e3f.a);
        u44Var.a(sgf.class, ate.a);
        u44Var.a(qkf.class, p3f.a);
        u44Var.a(skf.class, r3f.a);
        u44Var.a(tkf.class, v3f.a);
        u44Var.a(vkf.class, a4f.a);
        u44Var.a(blf.class, m4f.a);
        u44Var.a(zkf.class, q4f.a);
        u44Var.a(jkf.class, w1f.a);
        u44Var.a(ref.class, vpe.a);
        u44Var.a(gkf.class, g2f.a);
        u44Var.a(ekf.class, a2f.a);
        u44Var.a(hkf.class, t2f.a);
        u44Var.a(gmf.class, b6f.a);
        u44Var.a(snf.class, j9f.a);
        u44Var.a(ykd.class, vge.a);
        u44Var.a(raf.class, xfe.a);
        u44Var.a(caf.class, pfe.a);
        u44Var.a(vaf.class, cge.a);
        u44Var.a(cbf.class, ihe.a);
        u44Var.a(yaf.class, che.a);
        u44Var.a(ebf.class, ohe.a);
        u44Var.a(hbf.class, uhe.a);
        u44Var.a(jbf.class, zhe.a);
        u44Var.a(lbf.class, gie.a);
        u44Var.a(nbf.class, kie.a);
        u44Var.a(h4e.class, iee.a);
        u44Var.a(u4e.class, uee.a);
        u44Var.a(n4e.class, pee.a);
        u44Var.a(nef.class, lpe.a);
        u44Var.a(gcf.class, zje.a);
        u44Var.a(wud.class, d5e.a);
        u44Var.a(qud.class, i5e.a);
        u44Var.a(mdf.class, ime.a);
        u44Var.a(fvd.class, o5e.a);
        u44Var.a(bvd.class, t5e.a);
        u44Var.a(fyd.class, t7e.a);
        u44Var.a(hxd.class, w7e.a);
        u44Var.a(qvd.class, x5e.a);
        u44Var.a(kvd.class, c6e.a);
        u44Var.a(izd.class, x8e.a);
        u44Var.a(fzd.class, m9e.a);
        u44Var.a(f0e.class, iae.a);
        u44Var.a(yzd.class, nae.a);
        u44Var.a(b4e.class, wde.a);
        u44Var.a(i3e.class, cee.a);
        u44Var.a(r0e.class, tae.a);
        u44Var.a(l0e.class, zae.a);
        u44Var.a(c1e.class, ebe.a);
        u44Var.a(v0e.class, lce.a);
        u44Var.a(dof.class, p6f.a);
        u44Var.a(unf.class, eke.a);
        u44Var.a(znf.class, use.a);
        u44Var.a(ynf.class, nse.a);
        u44Var.a(wnf.class, qne.a);
        u44Var.a(cof.class, n6f.a);
        u44Var.a(aof.class, l6f.a);
        u44Var.a(eof.class, a7f.a);
        u44Var.a(xnf.class, cpe.a);
        u44Var.a(kof.class, q9f.a);
        u44Var.a(iof.class, u9f.a);
        u44Var.a(gof.class, m9f.a);
        u44Var.a(jmf.class, f7f.a);
        u44Var.a(lef.class, hpe.a);
        u44Var.a(tef.class, aqe.a);
        u44Var.a(baf.class, jfe.a);
        u44Var.a(aef.class, doe.a);
        u44Var.a(pef.class, ppe.a);
        u44Var.a(odf.class, zme.a);
        u44Var.a(kcf.class, rke.a);
        u44Var.a(mcf.class, xke.a);
        u44Var.a(gbe.class, mke.a);
        u44Var.a(pcf.class, dle.a);
        u44Var.a(pgf.class, kse.a);
        u44Var.a(ngf.class, vre.a);
        u44Var.a(kud.class, z4e.a);
        u44Var.a(nnf.class, y8f.a);
        u44Var.a(qnf.class, e9f.a);
        u44Var.a(onf.class, b9f.a);
        u44Var.a(y9f.class, zee.a);
        u44Var.a(vbf.class, zie.a);
        u44Var.a(sbf.class, tie.a);
        u44Var.a(qbf.class, oie.a);
        u44Var.a(pif.class, eye.a);
        u44Var.a(sif.class, oye.a);
        u44Var.a(rif.class, kye.a);
        u44Var.a(cxd.class, i7e.a);
        u44Var.a(wwd.class, p7e.a);
        u44Var.a(xif.class, cze.a);
        u44Var.a(bjf.class, sze.a);
        u44Var.a(yif.class, ize.a);
        u44Var.a(ajf.class, oze.a);
        u44Var.a(pyd.class, b8e.a);
        u44Var.a(lyd.class, h8e.a);
        u44Var.a(pmf.class, x7f.a);
        u44Var.a(omf.class, u7f.a);
        u44Var.a(knf.class, r8f.a);
        u44Var.a(lnf.class, v8f.a);
        u44Var.a(yjf.class, e1f.a);
        u44Var.a(dkf.class, s1f.a);
        u44Var.a(akf.class, i1f.a);
        u44Var.a(bkf.class, m1f.a);
        u44Var.a(def.class, qoe.a);
        u44Var.a(rzd.class, t9e.a);
        u44Var.a(mzd.class, z9e.a);
        u44Var.a(kbf.class, koe.a);
        u44Var.a(tdf.class, une.a);
        u44Var.a(djf.class, xze.a);
        u44Var.a(hjf.class, i0f.a);
        u44Var.a(fjf.class, e0f.a);
        u44Var.a(bzd.class, k8e.a);
        u44Var.a(xyd.class, r8e.a);
        u44Var.a(aif.class, yve.a);
        u44Var.a(cif.class, cwe.a);
        u44Var.a(dif.class, gwe.a);
        u44Var.a(u9.class, q6e.a);
        u44Var.a(dwd.class, v6e.a);
        u44Var.a(lhf.class, jve.a);
        u44Var.a(mhf.class, ove.a);
        u44Var.a(zhf.class, uve.a);
        u44Var.a(yvd.class, g6e.a);
        u44Var.a(tvd.class, l6e.a);
        u44Var.a(fif.class, lwe.a);
        u44Var.a(gif.class, nwe.a);
        u44Var.a(iif.class, rwe.a);
        u44Var.a(jif.class, uwe.a);
        u44Var.a(rwd.class, z6e.a);
        u44Var.a(mwd.class, e7e.a);
        u44Var.a(lmf.class, l7f.a);
        u44Var.a(kmf.class, n7f.a);
        u44Var.a(vef.class, fqe.a);
        u44Var.a(aff.class, pqe.a);
        u44Var.a(xef.class, kqe.a);
        u44Var.a(cff.class, tqe.a);
        u44Var.a(clf.class, u4f.a);
        u44Var.a(elf.class, z4f.a);
        u44Var.a(a2e.class, bde.a);
        u44Var.a(t1e.class, fde.a);
        u44Var.a(qmf.class, b8f.a);
        u44Var.a(wkf.class, d4f.a);
        u44Var.a(ykf.class, i4f.a);
        u44Var.a(n1e.class, qce.a);
        u44Var.a(g1e.class, uce.a);
        u44Var.a(mmf.class, q7f.a);
        u44Var.a(jhf.class, ste.a);
        u44Var.a(ihf.class, eve.a);
        u44Var.a(dhf.class, sue.a);
        u44Var.a(chf.class, mue.a);
        u44Var.a(fhf.class, vue.a);
        u44Var.a(ghf.class, ave.a);
        u44Var.a(bhf.class, iue.a);
        u44Var.a(wgf.class, nte.a);
        u44Var.a(zgf.class, eue.a);
        u44Var.a(ygf.class, zte.a);
        u44Var.a(mif.class, wxe.a);
        u44Var.a(ycf.class, xle.a);
        u44Var.a(lif.class, oxe.a);
        u44Var.a(oif.class, zxe.a);
        u44Var.a(vcf.class, tle.a);
        u44Var.a(bdf.class, cme.a);
        u44Var.a(imf.class, c7f.a);
        u44Var.a(glf.class, d5f.a);
        u44Var.a(wmf.class, l8f.a);
        u44Var.a(ulf.class, m5f.a);
        u44Var.a(rlf.class, g5f.a);
        u44Var.a(tmf.class, e8f.a);
        u44Var.a(b3e.class, jde.a);
        u44Var.a(r2e.class, qde.a);
        u44Var.a(umf.class, h8f.a);
        u44Var.a(tcf.class, jle.a);
    }

    @Override
    public final int B(jq4 jq4Var) {
        return 1;
    }

    @Override
    public final boolean B0() {
        byte b2 = this.a;
        return false;
    }

    public final java.lang.Object C(defpackage.rk4 r8, defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpf.C(rk4, ey2):java.lang.Object");
    }

    @Override
    public final void L() {
        byte b2 = this.a;
    }

    public final java.lang.Object Q(java.util.List r6, defpackage.x83 r7, defpackage.ey2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kpf.Q(java.util.List, x83, ey2):java.lang.Object");
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 3:
                return new j26((oge) dn2Var.a(oge.class), (w64) dn2Var.a(w64.class));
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
        if (r11.a) {
            zd4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final i74 d() {
        throw new IllegalStateException();
    }

    @Override
    public final Object e() {
        return e;
    }

    @Override
    public final void f0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final mt4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo14get() {
        return wwb.a;
    }

    @Override
    public final byte[] h() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final boolean i(jq4 jq4Var) {
        return false;
    }

    @Override
    public final void j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void k(Object obj, udc udcVar) {
        byte[] bytes = rz5.d.b(jea.Companion.serializer(), (jea) obj).getBytes(yk1.a);
        bytes.getClass();
        udcVar.a.write(bytes);
    }

    @Override
    public final byte[] n(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final Object o(FileInputStream fileInputStream) {
        try {
            rz5 rz5Var = rz5.d;
            String str = new String(u0e.b(fileInputStream), yk1.a);
            kpf kpfVar = rz5Var.b;
            return (jea) rz5Var.a(jea.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void p(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override
    public final void q0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final void r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(String str, Throwable th) {
        zd4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final h74 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final vjb v(jq4 jq4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final int w() {
        return 1;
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
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final ele zzb(Class cls) {
        if (mce.class.isAssignableFrom(cls)) {
            try {
                return (ele) mce.h(cls.asSubclass(mce.class)).d(3);
            } catch (Exception e2) {
                nic.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        te6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return mce.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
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
    public final void q() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void t() {
    }

    private final void G(TLRPC.User user) {
    }

    private final void H(TLRPC.User user) {
    }

    private final void M(Object obj) {
    }

    private final void N(Object obj) {
    }

    @Override
    public final void a(nlc nlcVar) {
    }

    @Override
    public final void l(byte[] bArr) {
    }

    @Override
    public final void m(sed sedVar) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void y(byte[] bArr, yk8 yk8Var) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void S(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void F(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
