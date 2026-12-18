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
public final class e4g implements ju2, j5b, OnFailureListener, tlc, we7, hk0, x32, b50, tc9, ma9, wwb, x0d {
    public static e4g b;
    public final byte a;
    public static final e4g c = new e4g((byte) 1);
    public static final e4g d = new e4g((byte) 2);
    public static final e4g e = new e4g((byte) 3);
    public static final e4g f = new e4g((byte) 4);
    public static final e4g h = new e4g((byte) 5);
    public static final e4g n = new e4g((byte) 6);
    public static final e4g r = new e4g((byte) 7);
    public static final e4g s = new e4g((byte) 8);
    public static final e4g w = new e4g((byte) 9);
    public static final e4g x = new e4g((byte) 10);
    public static final e4g y = new e4g((byte) 11);
    public static final e4g H = new e4g((byte) 12);

    public e4g() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static uj6 m(hp9 hp9Var) {
        xu4 listIterator = hp9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((g57) listIterator.next()).b == null) {
                return l9f.b(new UnsupportedOperationException());
            }
        }
        return l9f.c(hp9Var);
    }

    @Override
    public final void C0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ywb M(ew4 ew4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override
    public final boolean P(de7 de7Var) {
        return false;
    }

    public final void a(h94 h94Var) {
        h94Var.a(gcf.class, kme.a);
        h94Var.a(pmf.class, s0f.a);
        h94Var.a(ocf.class, ome.a);
        h94Var.a(sdf.class, xme.a);
        h94Var.a(ddf.class, tme.a);
        h94Var.a(ldf.class, ene.a);
        h94Var.a(h7f.class, ihe.a);
        h94Var.a(d7f.class, che.a);
        h94Var.a(haf.class, dle.a);
        h94Var.a(nlf.class, xye.a);
        h94Var.a(x6f.class, vge.a);
        h94Var.a(r6f.class, rge.a);
        h94Var.a(hff.class, xpe.a);
        h94Var.a(fpf.class, wje.a);
        h94Var.a(t9f.class, oke.a);
        h94Var.a(d9f.class, qje.a);
        h94Var.a(nff.class, cqe.a);
        h94Var.a(clf.class, iye.a);
        h94Var.a(flf.class, oye.a);
        h94Var.a(wkf.class, dye.a);
        h94Var.a(jef.class, goe.a);
        h94Var.a(bpf.class, rce.a);
        h94Var.a(pef.class, moe.a);
        h94Var.a(xgf.class, use.a);
        h94Var.a(lhf.class, lte.a);
        h94Var.a(ihf.class, fte.a);
        h94Var.a(chf.class, yse.a);
        h94Var.a(hjf.class, nve.a);
        h94Var.a(ljf.class, sve.a);
        h94Var.a(sjf.class, rwe.a);
        h94Var.a(pjf.class, kwe.a);
        h94Var.a(def.class, zne.a);
        h94Var.a(xjf.class, xwe.a);
        h94Var.a(ckf.class, dxe.a);
        h94Var.a(gkf.class, jxe.a);
        h94Var.a(kkf.class, oxe.a);
        h94Var.a(skf.class, vxe.a);
        h94Var.a(pkf.class, zxe.a);
        h94Var.a(ejf.class, pue.a);
        h94Var.a(nbf.class, ame.a);
        h94Var.a(xif.class, zue.a);
        h94Var.a(rif.class, uue.a);
        h94Var.a(yif.class, fve.a);
        h94Var.a(jlf.class, sye.a);
        h94Var.a(jnf.class, p2f.a);
        h94Var.a(s4f.class, mee.a);
        h94Var.a(g4f.class, zde.a);
        h94Var.a(a4f.class, tde.a);
        h94Var.a(m4f.class, eee.a);
        h94Var.a(b5f.class, vee.a);
        h94Var.a(x4f.class, ree.a);
        h94Var.a(f5f.class, yee.a);
        h94Var.a(l5f.class, bfe.a);
        h94Var.a(q5f.class, hfe.a);
        h94Var.a(v5f.class, nfe.a);
        h94Var.a(a6f.class, ufe.a);
        h94Var.a(n4e.class, ybe.a);
        h94Var.a(z4e.class, hce.a);
        h94Var.a(s4e.class, cce.a);
        h94Var.a(dbf.class, rle.a);
        h94Var.a(l7f.class, phe.a);
        h94Var.a(fzd.class, i5e.a);
        h94Var.a(czd.class, n5e.a);
        h94Var.a(u8f.class, rie.a);
        h94Var.a(xzd.class, s5e.a);
        h94Var.a(nzd.class, x5e.a);
        h94Var.a(f1e.class, b8e.a);
        h94Var.a(a1e.class, h8e.a);
        h94Var.a(l0e.class, b6e.a);
        h94Var.a(d0e.class, h6e.a);
        h94Var.a(w2e.class, j9e.a);
        h94Var.a(p2e.class, r9e.a);
        h94Var.a(o3e.class, lae.a);
        h94Var.a(i3e.class, rae.a);
        h94Var.a(k4e.class, obe.a);
        h94Var.a(h4e.class, sbe.a);
        h94Var.a(v3e.class, uae.a);
        h94Var.a(s3e.class, abe.a);
        h94Var.a(d4e.class, gbe.a);
        h94Var.a(y3e.class, jbe.a);
        h94Var.a(lof.class, oze.a);
        h94Var.a(mnf.class, vhe.a);
        h94Var.a(bof.class, wne.a);
        h94Var.a(xnf.class, qne.a);
        h94Var.a(qnf.class, cke.a);
        h94Var.a(hof.class, ize.a);
        h94Var.a(eof.class, dze.a);
        h94Var.a(oof.class, tze.a);
        h94Var.a(unf.class, ile.a);
        h94Var.a(yof.class, c3f.a);
        h94Var.a(wof.class, g3f.a);
        h94Var.a(lvc.class, w2f.a);
        h94Var.a(rlf.class, b0f.a);
        h94Var.a(yaf.class, mle.a);
        h94Var.a(rbf.class, fme.a);
        h94Var.a(t3f.class, wce.a);
        h94Var.a(x9f.class, ske.a);
        h94Var.a(jbf.class, vle.a);
        h94Var.a(y8f.class, yie.a);
        h94Var.a(d8f.class, die.a);
        h94Var.a(k8f.class, hie.a);
        h94Var.a(a8f.class, aie.a);
        h94Var.a(q8f.class, nie.a);
        h94Var.a(zdf.class, lne.a);
        h94Var.a(tdf.class, ine.a);
        h94Var.a(zyd.class, f5e.a);
        h94Var.a(anf.class, m1f.a);
        h94Var.a(gnf.class, x1f.a);
        h94Var.a(dnf.class, r1f.a);
        h94Var.a(o3f.class, mce.a);
        h94Var.a(o6f.class, kge.a);
        h94Var.a(j6f.class, gge.a);
        h94Var.a(f6f.class, age.a);
        h94Var.a(sef.class, bpe.a);
        h94Var.a(dff.class, ope.a);
        h94Var.a(kx6.class, ipe.a);
        h94Var.a(w0e.class, o7e.a);
        h94Var.a(r0e.class, u7e.a);
        h94Var.a(tff.class, iqe.a);
        h94Var.a(hgf.class, ase.a);
        h94Var.a(xff.class, oqe.a);
        h94Var.a(cgf.class, tqe.a);
        h94Var.a(c2e.class, l8e.a);
        h94Var.a(x1e.class, q8e.a);
        h94Var.a(amf.class, m0f.a);
        h94Var.a(wlf.class, g0f.a);
        h94Var.a(vmf.class, y0f.a);
        h94Var.a(ymf.class, i1f.a);
        h94Var.a(phf.class, rte.a);
        h94Var.a(mif.class, kue.a);
        h94Var.a(vhf.class, xte.a);
        h94Var.a(iif.class, eue.a);
        h94Var.a(d3e.class, z9e.a);
        h94Var.a(b3e.class, fae.a);
        h94Var.a(baf.class, xke.a);
        h94Var.a(i9f.class, ike.a);
        h94Var.a(jgf.class, fse.a);
        h94Var.a(tgf.class, qse.a);
        h94Var.a(ngf.class, jse.a);
        h94Var.a(m2e.class, z8e.a);
        h94Var.a(g2e.class, d9e.a);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final int b1(ew4 ew4Var) {
        return 1;
    }

    public final java.lang.Object d(defpackage.jq4 r8, defpackage.w03 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4g.d(jq4, w03):java.lang.Object");
    }

    @Override
    public final Object mo4get() {
        return lac.a;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        b50 b50Var;
        if (i == 6) {
            b50Var = b50.l;
        } else if (i > i2) {
            b50Var = b50.i;
        } else if (i < i2) {
            b50Var = b50.j;
        } else {
            b50Var = b50.k;
        }
        b50Var.h(shortBuffer, i, shortBuffer2, i2);
    }

    @Override
    public final void n0() {
        byte b2 = this.a;
    }

    @Override
    public final int o(int i, int i2, int i3) {
        b50 b50Var;
        if (i2 == 6) {
            b50Var = b50.l;
        } else if (i2 > i3) {
            b50Var = b50.i;
        } else if (i2 < i3) {
            b50Var = b50.j;
        } else {
            b50Var = b50.k;
        }
        return b50Var.o(i, i2, i3);
    }

    @Override
    public final void onFailure(Exception exc) {
        pa5 pa5Var = ys7.e;
        if (Log.isLoggable(pa5Var.b, 6)) {
            String str = pa5Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final boolean s(ew4 ew4Var) {
        return false;
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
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
    public final void w0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                Object i = pp2Var.i(new kg9(om0.class, Executor.class));
                i.getClass();
                return new lb4((Executor) i);
            default:
                ArrayList arrayList = new ArrayList(pp2Var.H(eud.class));
                mif.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, n67.e);
                return new fwe((Context) pp2Var.b(Context.class), (eud) arrayList.get(0));
        }
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    public e4g(byte b2) {
        this.a = b2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void z() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void onFirstFrameRendered() {
    }

    @Override
    public final void w() {
    }

    private final void j(TLRPC.User user) {
    }

    private final void k(TLRPC.User user) {
    }

    private final void l(TLRPC.User user) {
    }

    private final void t(Object obj) {
    }

    private final void v(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override
    public final void b(b1d b1dVar) {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void k0(z0d z0dVar) {
    }

    @Override
    public final void f(de7 de7Var, boolean z) {
    }

    @Override
    public final void n(int i, Serializable serializable) {
    }

    private final void e(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void g(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
