package defpackage;

import android.graphics.RectF;
import android.text.style.CharacterStyle;
import android.webkit.WebView;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class bj5 implements tx2, l8g, ar2, vlh, z40, m50, v19, vnf, ocg, um0, rta, ac2, jx7, tl1 {
    public static bj5 I;
    public final byte a;
    public static final bj5 b = new bj5((byte) 1);
    public static final String[] c = new String[0];
    public static final bj5 d = new bj5((byte) 3);
    public static final bj5 e = new bj5((byte) 4);
    public static final bj5 f = new bj5((byte) 5);
    public static final bj5 h = new bj5((byte) 6);
    public static final bj5 n = new bj5((byte) 7);
    public static final bj5 r = new bj5((byte) 8);
    public static final bj5 s = new bj5((byte) 9);
    public static final bj5 w = new bj5((byte) 10);
    public static final bj5 x = new bj5((byte) 11);
    public static final bj5 y = new bj5((byte) 12);
    public static final bj5 H = new bj5((byte) 13);

    public bj5(byte b2) {
        this.a = b2;
    }

    public static byte[][] E(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static il0 z(byte[][] bArr, int i) {
        if (i >= 0) {
            long j = i << 1;
            long length = bArr[0].length + j;
            long length2 = bArr.length + j;
            if (length <= 2147483647L && length2 <= 2147483647L) {
                int i2 = (int) length2;
                il0 il0Var = new il0((int) length, i2);
                Arrays.fill(il0Var.d, 0);
                int i3 = (i2 - i) - 1;
                int i4 = 0;
                while (i4 < bArr.length) {
                    byte[] bArr2 = bArr[i4];
                    for (int i5 = 0; i5 < bArr[0].length; i5++) {
                        if (bArr2[i5] == 1) {
                            il0Var.d(i5 + i, i3);
                        }
                    }
                    i4++;
                    i3--;
                }
                return il0Var;
            }
            qf6.j(loa.k(i, "Margin too large: "));
            return null;
        }
        qf6.j(loa.k(i, "Negative margin is not allowed: "));
        return null;
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    public final void C(v44 v44Var) {
        v44Var.a(zii.class, yth.a);
        v44Var.a(gqi.class, obi.a);
        v44Var.a(cji.class, buh.a);
        v44Var.a(jji.class, nuh.a);
        v44Var.a(eji.class, huh.a);
        v44Var.a(hji.class, ruh.a);
        v44Var.a(dfi.class, umh.a);
        v44Var.a(afi.class, pmh.a);
        v44Var.a(ihi.class, wrh.a);
        v44Var.a(epi.class, g9i.a);
        v44Var.a(yei.class, jmh.a);
        v44Var.a(wei.class, emh.a);
        v44Var.a(sli.class, t1i.a);
        v44Var.a(kri.class, mqh.a);
        v44Var.a(xgi.class, yqh.a);
        v44Var.a(eog.class, gqh.a);
        v44Var.a(jei.class, z1i.a);
        v44Var.a(bpi.class, t8i.a);
        v44Var.a(cpi.class, x8i.a);
        v44Var.a(zoi.class, p8i.a);
        v44Var.a(sji.class, ewh.a);
        v44Var.a(iri.class, gih.a);
        v44Var.a(tji.class, iwh.a);
        v44Var.a(fmi.class, m3i.a);
        v44Var.a(umi.class, w3i.a);
        v44Var.a(imi.class, t3i.a);
        v44Var.a(hmi.class, q3i.a);
        v44Var.a(hni.class, w5i.a);
        v44Var.a(jni.class, a6i.a);
        v44Var.a(mni.class, h6i.a);
        v44Var.a(kni.class, c6i.a);
        v44Var.a(rji.class, awh.a);
        v44Var.a(nni.class, n6i.a);
        v44Var.a(pni.class, p6i.a);
        v44Var.a(qni.class, t6i.a);
        v44Var.a(sni.class, y6i.a);
        v44Var.a(yni.class, l7i.a);
        v44Var.a(wni.class, p7i.a);
        v44Var.a(gni.class, v4i.a);
        v44Var.a(qhi.class, vsh.a);
        v44Var.a(dni.class, f5i.a);
        v44Var.a(bni.class, z4i.a);
        v44Var.a(eni.class, s5i.a);
        v44Var.a(dpi.class, b9i.a);
        v44Var.a(pqi.class, ici.a);
        v44Var.a(wdi.class, wjh.a);
        v44Var.a(qdi.class, zih.a);
        v44Var.a(bdi.class, rih.a);
        v44Var.a(udi.class, ejh.a);
        v44Var.a(cei.class, jkh.a);
        v44Var.a(ydi.class, dkh.a);
        v44Var.a(eei.class, pkh.a);
        v44Var.a(ljf.class, vkh.a);
        v44Var.a(iei.class, alh.a);
        v44Var.a(kei.class, hlh.a);
        v44Var.a(mei.class, llh.a);
        v44Var.a(j7h.class, khh.a);
        v44Var.a(w7h.class, whh.a);
        v44Var.a(p7h.class, rhh.a);
        v44Var.a(mhi.class, lsh.a);
        v44Var.a(ffi.class, anh.a);
        v44Var.a(zxg.class, f8h.a);
        v44Var.a(txg.class, k8h.a);
        v44Var.a(lgi.class, iph.a);
        v44Var.a(iyg.class, q8h.a);
        v44Var.a(eyg.class, v8h.a);
        v44Var.a(i1h.class, vah.a);
        v44Var.a(k0h.class, yah.a);
        v44Var.a(tyg.class, z8h.a);
        v44Var.a(nyg.class, e9h.a);
        v44Var.a(l2h.class, zbh.a);
        v44Var.a(i2h.class, och.a);
        v44Var.a(i3h.class, kdh.a);
        v44Var.a(b3h.class, pdh.a);
        v44Var.a(d7h.class, ygh.a);
        v44Var.a(m6h.class, ehh.a);
        v44Var.a(u3h.class, vdh.a);
        v44Var.a(o3h.class, beh.a);
        v44Var.a(f4h.class, geh.a);
        v44Var.a(y3h.class, nfh.a);
        v44Var.a(ari.class, p9i.a);
        v44Var.a(rqi.class, fnh.a);
        v44Var.a(wqi.class, uvh.a);
        v44Var.a(vqi.class, nvh.a);
        v44Var.a(tqi.class, qqh.a);
        v44Var.a(zqi.class, n9i.a);
        v44Var.a(xqi.class, l9i.a);
        v44Var.a(bri.class, aai.a);
        v44Var.a(uqi.class, csh.a);
        v44Var.a(hri.class, pci.a);
        v44Var.a(fri.class, tci.a);
        v44Var.a(dri.class, lci.a);
        v44Var.a(gpi.class, fai.a);
        v44Var.a(khi.class, hsh.a);
        v44Var.a(shi.class, ath.a);
        v44Var.a(adi.class, lih.a);
        v44Var.a(ygi.class, drh.a);
        v44Var.a(ohi.class, psh.a);
        v44Var.a(ngi.class, zph.a);
        v44Var.a(kfi.class, snh.a);
        v44Var.a(mfi.class, xnh.a);
        v44Var.a(hfi.class, nnh.a);
        v44Var.a(pfi.class, doh.a);
        v44Var.a(oji.class, kvh.a);
        v44Var.a(mji.class, vuh.a);
        v44Var.a(nxg.class, b8h.a);
        v44Var.a(kqi.class, ybi.a);
        v44Var.a(nqi.class, eci.a);
        v44Var.a(lqi.class, bci.a);
        v44Var.a(xci.class, bih.a);
        v44Var.a(uei.class, amh.a);
        v44Var.a(rei.class, ulh.a);
        v44Var.a(pei.class, plh.a);
        v44Var.a(nli.class, d1i.a);
        v44Var.a(qli.class, n1i.a);
        v44Var.a(pli.class, j1i.a);
        v44Var.a(iv5.class, kah.a);
        v44Var.a(a0h.class, rah.a);
        v44Var.a(uli.class, c2i.a);
        v44Var.a(yli.class, s2i.a);
        v44Var.a(vli.class, i2i.a);
        v44Var.a(xli.class, o2i.a);
        v44Var.a(s1h.class, dbh.a);
        v44Var.a(o1h.class, jbh.a);
        v44Var.a(mpi.class, wai.a);
        v44Var.a(lpi.class, tai.a);
        v44Var.a(hqi.class, rbi.a);
        v44Var.a(iqi.class, vbi.a);
        v44Var.a(vmi.class, d4i.a);
        v44Var.a(ani.class, r4i.a);
        v44Var.a(xmi.class, h4i.a);
        v44Var.a(ymi.class, l4i.a);
        v44Var.a(chi.class, qrh.a);
        v44Var.a(u2h.class, vch.a);
        v44Var.a(p2h.class, bdh.a);
        v44Var.a(ahi.class, krh.a);
        v44Var.a(rgi.class, uqh.a);
        v44Var.a(ami.class, x2i.a);
        v44Var.a(emi.class, i3i.a);
        v44Var.a(cmi.class, e3i.a);
        v44Var.a(e2h.class, mbh.a);
        v44Var.a(a2h.class, tbh.a);
        v44Var.a(yki.class, xyh.a);
        v44Var.a(ali.class, bzh.a);
        v44Var.a(bli.class, fzh.a);
        v44Var.a(mzg.class, s9h.a);
        v44Var.a(gzg.class, x9h.a);
        v44Var.a(jki.class, iyh.a);
        v44Var.a(kki.class, nyh.a);
        v44Var.a(xki.class, tyh.a);
        v44Var.a(bzg.class, i9h.a);
        v44Var.a(wyg.class, n9h.a);
        v44Var.a(dli.class, kzh.a);
        v44Var.a(eli.class, mzh.a);
        v44Var.a(gli.class, qzh.a);
        v44Var.a(hli.class, tzh.a);
        v44Var.a(y9.class, bah.a);
        v44Var.a(rzg.class, gah.a);
        v44Var.a(ipi.class, lai.a);
        v44Var.a(hpi.class, nai.a);
        v44Var.a(uhi.class, fth.a);
        v44Var.a(zhi.class, pth.a);
        v44Var.a(whi.class, kth.a);
        v44Var.a(bii.class, tth.a);
        v44Var.a(zni.class, t7i.a);
        v44Var.a(boi.class, y7i.a);
        v44Var.a(d5h.class, dgh.a);
        v44Var.a(w4h.class, hgh.a);
        v44Var.a(npi.class, abi.a);
        v44Var.a(tni.class, b7i.a);
        v44Var.a(vni.class, g7i.a);
        v44Var.a(q4h.class, sfh.a);
        v44Var.a(j4h.class, wfh.a);
        v44Var.a(jpi.class, qai.a);
        v44Var.a(hki.class, swh.a);
        v44Var.a(gki.class, dyh.a);
        v44Var.a(ieh.class, rxh.a);
        v44Var.a(bki.class, lxh.a);
        v44Var.a(dki.class, uxh.a);
        v44Var.a(eki.class, zxh.a);
        v44Var.a(aki.class, hxh.a);
        v44Var.a(vji.class, nwh.a);
        v44Var.a(yji.class, dxh.a);
        v44Var.a(xji.class, ywh.a);
        v44Var.a(kli.class, v0i.a);
        v44Var.a(yfi.class, xoh.a);
        v44Var.a(jli.class, n0i.a);
        v44Var.a(mli.class, y0i.a);
        v44Var.a(vfi.class, toh.a);
        v44Var.a(bgi.class, cph.a);
        v44Var.a(fpi.class, cai.a);
        v44Var.a(doi.class, c8i.a);
        v44Var.a(tpi.class, lbi.a);
        v44Var.a(roi.class, m8i.a);
        v44Var.a(ooi.class, g8i.a);
        v44Var.a(qpi.class, ebi.a);
        v44Var.a(f6h.class, lgh.a);
        v44Var.a(v5h.class, sgh.a);
        v44Var.a(rpi.class, hbi.a);
        v44Var.a(tfi.class, joh.a);
    }

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final e I() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean T() {
        m60 m60Var = ave.X4;
        if (m60Var == null) {
            m60Var = new m60();
            ave.X4 = m60Var;
        }
        if (m60Var.i != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean T0(wl1 wl1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final int a0() {
        return 0;
    }

    @Override
    public final long b() {
        return 0L;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final void d(String str) {
        if (n21.a) {
            qe4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final void e(String str, Throwable th) {
        qe4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override
    public final long f(ec3 ec3Var) {
        return -1L;
    }

    @Override
    public final int f1() {
        return 0;
    }

    @Override
    public final void g(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            m50.o.g(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i > i2) {
            m50.m.g(shortBuffer, i, shortBuffer2, i2, i3);
        } else if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            qf6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final Object mo4get() {
        return qye.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final a3a h() {
        return new ke0(-9223372036854775807L);
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final String[] l0() {
        return c;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        return new w26((pjh) hm2Var.b(pjh.class), (w64) hm2Var.b(w64.class));
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        if (i3 < stackTraceElementArr.length) {
            return stackTraceElementArr3;
        }
        return stackTraceElementArr;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final void t0(boolean z, float[] fArr) {
        m60 m60Var = ave.X4;
        if (m60Var == null) {
            m60Var = new m60();
            ave.X4 = m60Var;
        }
        m60Var.d(z, fArr);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final defpackage.il0 x(java.lang.String r30, defpackage.ug0 r31, java.util.EnumMap r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj5.x(java.lang.String, ug0, java.util.EnumMap):il0");
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final eoh zzb(Class cls) {
        if (ofh.class.isAssignableFrom(cls)) {
            try {
                return (eoh) ofh.h(cls.asSubclass(ofh.class)).d(3);
            } catch (Exception e2) {
                v8f.h("Unable to get message info for ".concat(cls.getName()), e2);
                return null;
            }
        }
        qf6.j("Unsupported message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean zzc(Class cls) {
        return ofh.class.isAssignableFrom(cls);
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J0(wl1 wl1Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void g0(long j) {
    }

    @Override
    public final void h0(kxb kxbVar) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k(wl1 wl1Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void o0(wl1 wl1Var) {
    }

    @Override
    public final void p(wl1 wl1Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void v(long j) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void z0(wl1 wl1Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l(wl1 wl1Var, String str) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
