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
public final class jqf implements fea, ks2, sje, b40, zy2, f84, d29, r22, xz8, mkb, fmc {
    public static jqf b;
    public final byte a;
    public static final jqf c = new jqf((byte) 1);
    public static final jqf d = new jqf((byte) 2);
    public static final yea e = new yea(null, null, null, null, null);
    public static final jqf f = new jqf((byte) 3);
    public static final jqf h = new jqf((byte) 4);
    public static final jqf n = new jqf((byte) 5);
    public static final jqf r = new jqf((byte) 6);
    public static final jqf s = new jqf((byte) 7);
    public static final jqf w = new jqf((byte) 8);
    public static final jqf x = new jqf((byte) 9);
    public static final jqf y = new jqf((byte) 10);
    public static final jqf E = new jqf((byte) 11);
    public static final jqf F = new jqf((byte) 12);

    public jqf(byte b2) {
        this.a = b2;
    }

    public static wb6 I(te9 te9Var) {
        is5 listIterator = te9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((dx6) listIterator.next()).b == null) {
                return due.b(new UnsupportedOperationException());
            }
        }
        return due.c(te9Var);
    }

    public static synchronized void T() {
        synchronized (jqf.class) {
            if (b == null) {
                b = new jqf((byte) 0);
            }
        }
    }

    public final void A(q54 q54Var) {
        q54Var.a(zgf.class, wre.a);
        q54Var.a(iof.class, n9f.a);
        q54Var.a(chf.class, zre.a);
        q54Var.a(jhf.class, lse.a);
        q54Var.a(ehf.class, fse.a);
        q54Var.a(hhf.class, pse.a);
        q54Var.a(ddf.class, rke.a);
        q54Var.a(adf.class, mke.a);
        q54Var.a(iff.class, upe.a);
        q54Var.a(gnf.class, e7f.a);
        q54Var.a(ycf.class, gke.a);
        q54Var.a(wcf.class, bke.a);
        q54Var.a(tjf.class, rze.a);
        q54Var.a(mpf.class, koe.a);
        q54Var.a(yef.class, woe.a);
        q54Var.a(qef.class, eoe.a);
        q54Var.a(ujf.class, wze.a);
        q54Var.a(dnf.class, q6f.a);
        q54Var.a(enf.class, v6f.a);
        q54Var.a(bnf.class, n6f.a);
        q54Var.a(shf.class, cue.a);
        q54Var.a(kpf.class, cge.a);
        q54Var.a(thf.class, gue.a);
        q54Var.a(hkf.class, k1f.a);
        q54Var.a(wkf.class, u1f.a);
        q54Var.a(kkf.class, r1f.a);
        q54Var.a(jkf.class, o1f.a);
        q54Var.a(jlf.class, u3f.a);
        q54Var.a(llf.class, z3f.a);
        q54Var.a(olf.class, g4f.a);
        q54Var.a(mlf.class, b4f.a);
        q54Var.a(rhf.class, yte.a);
        q54Var.a(plf.class, m4f.a);
        q54Var.a(rlf.class, o4f.a);
        q54Var.a(slf.class, s4f.a);
        q54Var.a(ulf.class, x4f.a);
        q54Var.a(amf.class, j5f.a);
        q54Var.a(ylf.class, n5f.a);
        q54Var.a(ilf.class, t2f.a);
        q54Var.a(qff.class, tqe.a);
        q54Var.a(flf.class, d3f.a);
        q54Var.a(dlf.class, x2f.a);
        q54Var.a(glf.class, q3f.a);
        q54Var.a(fnf.class, z6f.a);
        q54Var.a(rof.class, iaf.a);
        q54Var.a(xld.class, the.a);
        q54Var.a(qbf.class, vge.a);
        q54Var.a(bbf.class, nge.a);
        q54Var.a(ubf.class, ahe.a);
        q54Var.a(bcf.class, gie.a);
        q54Var.a(xbf.class, aie.a);
        q54Var.a(dcf.class, mie.a);
        q54Var.a(gcf.class, sie.a);
        q54Var.a(icf.class, xie.a);
        q54Var.a(kcf.class, eje.a);
        q54Var.a(mcf.class, ije.a);
        q54Var.a(f5e.class, gfe.a);
        q54Var.a(s5e.class, sfe.a);
        q54Var.a(l5e.class, nfe.a);
        q54Var.a(mff.class, jqe.a);
        q54Var.a(fdf.class, xke.a);
        q54Var.a(uvd.class, b6e.a);
        q54Var.a(ovd.class, g6e.a);
        q54Var.a(lef.class, gne.a);
        q54Var.a(dwd.class, m6e.a);
        q54Var.a(zvd.class, r6e.a);
        q54Var.a(ezd.class, r8e.a);
        q54Var.a(gyd.class, u8e.a);
        q54Var.a(owd.class, v6e.a);
        q54Var.a(iwd.class, a7e.a);
        q54Var.a(h0e.class, v9e.a);
        q54Var.a(e0e.class, kae.a);
        q54Var.a(e1e.class, gbe.a);
        q54Var.a(x0e.class, lbe.a);
        q54Var.a(z4e.class, uee.a);
        q54Var.a(h4e.class, afe.a);
        q54Var.a(q1e.class, rbe.a);
        q54Var.a(k1e.class, xbe.a);
        q54Var.a(b2e.class, cce.a);
        q54Var.a(u1e.class, jde.a);
        q54Var.a(cpf.class, n7f.a);
        q54Var.a(tof.class, cle.a);
        q54Var.a(yof.class, ste.a);
        q54Var.a(xof.class, lte.a);
        q54Var.a(vof.class, ooe.a);
        q54Var.a(bpf.class, l7f.a);
        q54Var.a(zof.class, j7f.a);
        q54Var.a(dpf.class, y7f.a);
        q54Var.a(wof.class, aqe.a);
        q54Var.a(jpf.class, paf.a);
        q54Var.a(hpf.class, taf.a);
        q54Var.a(fpf.class, laf.a);
        q54Var.a(inf.class, d8f.a);
        q54Var.a(kff.class, fqe.a);
        q54Var.a(sff.class, yqe.a);
        q54Var.a(abf.class, hge.a);
        q54Var.a(zef.class, bpe.a);
        q54Var.a(off.class, nqe.a);
        q54Var.a(nef.class, xne.a);
        q54Var.a(jdf.class, ple.a);
        q54Var.a(ldf.class, vle.a);
        q54Var.a(ece.class, kle.a);
        q54Var.a(odf.class, bme.a);
        q54Var.a(ohf.class, ite.a);
        q54Var.a(mhf.class, tse.a);
        q54Var.a(ivd.class, x5e.a);
        q54Var.a(mof.class, x9f.a);
        q54Var.a(pof.class, daf.a);
        q54Var.a(nof.class, aaf.a);
        q54Var.a(xaf.class, xfe.a);
        q54Var.a(ucf.class, xje.a);
        q54Var.a(rcf.class, rje.a);
        q54Var.a(pcf.class, mje.a);
        q54Var.a(ojf.class, bze.a);
        q54Var.a(rjf.class, lze.a);
        q54Var.a(qjf.class, hze.a);
        q54Var.a(byd.class, g8e.a);
        q54Var.a(vxd.class, n8e.a);
        q54Var.a(wjf.class, zze.a);
        q54Var.a(akf.class, p0f.a);
        q54Var.a(xjf.class, f0f.a);
        q54Var.a(zjf.class, l0f.a);
        q54Var.a(ozd.class, z8e.a);
        q54Var.a(kzd.class, f9e.a);
        q54Var.a(onf.class, w8f.a);
        q54Var.a(nnf.class, t8f.a);
        q54Var.a(jof.class, q9f.a);
        q54Var.a(kof.class, u9f.a);
        q54Var.a(xkf.class, b2f.a);
        q54Var.a(clf.class, p2f.a);
        q54Var.a(zkf.class, f2f.a);
        q54Var.a(alf.class, j2f.a);
        q54Var.a(cff.class, ope.a);
        q54Var.a(q0e.class, rae.a);
        q54Var.a(l0e.class, xae.a);
        q54Var.a(jcf.class, ipe.a);
        q54Var.a(sef.class, soe.a);
        q54Var.a(ckf.class, u0f.a);
        q54Var.a(gkf.class, f1f.a);
        q54Var.a(ekf.class, b1f.a);
        q54Var.a(a0e.class, i9e.a);
        q54Var.a(wzd.class, p9e.a);
        q54Var.a(zif.class, vwe.a);
        q54Var.a(bjf.class, zwe.a);
        q54Var.a(cjf.class, dxe.a);
        q54Var.a(v9.class, o7e.a);
        q54Var.a(bxd.class, t7e.a);
        q54Var.a(kif.class, gwe.a);
        q54Var.a(lif.class, lwe.a);
        q54Var.a(yif.class, rwe.a);
        q54Var.a(wwd.class, e7e.a);
        q54Var.a(rwd.class, j7e.a);
        q54Var.a(ejf.class, ixe.a);
        q54Var.a(fjf.class, kxe.a);
        q54Var.a(hjf.class, oxe.a);
        q54Var.a(ijf.class, rxe.a);
        q54Var.a(qxd.class, x7e.a);
        q54Var.a(lxd.class, c8e.a);
        q54Var.a(knf.class, j8f.a);
        q54Var.a(jnf.class, m8f.a);
        q54Var.a(uff.class, dre.a);
        q54Var.a(zff.class, nre.a);
        q54Var.a(wff.class, ire.a);
        q54Var.a(bgf.class, rre.a);
        q54Var.a(bmf.class, r5f.a);
        q54Var.a(dmf.class, x5f.a);
        q54Var.a(z2e.class, zde.a);
        q54Var.a(s2e.class, dee.a);
        q54Var.a(pnf.class, a9f.a);
        q54Var.a(vlf.class, a5f.a);
        q54Var.a(xlf.class, f5f.a);
        q54Var.a(m2e.class, ode.a);
        q54Var.a(f2e.class, sde.a);
        q54Var.a(lnf.class, p8f.a);
        q54Var.a(iif.class, que.a);
        q54Var.a(hif.class, bwe.a);
        q54Var.a(cif.class, pve.a);
        q54Var.a(bif.class, jve.a);
        q54Var.a(eif.class, sve.a);
        q54Var.a(fif.class, xve.a);
        q54Var.a(aif.class, fve.a);
        q54Var.a(vhf.class, lue.a);
        q54Var.a(yhf.class, bve.a);
        q54Var.a(xhf.class, wue.a);
        q54Var.a(ljf.class, tye.a);
        q54Var.a(xdf.class, vme.a);
        q54Var.a(kjf.class, lye.a);
        q54Var.a(njf.class, wye.a);
        q54Var.a(udf.class, rme.a);
        q54Var.a(aef.class, ane.a);
        q54Var.a(hnf.class, a8f.a);
        q54Var.a(fmf.class, b6f.a);
        q54Var.a(vnf.class, k9f.a);
        q54Var.a(tmf.class, k6f.a);
        q54Var.a(qmf.class, e6f.a);
        q54Var.a(snf.class, d9f.a);
        q54Var.a(a4e.class, hee.a);
        q54Var.a(q3e.class, oee.a);
        q54Var.a(tnf.class, g9f.a);
        q54Var.a(sdf.class, hme.a);
    }

    @Override
    public final int B(er4 er4Var) {
        return 1;
    }

    public final java.lang.Object C(defpackage.ll4 r8, defpackage.yy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqf.C(ll4, yy2):java.lang.Object");
    }

    public final java.lang.Object P(java.util.List r6, defpackage.r93 r7, defpackage.yy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqf.P(java.util.List, r93, yy2):java.lang.Object");
    }

    @Override
    public final void R() {
        byte b2 = this.a;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 3:
                return new f36((lhe) sn2Var.b(lhe.class), (s74) sn2Var.b(s74.class));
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
        if (e21.a) {
            ve4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final e84 d() {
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
    public final hu4 f(byte[] bArr) {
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
        return oxb.a;
    }

    @Override
    public final void h(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean k(er4 er4Var) {
        return false;
    }

    @Override
    public final void m(Object obj, pec pecVar) {
        byte[] bytes = n06.d.b(yea.Companion.serializer(), (yea) obj).getBytes(ml1.a);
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
            n06 n06Var = n06.d;
            String str = new String(t1e.b(fileInputStream), ml1.a);
            jqf jqfVar = n06Var.b;
            return (yea) n06Var.a(yea.Companion.serializer(), str);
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
    public final d84 t(byte[] bArr, List list, int i, HashMap hashMap) {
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
    public final okb w(er4 er4Var) {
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
    public final cme zzb(Class cls) {
        if (kde.class.isAssignableFrom(cls)) {
            try {
                return (cme) kde.h(cls.asSubclass(kde.class)).d(3);
            } catch (Exception e2) {
                rkc.f("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        pf6.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return kde.class.isAssignableFrom(cls);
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
    public final void l(rfd rfdVar) {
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
