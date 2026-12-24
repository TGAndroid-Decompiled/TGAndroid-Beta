package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLRPC;
public final class q6g implements mv2, f7b, OnFailureListener, xnc, jg7, hl0, u42, b60, le9, bc9, yyb, h3d {
    public static q6g b;
    public final byte a;
    public static final q6g c = new q6g((byte) 1);
    public static final q6g d = new q6g((byte) 2);
    public static final q6g e = new q6g((byte) 3);
    public static final q6g f = new q6g((byte) 4);
    public static final q6g h = new q6g((byte) 5);
    public static final q6g n = new q6g((byte) 6);
    public static final q6g r = new q6g((byte) 7);
    public static final q6g s = new q6g((byte) 8);
    public static final q6g w = new q6g((byte) 9);
    public static final q6g x = new q6g((byte) 10);
    public static final q6g y = new q6g((byte) 11);
    public static final q6g H = new q6g((byte) 12);

    public q6g() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static dl6 p(zq9 zq9Var) {
        bw4 listIterator = zq9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((s67) listIterator.next()).b == null) {
                return ybf.b(new UnsupportedOperationException());
            }
        }
        return ybf.c(zq9Var);
    }

    @Override
    public final void B0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final azb M(ix4 ix4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final boolean N0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean P(qf7 qf7Var) {
        return false;
    }

    @Override
    public final int W0(ix4 ix4Var) {
        return 1;
    }

    public final void a(oa4 oa4Var) {
        oa4Var.c(tef.class, zoe.a);
        oa4Var.c(cpf.class, g3f.a);
        oa4Var.c(bff.class, dpe.a);
        oa4Var.c(fgf.class, mpe.a);
        oa4Var.c(qff.class, ipe.a);
        oa4Var.c(yff.class, tpe.a);
        oa4Var.c(u9f.class, yje.a);
        oa4Var.c(q9f.class, sje.a);
        oa4Var.c(ucf.class, sne.a);
        oa4Var.c(aof.class, l1f.a);
        oa4Var.c(k9f.class, lje.a);
        oa4Var.c(e9f.class, hje.a);
        oa4Var.c(uhf.class, mse.a);
        oa4Var.c(srf.class, mme.a);
        oa4Var.c(gcf.class, dne.a);
        oa4Var.c(qbf.class, gme.a);
        oa4Var.c(aif.class, rse.a);
        oa4Var.c(pnf.class, w0f.a);
        oa4Var.c(snf.class, c1f.a);
        oa4Var.c(jnf.class, r0f.a);
        oa4Var.c(wgf.class, vqe.a);
        oa4Var.c(orf.class, ife.a);
        oa4Var.c(chf.class, bre.a);
        oa4Var.c(kjf.class, jve.a);
        oa4Var.c(yjf.class, awe.a);
        oa4Var.c(vjf.class, uve.a);
        oa4Var.c(pjf.class, nve.a);
        oa4Var.c(ulf.class, bye.a);
        oa4Var.c(ylf.class, gye.a);
        oa4Var.c(fmf.class, fze.a);
        oa4Var.c(cmf.class, yye.a);
        oa4Var.c(qgf.class, oqe.a);
        oa4Var.c(kmf.class, lze.a);
        oa4Var.c(pmf.class, rze.a);
        oa4Var.c(tmf.class, xze.a);
        oa4Var.c(xmf.class, c0f.a);
        oa4Var.c(fnf.class, j0f.a);
        oa4Var.c(cnf.class, n0f.a);
        oa4Var.c(rlf.class, dxe.a);
        oa4Var.c(aef.class, poe.a);
        oa4Var.c(klf.class, nxe.a);
        oa4Var.c(elf.class, ixe.a);
        oa4Var.c(llf.class, txe.a);
        oa4Var.c(wnf.class, g1f.a);
        oa4Var.c(wpf.class, c5f.a);
        oa4Var.c(f7f.class, che.a);
        oa4Var.c(t6f.class, qge.a);
        oa4Var.c(n6f.class, kge.a);
        oa4Var.c(z6f.class, uge.a);
        oa4Var.c(o7f.class, lhe.a);
        oa4Var.c(k7f.class, hhe.a);
        oa4Var.c(s7f.class, ohe.a);
        oa4Var.c(y7f.class, rhe.a);
        oa4Var.c(d8f.class, xhe.a);
        oa4Var.c(i8f.class, die.a);
        oa4Var.c(n8f.class, kie.a);
        oa4Var.c(c7e.class, pee.a);
        oa4Var.c(o7e.class, yee.a);
        oa4Var.c(h7e.class, tee.a);
        oa4Var.c(qdf.class, goe.a);
        oa4Var.c(y9f.class, fke.a);
        oa4Var.c(t1e.class, x7e.a);
        oa4Var.c(q1e.class, c8e.a);
        oa4Var.c(hbf.class, hle.a);
        oa4Var.c(l2e.class, h8e.a);
        oa4Var.c(b2e.class, m8e.a);
        oa4Var.c(t3e.class, qae.a);
        oa4Var.c(o3e.class, wae.a);
        oa4Var.c(z2e.class, q8e.a);
        oa4Var.c(r2e.class, w8e.a);
        oa4Var.c(l5e.class, ybe.a);
        oa4Var.c(d5e.class, gce.a);
        oa4Var.c(d6e.class, ade.a);
        oa4Var.c(x5e.class, gde.a);
        oa4Var.c(z6e.class, eee.a);
        oa4Var.c(w6e.class, jee.a);
        oa4Var.c(k6e.class, kde.a);
        oa4Var.c(h6e.class, qde.a);
        oa4Var.c(s6e.class, wde.a);
        oa4Var.c(n6e.class, zde.a);
        oa4Var.c(yqf.class, c2f.a);
        oa4Var.c(zpf.class, lke.a);
        oa4Var.c(oqf.class, lqe.a);
        oa4Var.c(kqf.class, fqe.a);
        oa4Var.c(dqf.class, sme.a);
        oa4Var.c(uqf.class, w1f.a);
        oa4Var.c(rqf.class, r1f.a);
        oa4Var.c(brf.class, h2f.a);
        oa4Var.c(hqf.class, xne.a);
        oa4Var.c(lrf.class, p5f.a);
        oa4Var.c(jrf.class, t5f.a);
        oa4Var.c(xxc.class, j5f.a);
        oa4Var.c(eof.class, p2f.a);
        oa4Var.c(ldf.class, boe.a);
        oa4Var.c(eef.class, uoe.a);
        oa4Var.c(g6f.class, nfe.a);
        oa4Var.c(kcf.class, hne.a);
        oa4Var.c(wdf.class, koe.a);
        oa4Var.c(lbf.class, ole.a);
        oa4Var.c(qaf.class, tke.a);
        oa4Var.c(xaf.class, xke.a);
        oa4Var.c(naf.class, qke.a);
        oa4Var.c(dbf.class, dle.a);
        oa4Var.c(mgf.class, aqe.a);
        oa4Var.c(ggf.class, xpe.a);
        oa4Var.c(n1e.class, u7e.a);
        oa4Var.c(npf.class, a4f.a);
        oa4Var.c(tpf.class, l4f.a);
        oa4Var.c(qpf.class, f4f.a);
        oa4Var.c(b6f.class, dfe.a);
        oa4Var.c(b9f.class, aje.a);
        oa4Var.c(w8f.class, wie.a);
        oa4Var.c(s8f.class, qie.a);
        oa4Var.c(fhf.class, qre.a);
        oa4Var.c(qhf.class, dse.a);
        oa4Var.c(uy6.class, xre.a);
        oa4Var.c(k3e.class, dae.a);
        oa4Var.c(f3e.class, jae.a);
        oa4Var.c(gif.class, xse.a);
        oa4Var.c(uif.class, pue.a);
        oa4Var.c(kif.class, dte.a);
        oa4Var.c(pif.class, ite.a);
        oa4Var.c(q4e.class, abe.a);
        oa4Var.c(l4e.class, fbe.a);
        oa4Var.c(nof.class, a3f.a);
        oa4Var.c(jof.class, u2f.a);
        oa4Var.c(ipf.class, m3f.a);
        oa4Var.c(lpf.class, w3f.a);
        oa4Var.c(ckf.class, gwe.a);
        oa4Var.c(zkf.class, ywe.a);
        oa4Var.c(ikf.class, mwe.a);
        oa4Var.c(vkf.class, twe.a);
        oa4Var.c(s5e.class, oce.a);
        oa4Var.c(q5e.class, uce.a);
        oa4Var.c(ocf.class, mne.a);
        oa4Var.c(vbf.class, yme.a);
        oa4Var.c(wif.class, uue.a);
        oa4Var.c(gjf.class, fve.a);
        oa4Var.c(ajf.class, yue.a);
        oa4Var.c(a5e.class, obe.a);
        oa4Var.c(u4e.class, sbe.a);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final java.lang.Object d(defpackage.qr4 r8, defpackage.y13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6g.d(qr4, y13):java.lang.Object");
    }

    @Override
    public final Object mo24get() {
        return ncc.a;
    }

    @Override
    public final void h0() {
        byte b2 = this.a;
    }

    @Override
    public final void k0() {
        byte b2 = this.a;
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        b60 b60Var;
        if (i == 6) {
            b60Var = b60.l;
        } else if (i > i2) {
            b60Var = b60.i;
        } else if (i < i2) {
            b60Var = b60.j;
        } else {
            b60Var = b60.k;
        }
        b60Var.m(shortBuffer, i, shortBuffer2, i2);
    }

    @Override
    public final int n(int i, int i2, int i3) {
        b60 b60Var;
        if (i2 == 6) {
            b60Var = b60.l;
        } else if (i2 > i3) {
            b60Var = b60.i;
        } else if (i2 < i3) {
            b60Var = b60.j;
        } else {
            b60Var = b60.k;
        }
        return b60Var.n(i, i2, i3);
    }

    @Override
    public final void onFailure(Exception exc) {
        j5 j5Var = ku7.e;
        if (Log.isLoggable(j5Var.a, 6)) {
            String str = j5Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final boolean t(ix4 ix4Var) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override
    public final Object w(rq2 rq2Var) {
        switch (this.a) {
            case 1:
                Object g = rq2Var.g(new ei9(pn0.class, Executor.class));
                g.getClass();
                return new rc4((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(rq2Var.H(rwd.class));
                zkf.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, y77.e);
                return new tye((Context) rq2Var.a(Context.class), (rwd) arrayList.get(0));
        }
    }

    @Override
    public final void y0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    public q6g(byte b2) {
        this.a = b2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void z() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    private final void k(TLRPC.User user) {
    }

    private final void l(TLRPC.User user) {
    }

    private final void o(TLRPC.User user) {
    }

    private final void v(Object obj) {
    }

    private final void x(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override
    public final void b(l3d l3dVar) {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void l0(j3d j3dVar) {
    }

    @Override
    public final void f(qf7 qf7Var, boolean z) {
    }

    @Override
    public final void g(int i, Serializable serializable) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void e(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
