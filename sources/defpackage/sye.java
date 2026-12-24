package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class sye implements ir9, nn8, xnc, z13, b60, vf4, IMapsProvider, guc, xf2, u4d, i60 {
    public static final sye a = new Object();
    public static final sye b = new Object();
    public static final sye c = new Object();
    public static final sye d = new Object();
    public static final sye e = new Object();
    public static final sye f = new Object();
    public static final sye h = new Object();
    public static final sye n = new Object();
    public static final sye r = new Object();
    public static final sye s = new Object();
    public static final sye w = new Object();
    public static final sye x = new Object();
    public static final sye y = new Object();

    public static pn6 d(on6 on6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (iOException instanceof yu5) {
            int i = ((yu5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!on6Var.e) {
                    if (on6Var.a(1)) {
                        return new pn6(1, 300000L);
                    }
                    if (on6Var.a(2)) {
                        return new pn6(2, 60000L);
                    }
                    return null;
                } else if (on6Var.a(2)) {
                    return new pn6(2, 60000L);
                } else {
                    if (on6Var.a(1)) {
                        return new pn6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long i(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof bf8) && !(th instanceof FileNotFoundException) && !(th instanceof vu5) && !(th instanceof yn6)) {
                if ((th instanceof pc3) && ((pc3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((reVar.b - 1) * 1000, 5000);
    }

    public static short l(short s2, short s3) {
        int i;
        int i2 = s2 + 32768;
        int i3 = s3 + 32768;
        int i4 = 65535;
        if (i2 >= 32768 && i3 >= 32768) {
            i = (((i2 + i3) << 1) - ((i2 * i3) / 32768)) - 65535;
        } else {
            i = (i2 * i3) / 32768;
        }
        if (i != 65536) {
            i4 = i;
        }
        return (short) (i4 - 32768);
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void A1(iha ihaVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                wo6.j(dg9.m(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
                return;
            }
            int remaining = shortBuffer.remaining() / i3;
            int ceil = ((int) Math.ceil((i2 / i) * remaining)) - remaining;
            float f2 = remaining;
            float f3 = f2 / f2;
            float f4 = ceil;
            float f5 = f4 / f4;
            while (remaining > 0 && ceil > 0) {
                if (f3 >= f5) {
                    shortBuffer2.put(shortBuffer.get());
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer.get());
                    }
                    remaining--;
                    f3 = remaining / f2;
                } else {
                    shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                    }
                    ceil--;
                    f5 = ceil / f4;
                }
            }
            return;
        }
        wo6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final Object a(vv9 vv9Var) {
        return Integer.valueOf(((cve) vv9Var).b);
    }

    @Override
    public final void a0() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        sr6 sr6Var = r7e.H;
        ((szd) ((x9g) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    public final void c(oa4 oa4Var) {
        oa4Var.c(dmf.class, s0f.a);
        oa4Var.c(rtf.class, wbf.a);
        oa4Var.c(gmf.class, x0f.a);
        oa4Var.c(umf.class, h1f.a);
        oa4Var.c(lmf.class, d1f.a);
        oa4Var.c(qmf.class, m1f.a);
        oa4Var.c(lhf.class, nwe.a);
        oa4Var.c(ghf.class, hwe.a);
        oa4Var.c(zjf.class, gze.a);
        oa4Var.c(ftf.class, z9f.a);
        oa4Var.c(dhf.class, bwe.a);
        oa4Var.c(xgf.class, vve.a);
        oa4Var.c(fof.class, b4f.a);
        oa4Var.c(pvf.class, uxe.a);
        oa4Var.c(hjf.class, hye.a);
        oa4Var.c(qif.class, oxe.a);
        oa4Var.c(w2c.class, g4f.a);
        oa4Var.c(usf.class, l9f.a);
        oa4Var.c(ysf.class, r9f.a);
        oa4Var.c(isf.class, f9f.a);
        oa4Var.c(knf.class, v2f.a);
        oa4Var.c(nvf.class, wqe.a);
        oa4Var.c(qnf.class, b3f.a);
        oa4Var.c(oof.class, m4f.a);
        oa4Var.c(xpf.class, q5f.a);
        oa4Var.c(opf.class, k5f.a);
        oa4Var.c(dpf.class, d5f.a);
        oa4Var.c(pqf.class, o6f.a);
        oa4Var.c(sqf.class, u6f.a);
        oa4Var.c(zqf.class, g7f.a);
        oa4Var.c(vqf.class, a7f.a);
        oa4Var.c(gnf.class, q2f.a);
        oa4Var.c(crf.class, l7f.a);
        oa4Var.c(erf.class, p7f.a);
        oa4Var.c(hrf.class, t7f.a);
        oa4Var.c(mrf.class, z7f.a);
        oa4Var.c(esf.class, x8f.a);
        oa4Var.c(bsf.class, c9f.a);
        oa4Var.c(lqf.class, u5f.a);
        oa4Var.c(alf.class, k0f.a);
        oa4Var.c(eqf.class, c6f.a);
        oa4Var.c(aqf.class, y5f.a);
        oa4Var.c(iqf.class, h6f.a);
        oa4Var.c(atf.class, v9f.a);
        oa4Var.c(auf.class, pcf.a);
        oa4Var.c(jef.class, nse.a);
        oa4Var.c(bef.class, yre.a);
        oa4Var.c(xdf.class, rre.a);
        oa4Var.c(fef.class, ese.a);
        oa4Var.c(qef.class, yse.a);
        oa4Var.c(oef.class, sse.a);
        oa4Var.c(uef.class, ete.a);
        oa4Var.c(xef.class, jte.a);
        oa4Var.c(rff.class, que.a);
        oa4Var.c(zff.class, vue.a);
        oa4Var.c(cgf.class, zue.a);
        oa4Var.c(rke.class, bqe.a);
        oa4Var.c(yke.class, mqe.a);
        oa4Var.c(uke.class, gqe.a);
        oa4Var.c(jkf.class, yze.a);
        oa4Var.c(rhf.class, uwe.a);
        oa4Var.c(y9.class, ile.a);
        oa4Var.c(qee.class, ple.a);
        oa4Var.c(hif.class, exe.a);
        oa4Var.c(n46.class, hme.a);
        oa4Var.c(zee.class, nme.a);
        oa4Var.c(dhe.class, nne.a);
        oa4Var.c(vge.class, tne.a);
        oa4Var.c(ofe.class, tme.a);
        oa4Var.c(jfe.class, zme.a);
        oa4Var.c(eie.class, yne.a);
        oa4Var.c(she.class, coe.a);
        oa4Var.c(rie.class, hoe.a);
        oa4Var.c(lie.class, loe.a);
        oa4Var.c(mke.class, upe.a);
        oa4Var.c(gke.class, ype.a);
        oa4Var.c(bje.class, qoe.a);
        oa4Var.c(xie.class, voe.a);
        oa4Var.c(mje.class, ape.a);
        oa4Var.c(ije.class, epe.a);
        oa4Var.c(tuf.class, yaf.a);
        oa4Var.c(cuf.class, zwe.a);
        oa4Var.c(luf.class, i2f.a);
        oa4Var.c(juf.class, d2f.a);
        oa4Var.c(euf.class, cye.a);
        oa4Var.c(quf.class, raf.a);
        oa4Var.c(ouf.class, oaf.a);
        oa4Var.c(xuf.class, ebf.a);
        oa4Var.c(huf.class, mze.a);
        oa4Var.c(evf.class, ycf.a);
        oa4Var.c(cvf.class, ddf.a);
        oa4Var.c(zuf.class, vcf.a);
        oa4Var.c(gtf.class, ibf.a);
        oa4Var.c(dkf.class, sze.a);
        oa4Var.c(flf.class, o0f.a);
        oa4Var.c(rdf.class, cre.a);
        oa4Var.c(ljf.class, zye.a);
        oa4Var.c(wkf.class, d0f.a);
        oa4Var.c(lif.class, jxe.a);
        oa4Var.c(dra.class, x1f.a);
        oa4Var.c(ymf.class, s1f.a);
        oa4Var.c(kee.class, ele.a);
        oa4Var.c(utf.class, ccf.a);
        oa4Var.c(ytf.class, lcf.a);
        oa4Var.c(vtf.class, hcf.a);
        oa4Var.c(mdf.class, pqe.a);
        oa4Var.c(rgf.class, ove.a);
        oa4Var.c(ngf.class, kve.a);
        oa4Var.c(hgf.class, gve.a);
        oa4Var.c(tnf.class, h3f.a);
        oa4Var.c(bof.class, x3f.a);
        oa4Var.c(exb.class, n3f.a);
        oa4Var.c(rge.class, ene.a);
        oa4Var.c(lge.class, ine.a);
        oa4Var.c(prf.class, e8f.a);
        oa4Var.c(asf.class, t8f.a);
        oa4Var.c(trf.class, j8f.a);
        oa4Var.c(xrf.class, o8f.a);
        oa4Var.c(zje.class, jpe.a);
        oa4Var.c(tje.class, npe.a);
        oa4Var.c(ltf.class, rbf.a);
        oa4Var.c(itf.class, mbf.a);
    }

    public final int e(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748835;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return new uba();
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (ty6.class) {
            ty6.f(context);
        }
    }

    @Override
    public final hw5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    vdf.a(openRawResource);
                    vdf.a(byteArrayOutputStream);
                    ky6 ky6Var = new ky6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = ky6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final vmc n1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final dw5 newCameraUpdateLatLng(lw5 lw5Var) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLng);
            Parcel Q = b4eVar.Q(R, 8);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override
    public final dw5 newCameraUpdateLatLngBounds(fw5 fw5Var, int i) {
        LatLngBounds latLngBounds = ((qc5) fw5Var).a;
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = b4eVar.Q(R, 10);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override
    public final dw5 newCameraUpdateLatLngZoom(lw5 lw5Var, float f2) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        try {
            b4e b4eVar = nje.a;
            zkf.i(b4eVar, "CameraUpdateFactory is not initialized");
            Parcel R = b4eVar.R();
            j9e.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = b4eVar.Q(R, 9);
            lx5 T = a78.T(Q.readStrongBinder());
            Q.recycle();
            return new pc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            uod.k(e2);
            return null;
        }
    }

    @Override
    public final ew5 onCreateCircleOptions() {
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.a = null;
        obj2.b = 0.0d;
        obj2.c = 10.0f;
        obj2.d = -16777216;
        obj2.e = 0;
        obj2.f = 0.0f;
        obj2.h = true;
        obj2.n = false;
        obj2.r = null;
        obj.a = obj2;
        return obj;
    }

    @Override
    public final gw5 onCreateLatLngBoundsBuilder() {
        up4 up4Var = new up4((byte) 7, false);
        tc6 tc6Var = new tc6((byte) 0);
        tc6Var.b = Double.POSITIVE_INFINITY;
        tc6Var.c = Double.NEGATIVE_INFINITY;
        tc6Var.d = Double.NaN;
        tc6Var.e = Double.NaN;
        up4Var.b = tc6Var;
        return up4Var;
    }

    @Override
    public final iw5 onCreateMapView(Context context) {
        rq2 rq2Var = new rq2((byte) 8, false);
        rq2Var.b = new wga(rq2Var, context);
        return rq2Var;
    }

    @Override
    public final jw5 onCreateMarkerOptions() {
        oo4 oo4Var = new oo4((byte) 7, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        oo4Var.b = obj;
        return oo4Var;
    }

    public final java.lang.Object p(java.util.List r6, defpackage.wc3 r7, defpackage.y13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sye.p(java.util.List, wc3, y13):java.lang.Object");
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
