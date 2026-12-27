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
public class sr5 implements b23, n6f, ev2, fkg, t50, j81, fv2, oja, wn0, q9b, g60, w63, b07 {
    public static final sr5 a = new Object();
    public static final String[] b = new String[0];
    public static final sr5 c = new Object();
    public static final sr5 d = new Object();
    public static final sr5 e = new Object();
    public static final sr5 f = new Object();
    public static final sr5 h = new Object();
    public static final sr5 n = new Object();
    public static final sr5 r = new Object();
    public static final sr5 s = new Object();
    public static final sr5 w = new Object();
    public static final sr5 x = new Object();
    public static final sr5 y = new Object();

    public static MediaCodec g(dr drVar) {
        String str = ((g07) drVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int E1() {
        return 0;
    }

    @Override
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            po6.j("Illegal use of PassThroughAudioResampler");
        }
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
    public final void a(String str) {
        if (a41.a) {
            mk4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final c07 b(dr drVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(drVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) drVar.d;
            if (surface == null && ((g07) drVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) drVar.b, surface, (MediaCrypto) drVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new x0c(mediaCodec, (lv6) drVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public final void c(ia4 ia4Var) {
        ia4Var.c(lhh.class, jsg.a);
        ia4Var.c(toh.class, z9h.a);
        ia4Var.c(ohh.class, msg.a);
        ia4Var.c(vhh.class, ysg.a);
        ia4Var.c(qhh.class, ssg.a);
        ia4Var.c(thh.class, ctg.a);
        ia4Var.c(odh.class, elg.a);
        ia4Var.c(ldh.class, zkg.a);
        ia4Var.c(ufh.class, hqg.a);
        ia4Var.c(rnh.class, r7h.a);
        ia4Var.c(jdh.class, tkg.a);
        ia4Var.c(hdh.class, okg.a);
        ia4Var.c(ekh.class, e0h.a);
        ia4Var.c(xph.class, xog.a);
        ia4Var.c(jfh.class, jpg.a);
        ia4Var.c(bfh.class, rog.a);
        ia4Var.c(fkh.class, k0h.a);
        ia4Var.c(onh.class, e7h.a);
        ia4Var.c(pnh.class, i7h.a);
        ia4Var.c(mnh.class, a7h.a);
        ia4Var.c(dih.class, pug.a);
        ia4Var.c(vph.class, qgg.a);
        ia4Var.c(eih.class, tug.a);
        ia4Var.c(skh.class, x1h.a);
        ia4Var.c(hlh.class, h2h.a);
        ia4Var.c(vkh.class, e2h.a);
        ia4Var.c(ukh.class, b2h.a);
        ia4Var.c(ulh.class, h4h.a);
        ia4Var.c(wlh.class, m4h.a);
        ia4Var.c(zlh.class, t4h.a);
        ia4Var.c(xlh.class, o4h.a);
        ia4Var.c(cih.class, lug.a);
        ia4Var.c(amh.class, z4h.a);
        ia4Var.c(cmh.class, b5h.a);
        ia4Var.c(dmh.class, f5h.a);
        ia4Var.c(fmh.class, k5h.a);
        ia4Var.c(lmh.class, x5h.a);
        ia4Var.c(jmh.class, b6h.a);
        ia4Var.c(tlh.class, g3h.a);
        ia4Var.c(cgh.class, grg.a);
        ia4Var.c(qlh.class, q3h.a);
        ia4Var.c(olh.class, k3h.a);
        ia4Var.c(rlh.class, d4h.a);
        ia4Var.c(qnh.class, m7h.a);
        ia4Var.c(cph.class, tah.a);
        ia4Var.c(hch.class, gig.a);
        ia4Var.c(bch.class, jhg.a);
        ia4Var.c(mbh.class, bhg.a);
        ia4Var.c(fch.class, ohg.a);
        ia4Var.c(nch.class, tig.a);
        ia4Var.c(jch.class, nig.a);
        ia4Var.c(pch.class, zig.a);
        ia4Var.c(sch.class, fjg.a);
        ia4Var.c(uch.class, kjg.a);
        ia4Var.c(wch.class, rjg.a);
        ia4Var.c(ych.class, vjg.a);
        ia4Var.c(u5g.class, ufg.a);
        ia4Var.c(cq2.class, ggg.a);
        ia4Var.c(a6g.class, bgg.a);
        ia4Var.c(yfh.class, wqg.a);
        ia4Var.c(qdh.class, klg.a);
        ia4Var.c(kwf.class, p6g.a);
        ia4Var.c(ewf.class, u6g.a);
        ia4Var.c(weh.class, tng.a);
        ia4Var.c(twf.class, a7g.a);
        ia4Var.c(pwf.class, f7g.a);
        ia4Var.c(szf.class, f9g.a);
        ia4Var.c(vyf.class, i9g.a);
        ia4Var.c(exf.class, j7g.a);
        ia4Var.c(ywf.class, o7g.a);
        ia4Var.c(v0g.class, jag.a);
        ia4Var.c(s0g.class, yag.a);
        ia4Var.c(s1g.class, ubg.a);
        ia4Var.c(l1g.class, zbg.a);
        ia4Var.c(o5g.class, ifg.a);
        ia4Var.c(w4g.class, ofg.a);
        ia4Var.c(e2g.class, fcg.a);
        ia4Var.c(y1g.class, lcg.a);
        ia4Var.c(p2g.class, qcg.a);
        ia4Var.c(i2g.class, xdg.a);
        ia4Var.c(nph.class, a8h.a);
        ia4Var.c(eph.class, plg.a);
        ia4Var.c(jph.class, fug.a);
        ia4Var.c(iph.class, ytg.a);
        ia4Var.c(gph.class, bpg.a);
        ia4Var.c(mph.class, y7h.a);
        ia4Var.c(kph.class, w7h.a);
        ia4Var.c(oph.class, l8h.a);
        ia4Var.c(hph.class, nqg.a);
        ia4Var.c(uph.class, abh.a);
        ia4Var.c(sph.class, ebh.a);
        ia4Var.c(qph.class, wah.a);
        ia4Var.c(tnh.class, p8h.a);
        ia4Var.c(wfh.class, sqg.a);
        ia4Var.c(egh.class, lrg.a);
        ia4Var.c(lbh.class, vgg.a);
        ia4Var.c(kfh.class, opg.a);
        ia4Var.c(agh.class, arg.a);
        ia4Var.c(yeh.class, kog.a);
        ia4Var.c(vdh.class, cmg.a);
        ia4Var.c(xdh.class, img.a);
        ia4Var.c(sdh.class, xlg.a);
        ia4Var.c(aeh.class, omg.a);
        ia4Var.c(vch.class, vtg.a);
        ia4Var.c(yhh.class, gtg.a);
        ia4Var.c(yvf.class, l6g.a);
        ia4Var.c(xoh.class, jah.a);
        ia4Var.c(aph.class, pah.a);
        ia4Var.c(yoh.class, mah.a);
        ia4Var.c(ibh.class, lgg.a);
        ia4Var.c(nmf.class, kkg.a);
        ia4Var.c(ddh.class, ekg.a);
        ia4Var.c(bdh.class, zjg.a);
        ia4Var.c(zjh.class, ozg.a);
        ia4Var.c(ckh.class, yzg.a);
        ia4Var.c(bkh.class, uzg.a);
        ia4Var.c(qyf.class, u8g.a);
        ia4Var.c(f46.class, b9g.a);
        ia4Var.c(hkh.class, n0h.a);
        ia4Var.c(lkh.class, c1h.a);
        ia4Var.c(ikh.class, s0h.a);
        ia4Var.c(kkh.class, y0h.a);
        ia4Var.c(c0g.class, n9g.a);
        ia4Var.c(yzf.class, t9g.a);
        ia4Var.c(znh.class, h9h.a);
        ia4Var.c(ynh.class, e9h.a);
        ia4Var.c(uoh.class, cah.a);
        ia4Var.c(voh.class, gah.a);
        ia4Var.c(ilh.class, o2h.a);
        ia4Var.c(nlh.class, c3h.a);
        ia4Var.c(klh.class, s2h.a);
        ia4Var.c(llh.class, w2h.a);
        ia4Var.c(ofh.class, bqg.a);
        ia4Var.c(e1g.class, fbg.a);
        ia4Var.c(z0g.class, lbg.a);
        ia4Var.c(mfh.class, vpg.a);
        ia4Var.c(dfh.class, fpg.a);
        ia4Var.c(nkh.class, h1h.a);
        ia4Var.c(rkh.class, s1h.a);
        ia4Var.c(pkh.class, o1h.a);
        ia4Var.c(o0g.class, w9g.a);
        ia4Var.c(k0g.class, dag.a);
        ia4Var.c(kjh.class, ixg.a);
        ia4Var.c(mjh.class, mxg.a);
        ia4Var.c(njh.class, qxg.a);
        ia4Var.c(xxf.class, c8g.a);
        ia4Var.c(rxf.class, h8g.a);
        ia4Var.c(vih.class, twg.a);
        ia4Var.c(wih.class, ywg.a);
        ia4Var.c(jjh.class, exg.a);
        ia4Var.c(mxf.class, s7g.a);
        ia4Var.c(hxf.class, x7g.a);
        ia4Var.c(pjh.class, vxg.a);
        ia4Var.c(qjh.class, xxg.a);
        ia4Var.c(sjh.class, byg.a);
        ia4Var.c(tjh.class, eyg.a);
        ia4Var.c(gyf.class, l8g.a);
        ia4Var.c(y9.class, q8g.a);
        ia4Var.c(vnh.class, v8h.a);
        ia4Var.c(unh.class, x8h.a);
        ia4Var.c(ggh.class, qrg.a);
        ia4Var.c(lgh.class, asg.a);
        ia4Var.c(igh.class, vrg.a);
        ia4Var.c(ngh.class, esg.a);
        ia4Var.c(mmh.class, f6h.a);
        ia4Var.c(omh.class, k6h.a);
        ia4Var.c(n3g.class, neg.a);
        ia4Var.c(g3g.class, reg.a);
        ia4Var.c(aoh.class, l9h.a);
        ia4Var.c(gmh.class, n5h.a);
        ia4Var.c(imh.class, s5h.a);
        ia4Var.c(a3g.class, ceg.a);
        ia4Var.c(t2g.class, geg.a);
        ia4Var.c(wnh.class, a9h.a);
        ia4Var.c(tih.class, dvg.a);
        ia4Var.c(sih.class, owg.a);
        ia4Var.c(nih.class, cwg.a);
        ia4Var.c(mih.class, wvg.a);
        ia4Var.c(pih.class, fwg.a);
        ia4Var.c(qih.class, kwg.a);
        ia4Var.c(lih.class, svg.a);
        ia4Var.c(gih.class, yug.a);
        ia4Var.c(jih.class, ovg.a);
        ia4Var.c(iih.class, jvg.a);
        ia4Var.c(wjh.class, gzg.a);
        ia4Var.c(jeh.class, ing.a);
        ia4Var.c(vjh.class, yyg.a);
        ia4Var.c(yjh.class, jzg.a);
        ia4Var.c(geh.class, eng.a);
        ia4Var.c(meh.class, nng.a);
        ia4Var.c(snh.class, n8h.a);
        ia4Var.c(qmh.class, o6h.a);
        ia4Var.c(goh.class, w9h.a);
        ia4Var.c(enh.class, x6h.a);
        ia4Var.c(bnh.class, r6h.a);
        ia4Var.c(doh.class, p9h.a);
        ia4Var.c(p4g.class, veg.a);
        ia4Var.c(f4g.class, cfg.a);
        ia4Var.c(eoh.class, s9h.a);
        ia4Var.c(eeh.class, umg.a);
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final List d(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (qu2 qu2Var : componentRegistrar.getComponents()) {
            String str = qu2Var.a;
            if (str != null) {
                eb2 eb2Var = new eb2(str, qu2Var, (byte) 9);
                Set set = qu2Var.b;
                Set set2 = qu2Var.c;
                byte b2 = qu2Var.d;
                boolean z = qu2Var.e;
                qu2Var = new qu2(str, set, set2, b2, z ? 1 : 0, eb2Var, qu2Var.g);
            }
            arrayList.add(qu2Var);
        }
        return arrayList;
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override
    public final void f(String str, Throwable th) {
        mk4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public Signature[] h(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean i(CharSequence charSequence) {
        return false;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final float o1() {
        return 0.0f;
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final String[] v() {
        return b;
    }

    @Override
    public final Object x(jq2 jq2Var) {
        return new cc6((zhg) jq2Var.a(zhg.class), (lc4) jq2Var.a(lc4.class));
    }

    @Override
    public final int z0() {
        return 0;
    }

    @Override
    public final pmg zzb(Class cls) {
        if (ydg.class.isAssignableFrom(cls)) {
            try {
                return (pmg) ydg.h(cls.asSubclass(ydg.class)).d(3);
            } catch (Exception e2) {
                zwd.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        po6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return ydg.class.isAssignableFrom(cls);
    }
}
