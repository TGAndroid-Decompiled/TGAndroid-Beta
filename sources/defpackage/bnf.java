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
public final class bnf implements lba, zr2, lge, d40, hy2, h74, iz8, m22, cx8, qhb, fjc {
    public static bnf b;
    public final byte a;
    public static final bnf c = new bnf((byte) 1);
    public static final bnf d = new bnf((byte) 2);
    public static final eca e = new eca(null, null, null, null, null);
    public static final bnf f = new bnf((byte) 3);
    public static final bnf h = new bnf((byte) 4);
    public static final bnf n = new bnf((byte) 5);
    public static final bnf r = new bnf((byte) 6);
    public static final bnf s = new bnf((byte) 7);
    public static final bnf w = new bnf((byte) 8);
    public static final bnf x = new bnf((byte) 9);
    public static final bnf y = new bnf((byte) 10);
    public static final bnf E = new bnf((byte) 11);
    public static final bnf F = new bnf((byte) 12);

    public bnf(byte b2) {
        this.a = b2;
    }

    public static v96 G(bc9 bc9Var) {
        iq5 listIterator = bc9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((dv6) listIterator.next()).b == null) {
                return pqe.b(new UnsupportedOperationException());
            }
        }
        return pqe.c(bc9Var);
    }

    public static synchronized void R() {
        synchronized (bnf.class) {
            if (b == null) {
                b = new bnf((byte) 0);
            }
        }
    }

    public final java.lang.Object A(defpackage.xj4 r8, defpackage.gy2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bnf.A(xj4, gy2):java.lang.Object");
    }

    @Override
    public final void E0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    public final java.lang.Object O(java.util.List r6, defpackage.z83 r7, defpackage.gy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bnf.O(java.util.List, z83, gy2):java.lang.Object");
    }

    @Override
    public final boolean O0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Map b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 3:
                return new e16((eee) hn2Var.a(eee.class), (u64) hn2Var.a(u64.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void c(String str) {
        if (f21.a) {
            fd4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final void c1(vr0 vr0Var) {
        byte b2 = this.a;
        vr0Var.run();
    }

    @Override
    public final g74 d() {
        throw new IllegalStateException();
    }

    @Override
    public final Object e() {
        return e;
    }

    @Override
    public final void f0() {
        byte b2 = this.a;
    }

    @Override
    public final qs4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object mo4get() {
        return uub.a;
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
    public final boolean j(np4 np4Var) {
        return false;
    }

    @Override
    public final byte[] l(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void m0() {
        byte b2 = this.a;
    }

    @Override
    public final void n(Object obj, rbc rbcVar) {
        byte[] bytes = my5.d.b(eca.Companion.serializer(), (eca) obj).getBytes(kl1.a);
        bytes.getClass();
        rbcVar.a.write(bytes);
    }

    @Override
    public final void o(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final Object p(FileInputStream fileInputStream) {
        try {
            my5 my5Var = my5.d;
            String str = new String(hyd.b(fileInputStream), kl1.a);
            bnf bnfVar = my5Var.b;
            return (eca) my5Var.a(eca.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final shb r(np4 np4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final void s(String str, Throwable th) {
        fd4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final f74 t(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int u() {
        return 1;
    }

    @Override
    public final void v0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int y(np4 np4Var) {
        return 1;
    }

    public final void z(r44 r44Var) {
        r44Var.a(rdf.class, poe.a);
        r44Var.a(alf.class, f6f.a);
        r44Var.a(udf.class, soe.a);
        r44Var.a(bef.class, epe.a);
        r44Var.a(wdf.class, yoe.a);
        r44Var.a(zdf.class, ipe.a);
        r44Var.a(v9f.class, khe.a);
        r44Var.a(s9f.class, fhe.a);
        r44Var.a(acf.class, nme.a);
        r44Var.a(yjf.class, x3f.a);
        r44Var.a(q9f.class, zge.a);
        r44Var.a(o9f.class, uge.a);
        r44Var.a(lgf.class, jwe.a);
        r44Var.a(emf.class, dle.a);
        r44Var.a(pbf.class, ple.a);
        r44Var.a(ibf.class, xke.a);
        r44Var.a(mgf.class, pwe.a);
        r44Var.a(vjf.class, j3f.a);
        r44Var.a(wjf.class, o3f.a);
        r44Var.a(tjf.class, f3f.a);
        r44Var.a(kef.class, vqe.a);
        r44Var.a(cmf.class, vce.a);
        r44Var.a(lef.class, zqe.a);
        r44Var.a(zgf.class, dye.a);
        r44Var.a(ohf.class, nye.a);
        r44Var.a(chf.class, kye.a);
        r44Var.a(bhf.class, hye.a);
        r44Var.a(bif.class, n0f.a);
        r44Var.a(dif.class, s0f.a);
        r44Var.a(gif.class, z0f.a);
        r44Var.a(eif.class, u0f.a);
        r44Var.a(jef.class, rqe.a);
        r44Var.a(hif.class, f1f.a);
        r44Var.a(jif.class, h1f.a);
        r44Var.a(kif.class, l1f.a);
        r44Var.a(mif.class, q1f.a);
        r44Var.a(sif.class, c2f.a);
        r44Var.a(qif.class, g2f.a);
        r44Var.a(aif.class, mze.a);
        r44Var.a(icf.class, mne.a);
        r44Var.a(xhf.class, wze.a);
        r44Var.a(vhf.class, qze.a);
        r44Var.a(yhf.class, j0f.a);
        r44Var.a(xjf.class, s3f.a);
        r44Var.a(jlf.class, a7f.a);
        r44Var.a(n8f.class, lee.a);
        r44Var.a(i8f.class, ode.a);
        r44Var.a(t7f.class, gde.a);
        r44Var.a(oid.class, tde.a);
        r44Var.a(t8f.class, yee.a);
        r44Var.a(p8f.class, see.a);
        r44Var.a(v8f.class, ffe.a);
        r44Var.a(y8f.class, lfe.a);
        r44Var.a(a9f.class, qfe.a);
        r44Var.a(c9f.class, xfe.a);
        r44Var.a(e9f.class, bge.a);
        r44Var.a(x1e.class, zbe.a);
        r44Var.a(k2e.class, lce.a);
        r44Var.a(d2e.class, gce.a);
        r44Var.a(ecf.class, cne.a);
        r44Var.a(x8e.class, qhe.a);
        r44Var.a(lsd.class, t2e.a);
        r44Var.a(fsd.class, y2e.a);
        r44Var.a(dbf.class, zje.a);
        r44Var.a(usd.class, e3e.a);
        r44Var.a(qsd.class, j3e.a);
        r44Var.a(vvd.class, j5e.a);
        r44Var.a(xud.class, m5e.a);
        r44Var.a(ftd.class, n3e.a);
        r44Var.a(zsd.class, s3e.a);
        r44Var.a(zwd.class, n6e.a);
        r44Var.a(wwd.class, d7e.a);
        r44Var.a(wxd.class, z7e.a);
        r44Var.a(pxd.class, e8e.a);
        r44Var.a(r1e.class, nbe.a);
        r44Var.a(z0e.class, tbe.a);
        r44Var.a(iyd.class, k8e.a);
        r44Var.a(cyd.class, q8e.a);
        r44Var.a(tyd.class, v8e.a);
        r44Var.a(myd.class, cae.a);
        r44Var.a(ulf.class, g4f.a);
        r44Var.a(llf.class, vhe.a);
        r44Var.a(qlf.class, lqe.a);
        r44Var.a(plf.class, eqe.a);
        r44Var.a(nlf.class, hle.a);
        r44Var.a(tlf.class, e4f.a);
        r44Var.a(rlf.class, c4f.a);
        r44Var.a(vlf.class, r4f.a);
        r44Var.a(olf.class, tme.a);
        r44Var.a(bmf.class, h7f.a);
        r44Var.a(zlf.class, l7f.a);
        r44Var.a(xlf.class, d7f.a);
        r44Var.a(akf.class, w4f.a);
        r44Var.a(ccf.class, yme.a);
        r44Var.a(kcf.class, rne.a);
        r44Var.a(s7f.class, ade.a);
        r44Var.a(qbf.class, ule.a);
        r44Var.a(gcf.class, gne.a);
        r44Var.a(fbf.class, qke.a);
        r44Var.a(baf.class, iie.a);
        r44Var.a(daf.class, oie.a);
        r44Var.a(y9f.class, die.a);
        r44Var.a(gaf.class, uie.a);
        r44Var.a(gef.class, bqe.a);
        r44Var.a(eef.class, mpe.a);
        r44Var.a(zrd.class, p2e.a);
        r44Var.a(elf.class, p6f.a);
        r44Var.a(hlf.class, v6f.a);
        r44Var.a(flf.class, s6f.a);
        r44Var.a(p7f.class, qce.a);
        r44Var.a(m9f.class, qge.a);
        r44Var.a(j9f.class, kge.a);
        r44Var.a(h9f.class, fge.a);
        r44Var.a(ggf.class, uve.a);
        r44Var.a(jgf.class, ewe.a);
        r44Var.a(igf.class, awe.a);
        r44Var.a(sud.class, y4e.a);
        r44Var.a(mud.class, f5e.a);
        r44Var.a(ogf.class, swe.a);
        r44Var.a(sgf.class, ixe.a);
        r44Var.a(pgf.class, ywe.a);
        r44Var.a(rgf.class, exe.a);
        r44Var.a(gwd.class, r5e.a);
        r44Var.a(bwd.class, x5e.a);
        r44Var.a(gkf.class, o5f.a);
        r44Var.a(fkf.class, l5f.a);
        r44Var.a(blf.class, i6f.a);
        r44Var.a(clf.class, m6f.a);
        r44Var.a(phf.class, uye.a);
        r44Var.a(uhf.class, ize.a);
        r44Var.a(rhf.class, yye.a);
        r44Var.a(shf.class, cze.a);
        r44Var.a(ubf.class, hme.a);
        r44Var.a(ixd.class, k7e.a);
        r44Var.a(dxd.class, q7e.a);
        r44Var.a(sbf.class, bme.a);
        r44Var.a(b9f.class, lle.a);
        r44Var.a(ugf.class, nxe.a);
        r44Var.a(ygf.class, yxe.a);
        r44Var.a(wgf.class, uxe.a);
        r44Var.a(swd.class, a6e.a);
        r44Var.a(owd.class, h6e.a);
        r44Var.a(rff.class, ote.a);
        r44Var.a(tff.class, ste.a);
        r44Var.a(uff.class, wte.a);
        r44Var.a(xtd.class, g4e.a);
        r44Var.a(t9.class, l4e.a);
        r44Var.a(cff.class, zse.a);
        r44Var.a(dff.class, ete.a);
        r44Var.a(qff.class, kte.a);
        r44Var.a(ntd.class, w3e.a);
        r44Var.a(itd.class, b4e.a);
        r44Var.a(wff.class, bue.a);
        r44Var.a(xff.class, due.a);
        r44Var.a(zff.class, hue.a);
        r44Var.a(agf.class, kue.a);
        r44Var.a(hud.class, p4e.a);
        r44Var.a(mt5.class, u4e.a);
        r44Var.a(ckf.class, c5f.a);
        r44Var.a(bkf.class, e5f.a);
        r44Var.a(mcf.class, wne.a);
        r44Var.a(rcf.class, goe.a);
        r44Var.a(ocf.class, boe.a);
        r44Var.a(tcf.class, koe.a);
        r44Var.a(tif.class, k2f.a);
        r44Var.a(vif.class, q2f.a);
        r44Var.a(rzd.class, sae.a);
        r44Var.a(kzd.class, wae.a);
        r44Var.a(hkf.class, r5f.a);
        r44Var.a(nif.class, t1f.a);
        r44Var.a(pif.class, x1f.a);
        r44Var.a(ezd.class, hae.a);
        r44Var.a(xyd.class, lae.a);
        r44Var.a(dkf.class, h5f.a);
        r44Var.a(aff.class, jre.a);
        r44Var.a(zef.class, use.a);
        r44Var.a(uef.class, ise.a);
        r44Var.a(tef.class, cse.a);
        r44Var.a(wef.class, lse.a);
        r44Var.a(xef.class, qse.a);
        r44Var.a(sef.class, yre.a);
        r44Var.a(nef.class, ere.a);
        r44Var.a(qef.class, ure.a);
        r44Var.a(pef.class, pre.a);
        r44Var.a(dgf.class, mve.a);
        r44Var.a(paf.class, oje.a);
        r44Var.a(cgf.class, eve.a);
        r44Var.a(fgf.class, pve.a);
        r44Var.a(maf.class, kje.a);
        r44Var.a(saf.class, tje.a);
        r44Var.a(zjf.class, t4f.a);
        r44Var.a(xif.class, t2f.a);
        r44Var.a(nkf.class, c6f.a);
        r44Var.a(ljf.class, d3f.a);
        r44Var.a(ijf.class, x2f.a);
        r44Var.a(kkf.class, v5f.a);
        r44Var.a(s0e.class, abe.a);
        r44Var.a(i0e.class, hbe.a);
        r44Var.a(lkf.class, y5f.a);
        r44Var.a(kaf.class, aje.a);
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final vie zzb(Class cls) {
        if (dae.class.isAssignableFrom(cls)) {
            try {
                return (vie) dae.h(cls.asSubclass(dae.class)).d(3);
            } catch (Exception e2) {
                okb.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        no5.i("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return dae.class.isAssignableFrom(cls);
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void M() {
    }

    private final void N() {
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
    public final void v() {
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
    public final void a(ijc ijcVar) {
    }

    @Override
    public final void k(byte[] bArr) {
    }

    @Override
    public final void m(p15 p15Var) {
    }

    @Override
    public final void f(int i, Serializable serializable) {
    }

    @Override
    public final void w(byte[] bArr, ti8 ti8Var) {
    }

    private final void P(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void B(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void C(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
