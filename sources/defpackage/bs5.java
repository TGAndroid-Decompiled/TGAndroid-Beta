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
public class bs5 implements j23, hnd, mv2, z0f, v50, p81, nv2, wja, ao0, x9b, i60, e73, j07 {
    public static final bs5 a = new Object();
    public static final String[] b = new String[0];
    public static final bs5 c = new Object();
    public static final bs5 d = new Object();
    public static final bs5 e = new Object();
    public static final bs5 f = new Object();
    public static final bs5 h = new Object();
    public static final bs5 n = new Object();
    public static final bs5 r = new Object();
    public static final bs5 s = new Object();
    public static final bs5 w = new Object();
    public static final bs5 x = new Object();
    public static final bs5 y = new Object();

    public static MediaCodec g(fr frVar) {
        String str = ((o07) frVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int B1() {
        return 0;
    }

    @Override
    public final int F0() {
        return 0;
    }

    @Override
    public final String[] I() {
        return b;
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
            wo6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final void a(String str) {
        if (g41.a) {
            tk4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final k07 b(fr frVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(frVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) frVar.d;
            if (surface == null && ((o07) frVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) frVar.b, surface, (MediaCrypto) frVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new e1c(mediaCodec, (sv6) frVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public final void c(oa4 oa4Var) {
        oa4Var.c(fyf.class, d9f.a);
        oa4Var.c(n5g.class, tqf.a);
        oa4Var.c(iyf.class, g9f.a);
        oa4Var.c(oyf.class, s9f.a);
        oa4Var.c(ptf.class, m9f.a);
        oa4Var.c(myf.class, w9f.a);
        oa4Var.c(iuf.class, y1f.a);
        oa4Var.c(fuf.class, t1f.a);
        oa4Var.c(owf.class, b7f.a);
        oa4Var.c(l4g.class, kof.a);
        oa4Var.c(duf.class, n1f.a);
        oa4Var.c(buf.class, i1f.a);
        oa4Var.c(y0g.class, ygf.a);
        oa4Var.c(r6g.class, r5f.a);
        oa4Var.c(dwf.class, d6f.a);
        oa4Var.c(vvf.class, l5f.a);
        oa4Var.c(z0g.class, ehf.a);
        oa4Var.c(i4g.class, xnf.a);
        oa4Var.c(j4g.class, cof.a);
        oa4Var.c(g4g.class, unf.a);
        oa4Var.c(xyf.class, jbf.a);
        oa4Var.c(p6g.class, kxe.a);
        oa4Var.c(yyf.class, nbf.a);
        oa4Var.c(m1g.class, rif.a);
        oa4Var.c(b2g.class, bjf.a);
        oa4Var.c(p1g.class, yif.a);
        oa4Var.c(o1g.class, vif.a);
        oa4Var.c(o2g.class, blf.a);
        oa4Var.c(q2g.class, glf.a);
        oa4Var.c(t2g.class, nlf.a);
        oa4Var.c(r2g.class, ilf.a);
        oa4Var.c(wyf.class, fbf.a);
        oa4Var.c(u2g.class, tlf.a);
        oa4Var.c(w2g.class, vlf.a);
        oa4Var.c(x2g.class, zlf.a);
        oa4Var.c(z2g.class, emf.a);
        oa4Var.c(f3g.class, rmf.a);
        oa4Var.c(d3g.class, vmf.a);
        oa4Var.c(n2g.class, akf.a);
        oa4Var.c(wwf.class, a8f.a);
        oa4Var.c(k2g.class, kkf.a);
        oa4Var.c(i2g.class, ekf.a);
        oa4Var.c(l2g.class, xkf.a);
        oa4Var.c(k4g.class, gof.a);
        oa4Var.c(w5g.class, nrf.a);
        oa4Var.c(btf.class, aze.a);
        oa4Var.c(vsf.class, dye.a);
        oa4Var.c(gsf.class, vxe.a);
        oa4Var.c(zsf.class, iye.a);
        oa4Var.c(htf.class, nze.a);
        oa4Var.c(dtf.class, hze.a);
        oa4Var.c(jtf.class, tze.a);
        oa4Var.c(mtf.class, zze.a);
        oa4Var.c(otf.class, e0f.a);
        oa4Var.c(qtf.class, l0f.a);
        oa4Var.c(stf.class, p0f.a);
        oa4Var.c(ome.class, owe.a);
        oa4Var.c(ane.class, axe.a);
        oa4Var.c(kq2.class, vwe.a);
        oa4Var.c(swf.class, q7f.a);
        oa4Var.c(kuf.class, e2f.a);
        oa4Var.c(cde.class, jne.a);
        oa4Var.c(wce.class, one.a);
        oa4Var.c(qvf.class, n4f.a);
        oa4Var.c(mde.class, une.a);
        oa4Var.c(hde.class, zne.a);
        oa4Var.c(mge.class, zpe.a);
        oa4Var.c(pfe.class, cqe.a);
        oa4Var.c(xde.class, doe.a);
        oa4Var.c(rde.class, ioe.a);
        oa4Var.c(phe.class, dre.a);
        oa4Var.c(mhe.class, sre.a);
        oa4Var.c(mie.class, ose.a);
        oa4Var.c(fie.class, tse.a);
        oa4Var.c(ime.class, cwe.a);
        oa4Var.c(qle.class, iwe.a);
        oa4Var.c(yie.class, zse.a);
        oa4Var.c(sie.class, fte.a);
        oa4Var.c(jje.class, kte.a);
        oa4Var.c(cje.class, rue.a);
        oa4Var.c(h6g.class, tof.a);
        oa4Var.c(y5g.class, j2f.a);
        oa4Var.c(d6g.class, zaf.a);
        oa4Var.c(c6g.class, saf.a);
        oa4Var.c(a6g.class, v5f.a);
        oa4Var.c(g6g.class, rof.a);
        oa4Var.c(e6g.class, pof.a);
        oa4Var.c(i6g.class, epf.a);
        oa4Var.c(b6g.class, h7f.a);
        oa4Var.c(o6g.class, urf.a);
        oa4Var.c(m6g.class, yrf.a);
        oa4Var.c(k6g.class, qrf.a);
        oa4Var.c(n4g.class, jpf.a);
        oa4Var.c(qwf.class, m7f.a);
        oa4Var.c(ywf.class, f8f.a);
        oa4Var.c(fsf.class, pxe.a);
        oa4Var.c(ewf.class, i6f.a);
        oa4Var.c(uwf.class, u7f.a);
        oa4Var.c(svf.class, e5f.a);
        oa4Var.c(puf.class, w2f.a);
        oa4Var.c(ruf.class, c3f.a);
        oa4Var.c(muf.class, r2f.a);
        oa4Var.c(uuf.class, i3f.a);
        oa4Var.c(tyf.class, paf.a);
        oa4Var.c(ryf.class, aaf.a);
        oa4Var.c(qce.class, fne.a);
        oa4Var.c(r5g.class, drf.a);
        oa4Var.c(u5g.class, irf.a);
        oa4Var.c(s5g.class, frf.a);
        oa4Var.c(csf.class, fxe.a);
        oa4Var.c(ztf.class, e1f.a);
        oa4Var.c(wtf.class, y0f.a);
        oa4Var.c(g3e.class, t0f.a);
        oa4Var.c(t0g.class, igf.a);
        oa4Var.c(w0g.class, sgf.a);
        oa4Var.c(v0g.class, ogf.a);
        oa4Var.c(kfe.class, ope.a);
        oa4Var.c(efe.class, vpe.a);
        oa4Var.c(b1g.class, hhf.a);
        oa4Var.c(f1g.class, whf.a);
        oa4Var.c(c1g.class, mhf.a);
        oa4Var.c(e1g.class, shf.a);
        oa4Var.c(wge.class, hqe.a);
        oa4Var.c(sge.class, nqe.a);
        oa4Var.c(t4g.class, bqf.a);
        oa4Var.c(s4g.class, ypf.a);
        oa4Var.c(o5g.class, wqf.a);
        oa4Var.c(p5g.class, arf.a);
        oa4Var.c(c2g.class, ijf.a);
        oa4Var.c(h2g.class, wjf.a);
        oa4Var.c(e2g.class, mjf.a);
        oa4Var.c(f2g.class, qjf.a);
        oa4Var.c(iwf.class, v6f.a);
        oa4Var.c(yhe.class, zre.a);
        oa4Var.c(the.class, fse.a);
        oa4Var.c(gwf.class, p6f.a);
        oa4Var.c(xvf.class, z5f.a);
        oa4Var.c(h1g.class, bif.a);
        oa4Var.c(l1g.class, mif.a);
        oa4Var.c(j1g.class, iif.a);
        oa4Var.c(ihe.class, qqe.a);
        oa4Var.c(ehe.class, xqe.a);
        oa4Var.c(e0g.class, cef.a);
        oa4Var.c(g0g.class, gef.a);
        oa4Var.c(h0g.class, kef.a);
        oa4Var.c(w9.class, woe.a);
        oa4Var.c(lee.class, bpe.a);
        oa4Var.c(pzf.class, ndf.a);
        oa4Var.c(qzf.class, sdf.a);
        oa4Var.c(d0g.class, ydf.a);
        oa4Var.c(fee.class, moe.a);
        oa4Var.c(aee.class, roe.a);
        oa4Var.c(j0g.class, pef.a);
        oa4Var.c(k0g.class, ref.a);
        oa4Var.c(m0g.class, vef.a);
        oa4Var.c(n0g.class, yef.a);
        oa4Var.c(afe.class, fpe.a);
        oa4Var.c(uee.class, kpe.a);
        oa4Var.c(p4g.class, ppf.a);
        oa4Var.c(o4g.class, rpf.a);
        oa4Var.c(axf.class, k8f.a);
        oa4Var.c(fxf.class, u8f.a);
        oa4Var.c(cxf.class, p8f.a);
        oa4Var.c(hxf.class, y8f.a);
        oa4Var.c(g3g.class, zmf.a);
        oa4Var.c(i3g.class, dnf.a);
        oa4Var.c(hke.class, hve.a);
        oa4Var.c(ake.class, lve.a);
        oa4Var.c(u4g.class, fqf.a);
        oa4Var.c(a3g.class, hmf.a);
        oa4Var.c(c3g.class, mmf.a);
        oa4Var.c(uje.class, wue.a);
        oa4Var.c(nje.class, ave.a);
        oa4Var.c(q4g.class, upf.a);
        oa4Var.c(nzf.class, xbf.a);
        oa4Var.c(mzf.class, idf.a);
        oa4Var.c(hzf.class, wcf.a);
        oa4Var.c(gzf.class, qcf.a);
        oa4Var.c(jzf.class, zcf.a);
        oa4Var.c(kzf.class, edf.a);
        oa4Var.c(fzf.class, mcf.a);
        oa4Var.c(azf.class, sbf.a);
        oa4Var.c(dzf.class, icf.a);
        oa4Var.c(czf.class, dcf.a);
        oa4Var.c(q0g.class, agf.a);
        oa4Var.c(mte.class, c4f.a);
        oa4Var.c(p0g.class, sff.a);
        oa4Var.c(s0g.class, dgf.a);
        oa4Var.c(avf.class, y3f.a);
        oa4Var.c(fvf.class, h4f.a);
        oa4Var.c(m4g.class, gpf.a);
        oa4Var.c(k3g.class, hnf.a);
        oa4Var.c(a5g.class, qqf.a);
        oa4Var.c(y3g.class, rnf.a);
        oa4Var.c(v3g.class, lnf.a);
        oa4Var.c(x4g.class, jqf.a);
        oa4Var.c(jle.class, pve.a);
        oa4Var.c(zke.class, wve.a);
        oa4Var.c(y4g.class, mqf.a);
        oa4Var.c(yuf.class, o3f.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (yu2 yu2Var : componentRegistrar.getComponents()) {
            String str = yu2Var.a;
            if (str != null) {
                lb2 lb2Var = new lb2(str, yu2Var, (byte) 9);
                Set set = yu2Var.b;
                Set set2 = yu2Var.c;
                byte b2 = yu2Var.d;
                boolean z = yu2Var.e;
                yu2Var = new yu2(str, set, set2, b2, z ? 1 : 0, lb2Var, yu2Var.g);
            }
            arrayList.add(yu2Var);
        }
        return arrayList;
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final void f(String str, Throwable th) {
        tk4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final StackTraceElement[] h(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final int i() {
        return 0;
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean k(CharSequence charSequence) {
        return false;
    }

    @Override
    public final int k0() {
        return 0;
    }

    @Override
    public final float l1() {
        return 0.0f;
    }

    @Override
    public final int m1() {
        return 0;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        return new kc6((tye) rq2Var.a(tye.class), (sc4) rq2Var.a(sc4.class));
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final j3f zzb(Class cls) {
        if (sue.class.isAssignableFrom(cls)) {
            try {
                return (j3f) sue.h(cls.asSubclass(sue.class)).d(3);
            } catch (Exception e2) {
                w5c.i("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        wo6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return sue.class.isAssignableFrom(cls);
    }
}
