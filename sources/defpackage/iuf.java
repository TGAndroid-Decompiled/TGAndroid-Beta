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
public final class iuf implements pha, et2, rne, l40, sz2, z84, v59, v22, o39, kob, fqc {
    public static iuf b;
    public final byte a;
    public static final iuf c = new iuf((byte) 1);
    public static final iuf d = new iuf((byte) 2);
    public static final nia e = new nia(null, null, null, null, null);
    public static final iuf f = new iuf((byte) 3);
    public static final iuf h = new iuf((byte) 4);
    public static final iuf n = new iuf((byte) 5);
    public static final iuf r = new iuf((byte) 6);
    public static final iuf s = new iuf((byte) 7);
    public static final iuf w = new iuf((byte) 8);
    public static final iuf x = new iuf((byte) 9);
    public static final iuf y = new iuf((byte) 10);
    public static final iuf E = new iuf((byte) 11);
    public static final iuf F = new iuf((byte) 12);

    public iuf(byte b2) {
        this.a = b2;
    }

    public static le6 I(fi9 fi9Var) {
        uu5 listIterator = fi9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((hz6) listIterator.next()).b == null) {
                return dye.b(new UnsupportedOperationException());
            }
        }
        return dye.c(fi9Var);
    }

    public static synchronized void S() {
        synchronized (iuf.class) {
            if (b == null) {
                b = new iuf((byte) 0);
            }
        }
    }

    @Override
    public final void A(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    public final java.lang.Object B(defpackage.pm4 r8, defpackage.rz2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iuf.B(pm4, rz2):java.lang.Object");
    }

    @Override
    public final void B0() {
        byte b2 = this.a;
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 3:
                return new s56((lle) mo2Var.a(lle.class), (m84) mo2Var.a(m84.class));
            default:
                return new Object();
        }
    }

    @Override
    public final void M0() {
        byte b2 = this.a;
    }

    public final java.lang.Object P(java.util.List r6, defpackage.ma3 r7, defpackage.rz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iuf.P(java.util.List, ma3, rz2):java.lang.Object");
    }

    @Override
    public final void T0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean V() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final void a(String str) {
        if (o21.a) {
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
    public final y84 e() {
        throw new IllegalStateException();
    }

    @Override
    public final kv4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final boolean g(fs4 fs4Var) {
        return false;
    }

    @Override
    public final Object mo21get() {
        return s1c.a;
    }

    @Override
    public final void h(Object obj, mic micVar) {
        byte[] bytes = a36.d.b(nia.Companion.serializer(), (nia) obj).getBytes(wl1.a);
        bytes.getClass();
        micVar.a.write(bytes);
    }

    @Override
    public final void i1(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override
    public final Object l(FileInputStream fileInputStream) {
        try {
            a36 a36Var = a36.d;
            String str = new String(s5e.b(fileInputStream), wl1.a);
            iuf iufVar = a36Var.b;
            return (nia) a36Var.a(nia.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new IOException("Cannot parse session configs", e2);
        }
    }

    @Override
    public final void m(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void n(String str, Throwable th) {
        zf4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final mob p(fs4 fs4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override
    public final void s(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final x84 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override
    public final int v() {
        return 1;
    }

    @Override
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override
    public final int y(fs4 fs4Var) {
        return 1;
    }

    public final void z(k64 k64Var) {
        k64Var.a(xkf.class, vve.a);
        k64Var.a(hsf.class, ldf.a);
        k64Var.a(alf.class, yve.a);
        k64Var.a(hlf.class, kwe.a);
        k64Var.a(clf.class, ewe.a);
        k64Var.a(flf.class, owe.a);
        k64Var.a(bhf.class, qoe.a);
        k64Var.a(ygf.class, loe.a);
        k64Var.a(hjf.class, tte.a);
        k64Var.a(frf.class, dbf.a);
        k64Var.a(wgf.class, foe.a);
        k64Var.a(ugf.class, aoe.a);
        k64Var.a(rnf.class, q3f.a);
        k64Var.a(ltf.class, jse.a);
        k64Var.a(wif.class, vse.a);
        k64Var.a(oif.class, dse.a);
        k64Var.a(snf.class, v3f.a);
        k64Var.a(crf.class, qaf.a);
        k64Var.a(drf.class, uaf.a);
        k64Var.a(arf.class, maf.a);
        k64Var.a(qlf.class, bye.a);
        k64Var.a(jtf.class, bke.a);
        k64Var.a(rlf.class, fye.a);
        k64Var.a(fof.class, j5f.a);
        k64Var.a(uof.class, t5f.a);
        k64Var.a(iof.class, q5f.a);
        k64Var.a(hof.class, n5f.a);
        k64Var.a(hpf.class, t7f.a);
        k64Var.a(jpf.class, y7f.a);
        k64Var.a(mpf.class, f8f.a);
        k64Var.a(kpf.class, a8f.a);
        k64Var.a(plf.class, xxe.a);
        k64Var.a(npf.class, l8f.a);
        k64Var.a(ppf.class, n8f.a);
        k64Var.a(qpf.class, r8f.a);
        k64Var.a(spf.class, w8f.a);
        k64Var.a(ypf.class, j9f.a);
        k64Var.a(wpf.class, m9f.a);
        k64Var.a(gpf.class, s6f.a);
        k64Var.a(ojf.class, sue.a);
        k64Var.a(dpf.class, c7f.a);
        k64Var.a(bpf.class, w6f.a);
        k64Var.a(epf.class, p7f.a);
        k64Var.a(erf.class, yaf.a);
        k64Var.a(qsf.class, gef.a);
        k64Var.a(uff.class, sle.a);
        k64Var.a(off.class, uke.a);
        k64Var.a(zef.class, mke.a);
        k64Var.a(sff.class, zke.a);
        k64Var.a(wpd.class, fme.a);
        k64Var.a(wff.class, zle.a);
        k64Var.a(bgf.class, lme.a);
        k64Var.a(egf.class, rme.a);
        k64Var.a(ggf.class, wme.a);
        k64Var.a(igf.class, dne.a);
        k64Var.a(kgf.class, hne.a);
        k64Var.a(e9e.class, fje.a);
        k64Var.a(r9e.class, rje.a);
        k64Var.a(k9e.class, mje.a);
        k64Var.a(ljf.class, iue.a);
        k64Var.a(dhf.class, woe.a);
        k64Var.a(tzd.class, aae.a);
        k64Var.a(nzd.class, fae.a);
        k64Var.a(jif.class, fre.a);
        k64Var.a(c0e.class, lae.a);
        k64Var.a(yzd.class, qae.a);
        k64Var.a(c3e.class, qce.a);
        k64Var.a(f2e.class, tce.a);
        k64Var.a(n0e.class, uae.a);
        k64Var.a(h0e.class, zae.a);
        k64Var.a(g4e.class, ude.a);
        k64Var.a(d4e.class, jee.a);
        k64Var.a(d5e.class, ffe.a);
        k64Var.a(w4e.class, kfe.a);
        k64Var.a(y8e.class, tie.a);
        k64Var.a(g8e.class, zie.a);
        k64Var.a(p5e.class, qfe.a);
        k64Var.a(j5e.class, wfe.a);
        k64Var.a(a6e.class, bge.a);
        k64Var.a(t5e.class, ihe.a);
        k64Var.a(btf.class, mbf.a);
        k64Var.a(ssf.class, bpe.a);
        k64Var.a(xsf.class, rxe.a);
        k64Var.a(wsf.class, kxe.a);
        k64Var.a(usf.class, nse.a);
        k64Var.a(atf.class, kbf.a);
        k64Var.a(ysf.class, ibf.a);
        k64Var.a(ctf.class, xbf.a);
        k64Var.a(vsf.class, zte.a);
        k64Var.a(itf.class, nef.a);
        k64Var.a(gtf.class, ref.a);
        k64Var.a(etf.class, jef.a);
        k64Var.a(hrf.class, ccf.a);
        k64Var.a(jjf.class, eue.a);
        k64Var.a(qjf.class, xue.a);
        k64Var.a(yef.class, gke.a);
        k64Var.a(xif.class, ate.a);
        k64Var.a(hgf.class, mue.a);
        k64Var.a(lif.class, wre.a);
        k64Var.a(ihf.class, ope.a);
        k64Var.a(jhf.class, upe.a);
        k64Var.a(fhf.class, jpe.a);
        k64Var.a(mhf.class, aqe.a);
        k64Var.a(mlf.class, hxe.a);
        k64Var.a(klf.class, swe.a);
        k64Var.a(hzd.class, w9e.a);
        k64Var.a(lsf.class, vdf.a);
        k64Var.a(osf.class, bef.a);
        k64Var.a(msf.class, ydf.a);
        k64Var.a(vef.class, wje.a);
        k64Var.a(sgf.class, wne.a);
        k64Var.a(pgf.class, qne.a);
        k64Var.a(ngf.class, lne.a);
        k64Var.a(mnf.class, a3f.a);
        k64Var.a(pnf.class, k3f.a);
        k64Var.a(onf.class, g3f.a);
        k64Var.a(a2e.class, fce.a);
        k64Var.a(u1e.class, mce.a);
        k64Var.a(unf.class, y3f.a);
        k64Var.a(ynf.class, o4f.a);
        k64Var.a(vnf.class, e4f.a);
        k64Var.a(xnf.class, k4f.a);
        k64Var.a(n3e.class, yce.a);
        k64Var.a(i3e.class, ede.a);
        k64Var.a(nrf.class, ucf.a);
        k64Var.a(mrf.class, rcf.a);
        k64Var.a(isf.class, odf.a);
        k64Var.a(jsf.class, sdf.a);
        k64Var.a(vof.class, a6f.a);
        k64Var.a(apf.class, o6f.a);
        k64Var.a(xof.class, e6f.a);
        k64Var.a(yof.class, i6f.a);
        k64Var.a(bjf.class, nte.a);
        k64Var.a(p4e.class, qee.a);
        k64Var.a(k4e.class, wee.a);
        k64Var.a(zif.class, hte.a);
        k64Var.a(qif.class, rse.a);
        k64Var.a(aof.class, t4f.a);
        k64Var.a(eof.class, e5f.a);
        k64Var.a(cof.class, a5f.a);
        k64Var.a(z3e.class, hde.a);
        k64Var.a(v3e.class, ode.a);
        k64Var.a(xmf.class, u0f.a);
        k64Var.a(zmf.class, y0f.a);
        k64Var.a(anf.class, c1f.a);
        k64Var.a(y9.class, nbe.a);
        k64Var.a(a1e.class, sbe.a);
        k64Var.a(imf.class, f0f.a);
        k64Var.a(jmf.class, k0f.a);
        k64Var.a(wmf.class, q0f.a);
        k64Var.a(v0e.class, dbe.a);
        k64Var.a(q0e.class, ibe.a);
        k64Var.a(cnf.class, h1f.a);
        k64Var.a(dnf.class, j1f.a);
        k64Var.a(fnf.class, n1f.a);
        k64Var.a(gnf.class, q1f.a);
        k64Var.a(p1e.class, wbe.a);
        k64Var.a(k1e.class, bce.a);
        k64Var.a(jrf.class, icf.a);
        k64Var.a(irf.class, kcf.a);
        k64Var.a(sjf.class, cve.a);
        k64Var.a(xjf.class, mve.a);
        k64Var.a(ujf.class, hve.a);
        k64Var.a(zjf.class, qve.a);
        k64Var.a(zpf.class, q9f.a);
        k64Var.a(bqf.class, w9f.a);
        k64Var.a(y6e.class, yhe.a);
        k64Var.a(r6e.class, cie.a);
        k64Var.a(orf.class, ycf.a);
        k64Var.a(tpf.class, z8f.a);
        k64Var.a(vpf.class, e9f.a);
        k64Var.a(l6e.class, nhe.a);
        k64Var.a(e6e.class, rhe.a);
        k64Var.a(krf.class, ncf.a);
        k64Var.a(gmf.class, pye.a);
        k64Var.a(fmf.class, a0f.a);
        k64Var.a(amf.class, oze.a);
        k64Var.a(zlf.class, ize.a);
        k64Var.a(cmf.class, rze.a);
        k64Var.a(dmf.class, wze.a);
        k64Var.a(ylf.class, eze.a);
        k64Var.a(tlf.class, kye.a);
        k64Var.a(wlf.class, aze.a);
        k64Var.a(vlf.class, vye.a);
        k64Var.a(jnf.class, s2f.a);
        k64Var.a(vhf.class, uqe.a);
        k64Var.a(inf.class, k2f.a);
        k64Var.a(lnf.class, v2f.a);
        k64Var.a(shf.class, qqe.a);
        k64Var.a(yhf.class, zqe.a);
        k64Var.a(grf.class, zbf.a);
        k64Var.a(dqf.class, aaf.a);
        k64Var.a(urf.class, idf.a);
        k64Var.a(sqf.class, jaf.a);
        k64Var.a(pqf.class, eaf.a);
        k64Var.a(rrf.class, cdf.a);
        k64Var.a(z7e.class, gie.a);
        k64Var.a(p7e.class, nie.a);
        k64Var.a(srf.class, fdf.a);
        k64Var.a(qhf.class, gqe.a);
    }

    @Override
    public final bqe zzb(Class cls) {
        if (jhe.class.isAssignableFrom(cls)) {
            try {
                return (bqe) jhe.h(cls.asSubclass(jhe.class)).d(3);
            } catch (Exception e2) {
                gfc.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        ei6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return jhe.class.isAssignableFrom(cls);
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
    public final void C() {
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

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override
    public final void b(iqc iqcVar) {
    }

    @Override
    public final void k(pd3 pd3Var) {
    }

    @Override
    public final void o(byte[] bArr) {
    }

    @Override
    public final void i(int i, Serializable serializable) {
    }

    @Override
    public final void w(byte[] bArr, zo8 zo8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
