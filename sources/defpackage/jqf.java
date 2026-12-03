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
public final class jqf implements eea, js2, sje, a40, yy2, e84, c29, q22, vz8, lkb, emc {
    public static jqf b;
    public final byte a;
    public static final jqf c = new jqf((byte) 1);
    public static final jqf d = new jqf((byte) 2);
    public static final xea e = new xea(null, null, null, null, null);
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

    public static ub6 I(se9 se9Var) {
        gs5 listIterator = se9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((bx6) listIterator.next()).b == null) {
                return due.b(new UnsupportedOperationException());
            }
        }
        return due.c(se9Var);
    }

    public static synchronized void T() {
        synchronized (jqf.class) {
            if (b == null) {
                b = new jqf((byte) 0);
            }
        }
    }

    public final void A(p54 p54Var) {
        p54Var.a(zgf.class, wre.a);
        p54Var.a(iof.class, n9f.a);
        p54Var.a(chf.class, zre.a);
        p54Var.a(jhf.class, lse.a);
        p54Var.a(ehf.class, fse.a);
        p54Var.a(hhf.class, pse.a);
        p54Var.a(ddf.class, rke.a);
        p54Var.a(adf.class, mke.a);
        p54Var.a(iff.class, upe.a);
        p54Var.a(gnf.class, e7f.a);
        p54Var.a(ycf.class, gke.a);
        p54Var.a(wcf.class, bke.a);
        p54Var.a(tjf.class, rze.a);
        p54Var.a(mpf.class, koe.a);
        p54Var.a(yef.class, woe.a);
        p54Var.a(qef.class, eoe.a);
        p54Var.a(ujf.class, wze.a);
        p54Var.a(dnf.class, q6f.a);
        p54Var.a(enf.class, v6f.a);
        p54Var.a(bnf.class, n6f.a);
        p54Var.a(shf.class, cue.a);
        p54Var.a(kpf.class, cge.a);
        p54Var.a(thf.class, gue.a);
        p54Var.a(hkf.class, k1f.a);
        p54Var.a(wkf.class, u1f.a);
        p54Var.a(kkf.class, r1f.a);
        p54Var.a(jkf.class, o1f.a);
        p54Var.a(jlf.class, u3f.a);
        p54Var.a(llf.class, z3f.a);
        p54Var.a(olf.class, g4f.a);
        p54Var.a(mlf.class, b4f.a);
        p54Var.a(rhf.class, yte.a);
        p54Var.a(plf.class, m4f.a);
        p54Var.a(rlf.class, o4f.a);
        p54Var.a(slf.class, s4f.a);
        p54Var.a(ulf.class, x4f.a);
        p54Var.a(amf.class, j5f.a);
        p54Var.a(ylf.class, n5f.a);
        p54Var.a(ilf.class, t2f.a);
        p54Var.a(qff.class, tqe.a);
        p54Var.a(flf.class, d3f.a);
        p54Var.a(dlf.class, x2f.a);
        p54Var.a(glf.class, q3f.a);
        p54Var.a(fnf.class, z6f.a);
        p54Var.a(rof.class, iaf.a);
        p54Var.a(xld.class, the.a);
        p54Var.a(qbf.class, vge.a);
        p54Var.a(bbf.class, nge.a);
        p54Var.a(ubf.class, ahe.a);
        p54Var.a(bcf.class, gie.a);
        p54Var.a(xbf.class, aie.a);
        p54Var.a(dcf.class, mie.a);
        p54Var.a(gcf.class, sie.a);
        p54Var.a(icf.class, xie.a);
        p54Var.a(kcf.class, eje.a);
        p54Var.a(mcf.class, ije.a);
        p54Var.a(f5e.class, gfe.a);
        p54Var.a(s5e.class, sfe.a);
        p54Var.a(l5e.class, nfe.a);
        p54Var.a(mff.class, jqe.a);
        p54Var.a(fdf.class, xke.a);
        p54Var.a(uvd.class, b6e.a);
        p54Var.a(ovd.class, g6e.a);
        p54Var.a(lef.class, gne.a);
        p54Var.a(dwd.class, m6e.a);
        p54Var.a(zvd.class, r6e.a);
        p54Var.a(ezd.class, r8e.a);
        p54Var.a(gyd.class, u8e.a);
        p54Var.a(owd.class, v6e.a);
        p54Var.a(iwd.class, a7e.a);
        p54Var.a(h0e.class, v9e.a);
        p54Var.a(e0e.class, kae.a);
        p54Var.a(e1e.class, gbe.a);
        p54Var.a(x0e.class, lbe.a);
        p54Var.a(z4e.class, uee.a);
        p54Var.a(h4e.class, afe.a);
        p54Var.a(q1e.class, rbe.a);
        p54Var.a(k1e.class, xbe.a);
        p54Var.a(b2e.class, cce.a);
        p54Var.a(u1e.class, jde.a);
        p54Var.a(cpf.class, n7f.a);
        p54Var.a(tof.class, cle.a);
        p54Var.a(yof.class, ste.a);
        p54Var.a(xof.class, lte.a);
        p54Var.a(vof.class, ooe.a);
        p54Var.a(bpf.class, l7f.a);
        p54Var.a(zof.class, j7f.a);
        p54Var.a(dpf.class, y7f.a);
        p54Var.a(wof.class, aqe.a);
        p54Var.a(jpf.class, paf.a);
        p54Var.a(hpf.class, taf.a);
        p54Var.a(fpf.class, laf.a);
        p54Var.a(inf.class, d8f.a);
        p54Var.a(kff.class, fqe.a);
        p54Var.a(sff.class, yqe.a);
        p54Var.a(abf.class, hge.a);
        p54Var.a(zef.class, bpe.a);
        p54Var.a(off.class, nqe.a);
        p54Var.a(nef.class, xne.a);
        p54Var.a(jdf.class, ple.a);
        p54Var.a(ldf.class, vle.a);
        p54Var.a(ece.class, kle.a);
        p54Var.a(odf.class, bme.a);
        p54Var.a(ohf.class, ite.a);
        p54Var.a(mhf.class, tse.a);
        p54Var.a(ivd.class, x5e.a);
        p54Var.a(mof.class, x9f.a);
        p54Var.a(pof.class, daf.a);
        p54Var.a(nof.class, aaf.a);
        p54Var.a(xaf.class, xfe.a);
        p54Var.a(ucf.class, xje.a);
        p54Var.a(rcf.class, rje.a);
        p54Var.a(pcf.class, mje.a);
        p54Var.a(ojf.class, bze.a);
        p54Var.a(rjf.class, lze.a);
        p54Var.a(qjf.class, hze.a);
        p54Var.a(byd.class, g8e.a);
        p54Var.a(vxd.class, n8e.a);
        p54Var.a(wjf.class, zze.a);
        p54Var.a(akf.class, p0f.a);
        p54Var.a(xjf.class, f0f.a);
        p54Var.a(zjf.class, l0f.a);
        p54Var.a(ozd.class, z8e.a);
        p54Var.a(kzd.class, f9e.a);
        p54Var.a(onf.class, w8f.a);
        p54Var.a(nnf.class, t8f.a);
        p54Var.a(jof.class, q9f.a);
        p54Var.a(kof.class, u9f.a);
        p54Var.a(xkf.class, b2f.a);
        p54Var.a(clf.class, p2f.a);
        p54Var.a(zkf.class, f2f.a);
        p54Var.a(alf.class, j2f.a);
        p54Var.a(cff.class, ope.a);
        p54Var.a(q0e.class, rae.a);
        p54Var.a(l0e.class, xae.a);
        p54Var.a(jcf.class, ipe.a);
        p54Var.a(sef.class, soe.a);
        p54Var.a(ckf.class, u0f.a);
        p54Var.a(gkf.class, f1f.a);
        p54Var.a(ekf.class, b1f.a);
        p54Var.a(a0e.class, i9e.a);
        p54Var.a(wzd.class, p9e.a);
        p54Var.a(zif.class, vwe.a);
        p54Var.a(bjf.class, zwe.a);
        p54Var.a(cjf.class, dxe.a);
        p54Var.a(v9.class, o7e.a);
        p54Var.a(bxd.class, t7e.a);
        p54Var.a(kif.class, gwe.a);
        p54Var.a(lif.class, lwe.a);
        p54Var.a(yif.class, rwe.a);
        p54Var.a(wwd.class, e7e.a);
        p54Var.a(rwd.class, j7e.a);
        p54Var.a(ejf.class, ixe.a);
        p54Var.a(fjf.class, kxe.a);
        p54Var.a(hjf.class, oxe.a);
        p54Var.a(ijf.class, rxe.a);
        p54Var.a(qxd.class, x7e.a);
        p54Var.a(lxd.class, c8e.a);
        p54Var.a(knf.class, j8f.a);
        p54Var.a(jnf.class, m8f.a);
        p54Var.a(uff.class, dre.a);
        p54Var.a(zff.class, nre.a);
        p54Var.a(wff.class, ire.a);
        p54Var.a(bgf.class, rre.a);
        p54Var.a(bmf.class, r5f.a);
        p54Var.a(dmf.class, x5f.a);
        p54Var.a(z2e.class, zde.a);
        p54Var.a(s2e.class, dee.a);
        p54Var.a(pnf.class, a9f.a);
        p54Var.a(vlf.class, a5f.a);
        p54Var.a(xlf.class, f5f.a);
        p54Var.a(m2e.class, ode.a);
        p54Var.a(f2e.class, sde.a);
        p54Var.a(lnf.class, p8f.a);
        p54Var.a(iif.class, que.a);
        p54Var.a(hif.class, bwe.a);
        p54Var.a(cif.class, pve.a);
        p54Var.a(bif.class, jve.a);
        p54Var.a(eif.class, sve.a);
        p54Var.a(fif.class, xve.a);
        p54Var.a(aif.class, fve.a);
        p54Var.a(vhf.class, lue.a);
        p54Var.a(yhf.class, bve.a);
        p54Var.a(xhf.class, wue.a);
        p54Var.a(ljf.class, tye.a);
        p54Var.a(xdf.class, vme.a);
        p54Var.a(kjf.class, lye.a);
        p54Var.a(njf.class, wye.a);
        p54Var.a(udf.class, rme.a);
        p54Var.a(aef.class, ane.a);
        p54Var.a(hnf.class, a8f.a);
        p54Var.a(fmf.class, b6f.a);
        p54Var.a(vnf.class, k9f.a);
        p54Var.a(tmf.class, k6f.a);
        p54Var.a(qmf.class, e6f.a);
        p54Var.a(snf.class, d9f.a);
        p54Var.a(a4e.class, hee.a);
        p54Var.a(q3e.class, oee.a);
        p54Var.a(tnf.class, g9f.a);
        p54Var.a(sdf.class, hme.a);
    }

    @Override
    public final int B(cr4 cr4Var) {
        return 1;
    }

    public final java.lang.Object C(defpackage.kl4 r8, defpackage.xy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqf.C(kl4, xy2):java.lang.Object");
    }

    public final java.lang.Object P(java.util.List r6, defpackage.q93 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jqf.P(java.util.List, q93, xy2):java.lang.Object");
    }

    @Override
    public final void R() {
        byte b2 = this.a;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 3:
                return new d36((lhe) rn2Var.b(lhe.class), (r74) rn2Var.b(r74.class));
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
            ue4.b("AudioRecorderV2 ".concat(str));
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
    public final fu4 f(byte[] bArr) {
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
    public final boolean k(cr4 cr4Var) {
        return false;
    }

    @Override
    public final void m(Object obj, oec oecVar) {
        byte[] bytes = l06.d.b(xea.Companion.serializer(), (xea) obj).getBytes(ll1.a);
        bytes.getClass();
        oecVar.a.write(bytes);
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
            l06 l06Var = l06.d;
            String str = new String(t1e.b(fileInputStream), ll1.a);
            jqf jqfVar = l06Var.b;
            return (xea) l06Var.a(xea.Companion.serializer(), str);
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
        ue4.e("AudioRecorderV2 ".concat(str), th);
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
    public final nkb w(cr4 cr4Var) {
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
                qkc.f("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        nf6.i("Unsupported message type: ".concat(cls.getName()));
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
    public final void a(hmc hmcVar) {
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
    public final void v(byte[] bArr, nl8 nl8Var) {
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
