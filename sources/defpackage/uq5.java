package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import android.webkit.WebView;
import com.google.firebase.components.ComponentRegistrar;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
public class uq5 implements h13, skd, ju2, lye, v40, p71, ku2, hia, zm0, a8b, i50, a63, yy6 {
    public static final uq5 a = new Object();
    public static final String[] b = new String[0];
    public static final uq5 c = new Object();
    public static final uq5 d = new Object();
    public static final uq5 e = new Object();
    public static final uq5 f = new Object();
    public static final uq5 h = new Object();
    public static final uq5 n = new Object();
    public static final uq5 r = new Object();
    public static final uq5 s = new Object();
    public static final uq5 w = new Object();
    public static final uq5 x = new Object();
    public static final uq5 y = new Object();

    public static MediaCodec h(fq fqVar) {
        String str = ((dz6) fqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int C1() {
        return 0;
    }

    @Override
    public final int G0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            nn6.k("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final void a(String str) {
        if (g31.a) {
            pj4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final zy6 b(fq fqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = h(fqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) fqVar.d;
            if (surface == null && ((dz6) fqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) fqVar.b, surface, (MediaCrypto) fqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new czb(mediaCodec, (iu6) fqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public final void c(h94 h94Var) {
        h94Var.a(svf.class, q6f.a);
        h94Var.a(b3g.class, gof.a);
        h94Var.a(vvf.class, t6f.a);
        h94Var.a(bwf.class, f7f.a);
        h94Var.a(crf.class, z6f.a);
        h94Var.a(zvf.class, j7f.a);
        h94Var.a(vrf.class, kze.a);
        h94Var.a(srf.class, fze.a);
        h94Var.a(buf.class, o4f.a);
        h94Var.a(z1g.class, xlf.a);
        h94Var.a(qrf.class, zye.a);
        h94Var.a(orf.class, uye.a);
        h94Var.a(lyf.class, lef.a);
        h94Var.a(f4g.class, e3f.a);
        h94Var.a(qtf.class, q3f.a);
        h94Var.a(itf.class, y2f.a);
        h94Var.a(myf.class, ref.a);
        h94Var.a(w1g.class, klf.a);
        h94Var.a(x1g.class, plf.a);
        h94Var.a(u1g.class, hlf.a);
        h94Var.a(kwf.class, w8f.a);
        h94Var.a(d4g.class, wue.a);
        h94Var.a(lwf.class, a9f.a);
        h94Var.a(zyf.class, egf.a);
        h94Var.a(pzf.class, ogf.a);
        h94Var.a(czf.class, lgf.a);
        h94Var.a(bzf.class, igf.a);
        h94Var.a(c0g.class, oif.a);
        h94Var.a(e0g.class, tif.a);
        h94Var.a(h0g.class, ajf.a);
        h94Var.a(f0g.class, vif.a);
        h94Var.a(jwf.class, s8f.a);
        h94Var.a(i0g.class, gjf.a);
        h94Var.a(k0g.class, ijf.a);
        h94Var.a(l0g.class, mjf.a);
        h94Var.a(n0g.class, rjf.a);
        h94Var.a(t0g.class, ekf.a);
        h94Var.a(r0g.class, ikf.a);
        h94Var.a(b0g.class, nhf.a);
        h94Var.a(juf.class, n5f.a);
        h94Var.a(yzf.class, xhf.a);
        h94Var.a(wzf.class, rhf.a);
        h94Var.a(zzf.class, kif.a);
        h94Var.a(y1g.class, tlf.a);
        h94Var.a(k3g.class, apf.a);
        h94Var.a(oqf.class, mwe.a);
        h94Var.a(iqf.class, pve.a);
        h94Var.a(tpf.class, hve.a);
        h94Var.a(mqf.class, uve.a);
        h94Var.a(uqf.class, zwe.a);
        h94Var.a(qqf.class, twe.a);
        h94Var.a(wqf.class, fxe.a);
        h94Var.a(zqf.class, lxe.a);
        h94Var.a(brf.class, qxe.a);
        h94Var.a(drf.class, xxe.a);
        h94Var.a(frf.class, bye.a);
        h94Var.a(yje.class, zte.a);
        h94Var.a(kke.class, mue.a);
        h94Var.a(ip2.class, gue.a);
        h94Var.a(fuf.class, d5f.a);
        h94Var.a(xrf.class, qze.a);
        h94Var.a(nae.class, uke.a);
        h94Var.a(hae.class, zke.a);
        h94Var.a(dtf.class, z1f.a);
        h94Var.a(wae.class, fle.a);
        h94Var.a(sae.class, kle.a);
        h94Var.a(vde.class, kne.a);
        h94Var.a(yce.class, nne.a);
        h94Var.a(hbe.class, ole.a);
        h94Var.a(bbe.class, tle.a);
        h94Var.a(zee.class, ooe.a);
        h94Var.a(wee.class, dpe.a);
        h94Var.a(wfe.class, zpe.a);
        h94Var.a(pfe.class, eqe.a);
        h94Var.a(sje.class, nte.a);
        h94Var.a(aje.class, tte.a);
        h94Var.a(ige.class, kqe.a);
        h94Var.a(cge.class, qqe.a);
        h94Var.a(tge.class, vqe.a);
        h94Var.a(mge.class, cse.a);
        h94Var.a(v3g.class, gmf.a);
        h94Var.a(m3g.class, vze.a);
        h94Var.a(r3g.class, m8f.a);
        h94Var.a(q3g.class, f8f.a);
        h94Var.a(o3g.class, i3f.a);
        h94Var.a(u3g.class, emf.a);
        h94Var.a(s3g.class, cmf.a);
        h94Var.a(w3g.class, rmf.a);
        h94Var.a(p3g.class, u4f.a);
        h94Var.a(c4g.class, hpf.a);
        h94Var.a(a4g.class, lpf.a);
        h94Var.a(y3g.class, dpf.a);
        h94Var.a(b2g.class, wmf.a);
        h94Var.a(duf.class, z4f.a);
        h94Var.a(luf.class, s5f.a);
        h94Var.a(spf.class, bve.a);
        h94Var.a(rtf.class, v3f.a);
        h94Var.a(huf.class, h5f.a);
        h94Var.a(ftf.class, r2f.a);
        h94Var.a(csf.class, i0f.a);
        h94Var.a(esf.class, o0f.a);
        h94Var.a(zrf.class, d0f.a);
        h94Var.a(hsf.class, u0f.a);
        h94Var.a(gwf.class, c8f.a);
        h94Var.a(ewf.class, n7f.a);
        h94Var.a(bae.class, qke.a);
        h94Var.a(f3g.class, qof.a);
        h94Var.a(i3g.class, vof.a);
        h94Var.a(g3g.class, sof.a);
        h94Var.a(ppf.class, rue.a);
        h94Var.a(mrf.class, qye.a);
        h94Var.a(jrf.class, kye.a);
        h94Var.a(s0e.class, fye.a);
        h94Var.a(gyf.class, vdf.a);
        h94Var.a(jyf.class, fef.a);
        h94Var.a(iyf.class, bef.a);
        h94Var.a(tce.class, zme.a);
        h94Var.a(nce.class, gne.a);
        h94Var.a(oyf.class, uef.a);
        h94Var.a(syf.class, jff.a);
        h94Var.a(pyf.class, zef.a);
        h94Var.a(ryf.class, fff.a);
        h94Var.a(gee.class, sne.a);
        h94Var.a(bee.class, yne.a);
        h94Var.a(h2g.class, onf.a);
        h94Var.a(g2g.class, lnf.a);
        h94Var.a(c3g.class, jof.a);
        h94Var.a(d3g.class, nof.a);
        h94Var.a(qzf.class, vgf.a);
        h94Var.a(vzf.class, jhf.a);
        h94Var.a(szf.class, zgf.a);
        h94Var.a(tzf.class, dhf.a);
        h94Var.a(vtf.class, i4f.a);
        h94Var.a(ife.class, kpe.a);
        h94Var.a(dfe.class, qpe.a);
        h94Var.a(ttf.class, c4f.a);
        h94Var.a(ktf.class, m3f.a);
        h94Var.a(uyf.class, off.a);
        h94Var.a(yyf.class, zff.a);
        h94Var.a(wyf.class, vff.a);
        h94Var.a(see.class, boe.a);
        h94Var.a(oee.class, ioe.a);
        h94Var.a(rxf.class, pbf.a);
        h94Var.a(txf.class, tbf.a);
        h94Var.a(uxf.class, xbf.a);
        h94Var.a(w9.class, hme.a);
        h94Var.a(ube.class, mme.a);
        h94Var.a(cxf.class, abf.a);
        h94Var.a(dxf.class, fbf.a);
        h94Var.a(qxf.class, lbf.a);
        h94Var.a(pbe.class, xle.a);
        h94Var.a(kbe.class, cme.a);
        h94Var.a(wxf.class, ccf.a);
        h94Var.a(xxf.class, ecf.a);
        h94Var.a(zxf.class, icf.a);
        h94Var.a(ayf.class, lcf.a);
        h94Var.a(jce.class, qme.a);
        h94Var.a(dce.class, vme.a);
        h94Var.a(d2g.class, cnf.a);
        h94Var.a(c2g.class, enf.a);
        h94Var.a(nuf.class, x5f.a);
        h94Var.a(suf.class, h6f.a);
        h94Var.a(puf.class, c6f.a);
        h94Var.a(uuf.class, l6f.a);
        h94Var.a(u0g.class, mkf.a);
        h94Var.a(w0g.class, qkf.a);
        h94Var.a(rhe.class, sse.a);
        h94Var.a(khe.class, wse.a);
        h94Var.a(i2g.class, snf.a);
        h94Var.a(o0g.class, ujf.a);
        h94Var.a(q0g.class, zjf.a);
        h94Var.a(ehe.class, hse.a);
        h94Var.a(xge.class, lse.a);
        h94Var.a(e2g.class, hnf.a);
        h94Var.a(axf.class, k9f.a);
        h94Var.a(zwf.class, vaf.a);
        h94Var.a(uwf.class, jaf.a);
        h94Var.a(twf.class, daf.a);
        h94Var.a(wwf.class, maf.a);
        h94Var.a(xwf.class, raf.a);
        h94Var.a(swf.class, z9f.a);
        h94Var.a(nwf.class, f9f.a);
        h94Var.a(qwf.class, v9f.a);
        h94Var.a(pwf.class, q9f.a);
        h94Var.a(dyf.class, ndf.a);
        h94Var.a(xqe.class, o1f.a);
        h94Var.a(cyf.class, fdf.a);
        h94Var.a(fyf.class, qdf.a);
        h94Var.a(nsf.class, k1f.a);
        h94Var.a(ssf.class, t1f.a);
        h94Var.a(a2g.class, tmf.a);
        h94Var.a(y0g.class, ukf.a);
        h94Var.a(o2g.class, dof.a);
        h94Var.a(m1g.class, elf.a);
        h94Var.a(j1g.class, ykf.a);
        h94Var.a(l2g.class, wnf.a);
        h94Var.a(tie.class, ate.a);
        h94Var.a(jie.class, hte.a);
        h94Var.a(m2g.class, znf.a);
        h94Var.a(lsf.class, a1f.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (vt2 vt2Var : componentRegistrar.getComponents()) {
            String str = vt2Var.a;
            if (str != null) {
                oa2 oa2Var = new oa2(str, vt2Var, (byte) 9);
                Set set = vt2Var.b;
                Set set2 = vt2Var.c;
                byte b2 = vt2Var.d;
                boolean z = vt2Var.e;
                vt2Var = new vt2(str, set, set2, b2, z ? 1 : 0, oa2Var, vt2Var.g);
            }
            arrayList.add(vt2Var);
        }
        return arrayList;
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final void f(String str, Throwable th) {
        pj4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final StackTraceElement[] g(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final int j() {
        return 0;
    }

    public boolean k(CharSequence charSequence) {
        return false;
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final String[] s() {
        return b;
    }

    @Override
    public final Object x(pp2 pp2Var) {
        return new cb6((fwe) pp2Var.b(fwe.class), (mb4) pp2Var.b(mb4.class));
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final v0f zzb(Class cls) {
        if (dse.class.isAssignableFrom(cls)) {
            try {
                return (v0f) dse.h(cls.asSubclass(dse.class)).d(3);
            } catch (Exception e2) {
                nhc.k("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        nn6.k("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return dse.class.isAssignableFrom(cls);
    }
}
