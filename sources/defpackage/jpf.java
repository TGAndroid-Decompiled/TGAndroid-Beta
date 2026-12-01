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
public final class jpf implements pda, wr2, tie, n30, fy2, k74, l19, d22, ez8, sjb, hlc {
    public static jpf b;
    public final byte a;
    public static final jpf c = new jpf((byte) 1);
    public static final jpf d = new jpf((byte) 2);
    public static final iea e = new iea(null, null, null, null, null);
    public static final jpf f = new jpf((byte) 3);
    public static final jpf h = new jpf((byte) 4);
    public static final jpf n = new jpf((byte) 5);
    public static final jpf r = new jpf((byte) 6);
    public static final jpf s = new jpf((byte) 7);
    public static final jpf w = new jpf((byte) 8);
    public static final jpf x = new jpf((byte) 9);
    public static final jpf y = new jpf((byte) 10);
    public static final jpf E = new jpf((byte) 11);
    public static final jpf F = new jpf((byte) 12);

    public jpf(byte b2) {
        this.a = b2;
    }

    public static bb6 I(ce9 ce9Var) {
        nr5 listIterator = ce9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((jw6) listIterator.next()).b == null) {
                return ete.b(new UnsupportedOperationException());
            }
        }
        return ete.c(ce9Var);
    }

    public static synchronized void T() {
        synchronized (jpf.class) {
            if (b == null) {
                b = new jpf((byte) 0);
            }
        }
    }

    public final void A(v44 v44Var) {
        v44Var.a(zff.class, xqe.a);
        v44Var.a(inf.class, n8f.a);
        v44Var.a(cgf.class, are.a);
        v44Var.a(jgf.class, mre.a);
        v44Var.a(egf.class, gre.a);
        v44Var.a(hgf.class, qre.a);
        v44Var.a(dcf.class, sje.a);
        v44Var.a(acf.class, nje.a);
        v44Var.a(ief.class, voe.a);
        v44Var.a(gmf.class, f6f.a);
        v44Var.a(ybf.class, hje.a);
        v44Var.a(wbf.class, cje.a);
        v44Var.a(tif.class, tye.a);
        v44Var.a(mof.class, lne.a);
        v44Var.a(ydf.class, xne.a);
        v44Var.a(qdf.class, fne.a);
        v44Var.a(uif.class, yye.a);
        v44Var.a(dmf.class, r5f.a);
        v44Var.a(emf.class, w5f.a);
        v44Var.a(bmf.class, o5f.a);
        v44Var.a(sgf.class, dte.a);
        v44Var.a(kof.class, dfe.a);
        v44Var.a(tgf.class, hte.a);
        v44Var.a(hjf.class, m0f.a);
        v44Var.a(wjf.class, w0f.a);
        v44Var.a(kjf.class, t0f.a);
        v44Var.a(jjf.class, q0f.a);
        v44Var.a(jkf.class, w2f.a);
        v44Var.a(lkf.class, b3f.a);
        v44Var.a(okf.class, i3f.a);
        v44Var.a(mkf.class, d3f.a);
        v44Var.a(rgf.class, zse.a);
        v44Var.a(pkf.class, o3f.a);
        v44Var.a(rkf.class, q3f.a);
        v44Var.a(skf.class, u3f.a);
        v44Var.a(ukf.class, z3f.a);
        v44Var.a(alf.class, l4f.a);
        v44Var.a(ykf.class, p4f.a);
        v44Var.a(ikf.class, v1f.a);
        v44Var.a(qef.class, upe.a);
        v44Var.a(fkf.class, f2f.a);
        v44Var.a(dkf.class, z1f.a);
        v44Var.a(gkf.class, s2f.a);
        v44Var.a(fmf.class, a6f.a);
        v44Var.a(rnf.class, i9f.a);
        v44Var.a(xkd.class, uge.a);
        v44Var.a(qaf.class, wfe.a);
        v44Var.a(baf.class, ofe.a);
        v44Var.a(uaf.class, bge.a);
        v44Var.a(bbf.class, hhe.a);
        v44Var.a(xaf.class, bhe.a);
        v44Var.a(dbf.class, nhe.a);
        v44Var.a(gbf.class, the.a);
        v44Var.a(ibf.class, yhe.a);
        v44Var.a(kbf.class, fie.a);
        v44Var.a(mbf.class, jie.a);
        v44Var.a(g4e.class, hee.a);
        v44Var.a(t4e.class, tee.a);
        v44Var.a(m4e.class, oee.a);
        v44Var.a(mef.class, kpe.a);
        v44Var.a(fcf.class, yje.a);
        v44Var.a(vud.class, c5e.a);
        v44Var.a(pud.class, h5e.a);
        v44Var.a(ldf.class, hme.a);
        v44Var.a(evd.class, n5e.a);
        v44Var.a(avd.class, s5e.a);
        v44Var.a(eyd.class, s7e.a);
        v44Var.a(gxd.class, v7e.a);
        v44Var.a(pvd.class, w5e.a);
        v44Var.a(jvd.class, b6e.a);
        v44Var.a(hzd.class, w8e.a);
        v44Var.a(ezd.class, l9e.a);
        v44Var.a(e0e.class, hae.a);
        v44Var.a(xzd.class, mae.a);
        v44Var.a(a4e.class, vde.a);
        v44Var.a(h3e.class, bee.a);
        v44Var.a(q0e.class, sae.a);
        v44Var.a(k0e.class, yae.a);
        v44Var.a(b1e.class, dbe.a);
        v44Var.a(u0e.class, kce.a);
        v44Var.a(cof.class, o6f.a);
        v44Var.a(tnf.class, dke.a);
        v44Var.a(ynf.class, tse.a);
        v44Var.a(xnf.class, mse.a);
        v44Var.a(vnf.class, pne.a);
        v44Var.a(bof.class, m6f.a);
        v44Var.a(znf.class, k6f.a);
        v44Var.a(dof.class, z6f.a);
        v44Var.a(wnf.class, bpe.a);
        v44Var.a(jof.class, p9f.a);
        v44Var.a(hof.class, t9f.a);
        v44Var.a(fof.class, l9f.a);
        v44Var.a(imf.class, e7f.a);
        v44Var.a(kef.class, gpe.a);
        v44Var.a(sef.class, zpe.a);
        v44Var.a(aaf.class, ife.a);
        v44Var.a(zdf.class, coe.a);
        v44Var.a(oef.class, ope.a);
        v44Var.a(ndf.class, yme.a);
        v44Var.a(jcf.class, qke.a);
        v44Var.a(lcf.class, wke.a);
        v44Var.a(fbe.class, lke.a);
        v44Var.a(ocf.class, cle.a);
        v44Var.a(ogf.class, jse.a);
        v44Var.a(mgf.class, ure.a);
        v44Var.a(jud.class, y4e.a);
        v44Var.a(mnf.class, x8f.a);
        v44Var.a(pnf.class, d9f.a);
        v44Var.a(nnf.class, a9f.a);
        v44Var.a(x9f.class, yee.a);
        v44Var.a(ubf.class, yie.a);
        v44Var.a(rbf.class, sie.a);
        v44Var.a(pbf.class, nie.a);
        v44Var.a(oif.class, dye.a);
        v44Var.a(rif.class, nye.a);
        v44Var.a(qif.class, jye.a);
        v44Var.a(bxd.class, h7e.a);
        v44Var.a(vwd.class, o7e.a);
        v44Var.a(wif.class, bze.a);
        v44Var.a(ajf.class, rze.a);
        v44Var.a(xif.class, hze.a);
        v44Var.a(zif.class, nze.a);
        v44Var.a(oyd.class, a8e.a);
        v44Var.a(kyd.class, g8e.a);
        v44Var.a(omf.class, w7f.a);
        v44Var.a(nmf.class, t7f.a);
        v44Var.a(jnf.class, q8f.a);
        v44Var.a(knf.class, u8f.a);
        v44Var.a(xjf.class, d1f.a);
        v44Var.a(ckf.class, r1f.a);
        v44Var.a(zjf.class, h1f.a);
        v44Var.a(akf.class, l1f.a);
        v44Var.a(cef.class, poe.a);
        v44Var.a(qzd.class, s9e.a);
        v44Var.a(lzd.class, y9e.a);
        v44Var.a(jbf.class, joe.a);
        v44Var.a(sdf.class, tne.a);
        v44Var.a(cjf.class, wze.a);
        v44Var.a(gjf.class, h0f.a);
        v44Var.a(ejf.class, d0f.a);
        v44Var.a(azd.class, j8e.a);
        v44Var.a(wyd.class, q8e.a);
        v44Var.a(zhf.class, xve.a);
        v44Var.a(bif.class, bwe.a);
        v44Var.a(cif.class, fwe.a);
        v44Var.a(u9.class, p6e.a);
        v44Var.a(cwd.class, u6e.a);
        v44Var.a(khf.class, ive.a);
        v44Var.a(lhf.class, nve.a);
        v44Var.a(yhf.class, tve.a);
        v44Var.a(xvd.class, f6e.a);
        v44Var.a(svd.class, k6e.a);
        v44Var.a(eif.class, kwe.a);
        v44Var.a(fif.class, mwe.a);
        v44Var.a(hif.class, qwe.a);
        v44Var.a(iif.class, twe.a);
        v44Var.a(qwd.class, y6e.a);
        v44Var.a(lwd.class, d7e.a);
        v44Var.a(kmf.class, k7f.a);
        v44Var.a(jmf.class, m7f.a);
        v44Var.a(uef.class, eqe.a);
        v44Var.a(zef.class, oqe.a);
        v44Var.a(wef.class, jqe.a);
        v44Var.a(bff.class, sqe.a);
        v44Var.a(blf.class, t4f.a);
        v44Var.a(dlf.class, y4f.a);
        v44Var.a(z1e.class, ade.a);
        v44Var.a(s1e.class, ede.a);
        v44Var.a(pmf.class, a8f.a);
        v44Var.a(vkf.class, c4f.a);
        v44Var.a(xkf.class, h4f.a);
        v44Var.a(m1e.class, pce.a);
        v44Var.a(f1e.class, tce.a);
        v44Var.a(lmf.class, p7f.a);
        v44Var.a(ihf.class, rte.a);
        v44Var.a(hhf.class, dve.a);
        v44Var.a(chf.class, rue.a);
        v44Var.a(bhf.class, lue.a);
        v44Var.a(ehf.class, uue.a);
        v44Var.a(fhf.class, zue.a);
        v44Var.a(ahf.class, hue.a);
        v44Var.a(vgf.class, mte.a);
        v44Var.a(ygf.class, due.a);
        v44Var.a(xgf.class, yte.a);
        v44Var.a(lif.class, vxe.a);
        v44Var.a(xcf.class, wle.a);
        v44Var.a(kif.class, nxe.a);
        v44Var.a(nif.class, yxe.a);
        v44Var.a(ucf.class, sle.a);
        v44Var.a(adf.class, bme.a);
        v44Var.a(hmf.class, b7f.a);
        v44Var.a(flf.class, c5f.a);
        v44Var.a(vmf.class, k8f.a);
        v44Var.a(tlf.class, l5f.a);
        v44Var.a(qlf.class, f5f.a);
        v44Var.a(smf.class, d8f.a);
        v44Var.a(a3e.class, ide.a);
        v44Var.a(q2e.class, pde.a);
        v44Var.a(tmf.class, g8f.a);
        v44Var.a(scf.class, ile.a);
    }

    @Override
    public final int B(kq4 kq4Var) {
        return 1;
    }

    @Override
    public final boolean B0() {
        byte b2 = this.a;
        return false;
    }

    public final java.lang.Object C(defpackage.rk4 r8, defpackage.ey2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpf.C(rk4, ey2):java.lang.Object");
    }

    @Override
    public final void L() {
        byte b2 = this.a;
    }

    public final java.lang.Object Q(java.util.List r6, defpackage.x83 r7, defpackage.ey2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpf.Q(java.util.List, x83, ey2):java.lang.Object");
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 3:
                return new k26((nge) dn2Var.a(nge.class), (x64) dn2Var.a(x64.class));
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
            ae4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final j74 d() {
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
    public final nt4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo15get() {
        return uwb.a;
    }

    @Override
    public final byte[] h() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final boolean i(kq4 kq4Var) {
        return false;
    }

    @Override
    public final void j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void k(Object obj, sdc sdcVar) {
        byte[] bytes = sz5.d.b(iea.Companion.serializer(), (iea) obj).getBytes(yk1.a);
        bytes.getClass();
        sdcVar.a.write(bytes);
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
            sz5 sz5Var = sz5.d;
            String str = new String(t0e.b(fileInputStream), yk1.a);
            jpf jpfVar = sz5Var.b;
            return (iea) sz5Var.a(iea.Companion.serializer(), str);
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
        ae4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final i74 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final ujb v(kq4 kq4Var) {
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
    public final dle zzb(Class cls) {
        if (lce.class.isAssignableFrom(cls)) {
            try {
                return (dle) lce.h(cls.asSubclass(lce.class)).d(3);
            } catch (Exception e2) {
                kic.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        ue6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return lce.class.isAssignableFrom(cls);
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
    public final void a(klc klcVar) {
    }

    @Override
    public final void l(byte[] bArr) {
    }

    @Override
    public final void m(red redVar) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void y(byte[] bArr, wk8 wk8Var) {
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
