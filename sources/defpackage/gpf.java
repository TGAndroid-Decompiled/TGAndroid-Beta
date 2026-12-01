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
public final class gpf implements mda, wr2, qie, n30, fy2, j74, i19, d22, bz8, pjb, elc {
    public static gpf b;
    public final byte a;
    public static final gpf c = new gpf((byte) 1);
    public static final gpf d = new gpf((byte) 2);
    public static final fea e = new fea(null, null, null, null, null);
    public static final gpf f = new gpf((byte) 3);
    public static final gpf h = new gpf((byte) 4);
    public static final gpf n = new gpf((byte) 5);
    public static final gpf r = new gpf((byte) 6);
    public static final gpf s = new gpf((byte) 7);
    public static final gpf w = new gpf((byte) 8);
    public static final gpf x = new gpf((byte) 9);
    public static final gpf y = new gpf((byte) 10);
    public static final gpf E = new gpf((byte) 11);
    public static final gpf F = new gpf((byte) 12);

    public gpf(byte b2) {
        this.a = b2;
    }

    public static bb6 I(zd9 zd9Var) {
        mr5 listIterator = zd9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((iw6) listIterator.next()).b == null) {
                return bte.b(new UnsupportedOperationException());
            }
        }
        return bte.c(zd9Var);
    }

    public static synchronized void T() {
        synchronized (gpf.class) {
            if (b == null) {
                b = new gpf((byte) 0);
            }
        }
    }

    public final void A(u44 u44Var) {
        u44Var.a(wff.class, uqe.a);
        u44Var.a(fnf.class, k8f.a);
        u44Var.a(zff.class, xqe.a);
        u44Var.a(ggf.class, jre.a);
        u44Var.a(bgf.class, dre.a);
        u44Var.a(egf.class, nre.a);
        u44Var.a(acf.class, pje.a);
        u44Var.a(xbf.class, kje.a);
        u44Var.a(fef.class, soe.a);
        u44Var.a(dmf.class, c6f.a);
        u44Var.a(vbf.class, eje.a);
        u44Var.a(tbf.class, zie.a);
        u44Var.a(qif.class, qye.a);
        u44Var.a(jof.class, ine.a);
        u44Var.a(vdf.class, une.a);
        u44Var.a(ndf.class, cne.a);
        u44Var.a(rif.class, vye.a);
        u44Var.a(amf.class, o5f.a);
        u44Var.a(bmf.class, t5f.a);
        u44Var.a(ylf.class, l5f.a);
        u44Var.a(pgf.class, ate.a);
        u44Var.a(hof.class, afe.a);
        u44Var.a(qgf.class, ete.a);
        u44Var.a(ejf.class, j0f.a);
        u44Var.a(tjf.class, t0f.a);
        u44Var.a(hjf.class, q0f.a);
        u44Var.a(gjf.class, n0f.a);
        u44Var.a(gkf.class, t2f.a);
        u44Var.a(ikf.class, y2f.a);
        u44Var.a(lkf.class, f3f.a);
        u44Var.a(jkf.class, a3f.a);
        u44Var.a(ogf.class, wse.a);
        u44Var.a(mkf.class, l3f.a);
        u44Var.a(okf.class, n3f.a);
        u44Var.a(pkf.class, r3f.a);
        u44Var.a(rkf.class, w3f.a);
        u44Var.a(xkf.class, i4f.a);
        u44Var.a(vkf.class, m4f.a);
        u44Var.a(fkf.class, s1f.a);
        u44Var.a(nef.class, rpe.a);
        u44Var.a(ckf.class, c2f.a);
        u44Var.a(akf.class, w1f.a);
        u44Var.a(dkf.class, p2f.a);
        u44Var.a(cmf.class, x5f.a);
        u44Var.a(onf.class, f9f.a);
        u44Var.a(ukd.class, rge.a);
        u44Var.a(naf.class, tfe.a);
        u44Var.a(y9f.class, lfe.a);
        u44Var.a(raf.class, yfe.a);
        u44Var.a(yaf.class, ehe.a);
        u44Var.a(uaf.class, yge.a);
        u44Var.a(abf.class, khe.a);
        u44Var.a(dbf.class, qhe.a);
        u44Var.a(fbf.class, vhe.a);
        u44Var.a(hbf.class, cie.a);
        u44Var.a(jbf.class, gie.a);
        u44Var.a(d4e.class, eee.a);
        u44Var.a(q4e.class, qee.a);
        u44Var.a(j4e.class, lee.a);
        u44Var.a(jef.class, hpe.a);
        u44Var.a(ccf.class, vje.a);
        u44Var.a(sud.class, z4e.a);
        u44Var.a(mud.class, e5e.a);
        u44Var.a(idf.class, eme.a);
        u44Var.a(bvd.class, k5e.a);
        u44Var.a(xud.class, p5e.a);
        u44Var.a(byd.class, p7e.a);
        u44Var.a(dxd.class, s7e.a);
        u44Var.a(mvd.class, t5e.a);
        u44Var.a(gvd.class, y5e.a);
        u44Var.a(ezd.class, t8e.a);
        u44Var.a(bzd.class, i9e.a);
        u44Var.a(b0e.class, eae.a);
        u44Var.a(uzd.class, jae.a);
        u44Var.a(x3e.class, sde.a);
        u44Var.a(e3e.class, yde.a);
        u44Var.a(n0e.class, pae.a);
        u44Var.a(h0e.class, vae.a);
        u44Var.a(y0e.class, abe.a);
        u44Var.a(r0e.class, hce.a);
        u44Var.a(znf.class, l6f.a);
        u44Var.a(qnf.class, ake.a);
        u44Var.a(vnf.class, qse.a);
        u44Var.a(unf.class, jse.a);
        u44Var.a(snf.class, mne.a);
        u44Var.a(ynf.class, j6f.a);
        u44Var.a(wnf.class, h6f.a);
        u44Var.a(aof.class, w6f.a);
        u44Var.a(tnf.class, yoe.a);
        u44Var.a(gof.class, m9f.a);
        u44Var.a(eof.class, q9f.a);
        u44Var.a(cof.class, i9f.a);
        u44Var.a(fmf.class, b7f.a);
        u44Var.a(hef.class, dpe.a);
        u44Var.a(pef.class, wpe.a);
        u44Var.a(x9f.class, ffe.a);
        u44Var.a(wdf.class, zne.a);
        u44Var.a(lef.class, lpe.a);
        u44Var.a(kdf.class, vme.a);
        u44Var.a(gcf.class, nke.a);
        u44Var.a(icf.class, tke.a);
        u44Var.a(cbe.class, ike.a);
        u44Var.a(lcf.class, zke.a);
        u44Var.a(lgf.class, gse.a);
        u44Var.a(jgf.class, rre.a);
        u44Var.a(gud.class, v4e.a);
        u44Var.a(jnf.class, u8f.a);
        u44Var.a(mnf.class, a9f.a);
        u44Var.a(knf.class, x8f.a);
        u44Var.a(u9f.class, vee.a);
        u44Var.a(rbf.class, vie.a);
        u44Var.a(obf.class, pie.a);
        u44Var.a(mbf.class, kie.a);
        u44Var.a(lif.class, aye.a);
        u44Var.a(oif.class, kye.a);
        u44Var.a(nif.class, gye.a);
        u44Var.a(ywd.class, e7e.a);
        u44Var.a(swd.class, l7e.a);
        u44Var.a(tif.class, yye.a);
        u44Var.a(xif.class, oze.a);
        u44Var.a(uif.class, eze.a);
        u44Var.a(wif.class, kze.a);
        u44Var.a(lyd.class, x7e.a);
        u44Var.a(hyd.class, d8e.a);
        u44Var.a(lmf.class, t7f.a);
        u44Var.a(kmf.class, q7f.a);
        u44Var.a(gnf.class, n8f.a);
        u44Var.a(hnf.class, r8f.a);
        u44Var.a(ujf.class, a1f.a);
        u44Var.a(zjf.class, o1f.a);
        u44Var.a(wjf.class, e1f.a);
        u44Var.a(xjf.class, i1f.a);
        u44Var.a(zdf.class, moe.a);
        u44Var.a(nzd.class, p9e.a);
        u44Var.a(izd.class, v9e.a);
        u44Var.a(gbf.class, goe.a);
        u44Var.a(pdf.class, qne.a);
        u44Var.a(zif.class, tze.a);
        u44Var.a(djf.class, e0f.a);
        u44Var.a(bjf.class, a0f.a);
        u44Var.a(xyd.class, g8e.a);
        u44Var.a(tyd.class, n8e.a);
        u44Var.a(whf.class, uve.a);
        u44Var.a(yhf.class, yve.a);
        u44Var.a(zhf.class, cwe.a);
        u44Var.a(u9.class, m6e.a);
        u44Var.a(zvd.class, r6e.a);
        u44Var.a(hhf.class, fve.a);
        u44Var.a(ihf.class, kve.a);
        u44Var.a(vhf.class, qve.a);
        u44Var.a(uvd.class, c6e.a);
        u44Var.a(pvd.class, h6e.a);
        u44Var.a(bif.class, hwe.a);
        u44Var.a(cif.class, jwe.a);
        u44Var.a(eif.class, nwe.a);
        u44Var.a(fif.class, qwe.a);
        u44Var.a(nwd.class, v6e.a);
        u44Var.a(iwd.class, a7e.a);
        u44Var.a(hmf.class, h7f.a);
        u44Var.a(gmf.class, j7f.a);
        u44Var.a(ref.class, bqe.a);
        u44Var.a(wef.class, lqe.a);
        u44Var.a(tef.class, gqe.a);
        u44Var.a(yef.class, pqe.a);
        u44Var.a(ykf.class, q4f.a);
        u44Var.a(alf.class, v4f.a);
        u44Var.a(w1e.class, xce.a);
        u44Var.a(p1e.class, bde.a);
        u44Var.a(mmf.class, x7f.a);
        u44Var.a(skf.class, z3f.a);
        u44Var.a(ukf.class, e4f.a);
        u44Var.a(j1e.class, mce.a);
        u44Var.a(c1e.class, qce.a);
        u44Var.a(imf.class, m7f.a);
        u44Var.a(fhf.class, ote.a);
        u44Var.a(ehf.class, ave.a);
        u44Var.a(zgf.class, oue.a);
        u44Var.a(ygf.class, iue.a);
        u44Var.a(bhf.class, rue.a);
        u44Var.a(chf.class, wue.a);
        u44Var.a(xgf.class, eue.a);
        u44Var.a(sgf.class, jte.a);
        u44Var.a(vgf.class, aue.a);
        u44Var.a(ugf.class, vte.a);
        u44Var.a(iif.class, sxe.a);
        u44Var.a(ucf.class, tle.a);
        u44Var.a(hif.class, kxe.a);
        u44Var.a(kif.class, vxe.a);
        u44Var.a(rcf.class, ple.a);
        u44Var.a(xcf.class, yle.a);
        u44Var.a(emf.class, y6f.a);
        u44Var.a(clf.class, z4f.a);
        u44Var.a(smf.class, h8f.a);
        u44Var.a(qlf.class, i5f.a);
        u44Var.a(nlf.class, c5f.a);
        u44Var.a(pmf.class, a8f.a);
        u44Var.a(x2e.class, fde.a);
        u44Var.a(n2e.class, mde.a);
        u44Var.a(qmf.class, d8f.a);
        u44Var.a(pcf.class, fle.a);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpf.C(rk4, ey2):java.lang.Object");
    }

    @Override
    public final void L() {
        byte b2 = this.a;
    }

    public final java.lang.Object Q(java.util.List r6, defpackage.x83 r7, defpackage.ey2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpf.Q(java.util.List, x83, ey2):java.lang.Object");
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 3:
                return new j26((kge) dn2Var.a(kge.class), (w64) dn2Var.a(w64.class));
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
        return rwb.a;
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
    public final void k(Object obj, pdc pdcVar) {
        byte[] bytes = rz5.d.b(fea.Companion.serializer(), (fea) obj).getBytes(yk1.a);
        bytes.getClass();
        pdcVar.a.write(bytes);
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
            String str = new String(q0e.b(fileInputStream), yk1.a);
            gpf gpfVar = rz5Var.b;
            return (fea) rz5Var.a(fea.Companion.serializer(), str);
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
    public final rjb v(jq4 jq4Var) {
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
    public final ale zzb(Class cls) {
        if (ice.class.isAssignableFrom(cls)) {
            try {
                return (ale) ice.h(cls.asSubclass(ice.class)).d(3);
            } catch (Exception e2) {
                hic.g("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        te6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return ice.class.isAssignableFrom(cls);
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
    public final void a(hlc hlcVar) {
    }

    @Override
    public final void l(byte[] bArr) {
    }

    @Override
    public final void m(oed oedVar) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void y(byte[] bArr, uk8 uk8Var) {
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
