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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class o8f implements dr2, n23, hd9, w6c, y8e, qj5, j09, IMapsProvider, ycc, zb2, plc, p30 {
    public static o8f G;
    public static o8f b;
    public final byte a;
    public static final o8f c = new o8f((byte) 1);
    public static final o8f d = new o8f((byte) 2);
    public static final o8f e = new o8f((byte) 3);
    public static final o8f f = new o8f((byte) 4);
    public static final o8f h = new o8f((byte) 5);
    public static final o8f n = new o8f((byte) 6);
    public static final o8f r = new o8f((byte) 7);
    public static final o8f s = new o8f((byte) 8);
    public static final o8f w = new o8f((byte) 9);
    public static final o8f x = new o8f((byte) 10);
    public static final o8f y = new o8f((byte) 11);
    public static final o8f E = new o8f((byte) 12);
    public static final o8f F = new o8f((byte) 13);

    public o8f(byte b2) {
        this.a = b2;
    }

    public static void n(f5d f5dVar, boolean z) {
        String str;
        sr0 sr0Var;
        dq9 dq9Var;
        w4d g = z4d.g(f5dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(f5dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        jl9.r(str, sb);
        if (z && g != null && (dq9Var = g.y) != null) {
            if (dq9Var.h0 && dq9Var.a0 != null) {
                dq9Var.t0();
                dq9Var.s0();
            }
        } else if (z && g != null && (sr0Var = g.p) != null && sr0Var.G) {
            sr0Var.g();
            sr0Var.e();
        }
    }

    public static synchronized void p() {
        synchronized (o8f.class) {
            if (b == null) {
                b = new o8f((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final nh8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final m18 a(mj5 mj5Var, ij5 ij5Var) {
        return new pj5(mj5Var, ij5Var);
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        rg6 rg6Var = god.H;
        fgd fgdVar = (fgd) ((qqf) obj).k();
        fgdVar.W(fgdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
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
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 1:
                Object h2 = km2Var.h(new y39(od0.class, Executor.class));
                h2.getClass();
                return new a64((Executor) h2);
            default:
                return new q2e((ui7) km2Var.a(ui7.class));
        }
    }

    @Override
    public final m18 c() {
        return new pj5(mj5.o, null);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final void e(y34 y34Var) {
        y34Var.a(nre.class, s3e.a);
        y34Var.a(i2f.class, ige.a);
        y34Var.a(ore.class, w3e.a);
        y34Var.a(gse.class, h4e.a);
        y34Var.a(ure.class, g4e.a);
        y34Var.a(cse.class, q4e.a);
        y34Var.a(sme.class, pzd.a);
        y34Var.a(pme.class, lzd.a);
        y34Var.a(poe.class, r1e.a);
        y34Var.a(z0f.class, yde.a);
        y34Var.a(ome.class, fzd.a);
        y34Var.a(gme.class, zyd.a);
        y34Var.a(zte.class, m6e.a);
        y34Var.a(f5f.class, a1e.a);
        y34Var.a(wne.class, l1e.a);
        y34Var.a(qne.class, u0e.a);
        y34Var.a(aue.class, u6e.a);
        y34Var.a(m0f.class, jde.a);
        y34Var.a(n0f.class, ode.a);
        y34Var.a(h0f.class, cde.a);
        y34Var.a(yse.class, s5e.a);
        y34Var.a(a5f.class, cvd.a);
        y34Var.a(gte.class, x5e.a);
        y34Var.a(iue.class, z6e.a);
        y34Var.a(wue.class, k7e.a);
        y34Var.a(oue.class, i7e.a);
        y34Var.a(nue.class, a7e.a);
        y34Var.a(dn6.class, c9e.a);
        y34Var.a(txe.class, h9e.a);
        y34Var.a(hye.class, t9e.a);
        y34Var.a(cye.class, n9e.a);
        y34Var.a(xse.class, o5e.a);
        y34Var.a(iye.class, y9e.a);
        y34Var.a(sye.class, fbe.a);
        y34Var.a(xye.class, kbe.a);
        y34Var.a(yye.class, ube.a);
        y34Var.a(yze.class, qce.a);
        y34Var.a(xze.class, wce.a);
        y34Var.a(oxe.class, q7e.a);
        y34Var.a(spe.class, g3e.a);
        y34Var.a(owe.class, n8e.a);
        y34Var.a(lve.class, g8e.a);
        y34Var.a(exe.class, t8e.a);
        y34Var.a(u0f.class, tde.a);
        y34Var.a(u2f.class, ehe.a);
        y34Var.a(gje.class, awd.a);
        y34Var.a(tie.class, pvd.a);
        y34Var.a(nie.class, lvd.a);
        y34Var.a(yie.class, vvd.a);
        y34Var.a(rje.class, exd.a);
        y34Var.a(lje.class, ywd.a);
        y34Var.a(xje.class, jxd.a);
        y34Var.a(ike.class, rxd.a);
        y34Var.a(nke.class, wxd.a);
        y34Var.a(rke.class, ayd.a);
        y34Var.a(ble.class, gyd.a);
        y34Var.a(qnd.class, jud.a);
        y34Var.a(cod.class, rud.a);
        y34Var.a(vnd.class, pud.a);
        y34Var.a(zoe.class, u2e.a);
        y34Var.a(xme.class, wzd.a);
        y34Var.a(mjd.class, lod.a);
        y34Var.a(ejd.class, qod.a);
        y34Var.a(ene.class, h0e.a);
        y34Var.a(xjd.class, vod.a);
        y34Var.a(sjd.class, apd.a);
        y34Var.a(qld.class, erd.a);
        y34Var.a(ild.class, krd.a);
        y34Var.a(gkd.class, epd.a);
        y34Var.a(bkd.class, kpd.a);
        y34Var.a(zld.class, ord.a);
        y34Var.a(tld.class, trd.a);
        y34Var.a(gmd.class, csd.a);
        y34Var.a(emd.class, gsd.a);
        y34Var.a(nnd.class, xtd.a);
        y34Var.a(knd.class, dud.a);
        y34Var.a(rmd.class, msd.a);
        y34Var.a(lmd.class, usd.a);
        y34Var.a(ymd.class, ctd.a);
        y34Var.a(vmd.class, itd.a);
        y34Var.a(f4f.class, ree.a);
        y34Var.a(c3f.class, a0e.a);
        y34Var.a(s3f.class, j5e.a);
        y34Var.a(o3f.class, e5e.a);
        y34Var.a(fca.class, f1e.a);
        y34Var.a(a4f.class, jee.a);
        y34Var.a(t3f.class, dee.a);
        y34Var.a(g4f.class, wee.a);
        y34Var.a(g3f.class, v1e.a);
        y34Var.a(r4f.class, nhe.a);
        y34Var.a(q4f.class, the.a);
        y34Var.a(m4f.class, mhe.a);
        y34Var.a(a1f.class, ofe.a);
        y34Var.a(uoe.class, c2e.a);
        y34Var.a(aqe.class, n3e.a);
        y34Var.a(iie.class, fvd.a);
        y34Var.a(boe.class, q1e.a);
        y34Var.a(epe.class, a3e.a);
        y34Var.a(kne.class, n0e.a);
        y34Var.a(qse.class, z4e.a);
        y34Var.a(hse.class, v4e.a);
        y34Var.a(yid.class, iod.a);
        y34Var.a(j2f.class, oge.a);
        y34Var.a(t2f.class, ahe.a);
        y34Var.a(q2f.class, tge.a);
        y34Var.a(cie.class, wud.a);
        y34Var.a(ame.class, syd.a);
        y34Var.a(tle.class, myd.a);
        y34Var.a(cle.class, lyd.a);
        y34Var.a(lte.class, b6e.a);
        y34Var.a(ute.class, i6e.a);
        y34Var.a(mte.class, h6e.a);
        y34Var.a(eld.class, rqd.a);
        y34Var.a(zkd.class, xqd.a);
        y34Var.a(hze.class, vbe.a);
        y34Var.a(sze.class, kce.a);
        y34Var.a(lze.class, zbe.a);
        y34Var.a(mze.class, jce.a);
        y34Var.a(gnd.class, otd.a);
        y34Var.a(bnd.class, utd.a);
        y34Var.a(v1f.class, bge.a);
        y34Var.a(r1f.class, vfe.a);
    }

    @Override
    public final mlc f(Class cls, o23 o23Var) {
        o23Var.getClass();
        return new ix9();
    }

    @Override
    public final Object mo8get() {
        return new pg5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748942;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (cn6.class) {
            cn6.a(context);
        }
    }

    @Override
    public final mlc j(ti2 ti2Var, o23 o23Var) {
        return irb.a(this, ti2Var, o23Var);
    }

    @Override
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    public final q3f l(np4 np4Var) {
        String str = np4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals("application/id3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals("application/x-emsg")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals("application/x-scte35")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new qr((byte) 0);
                case 1:
                    return new tn5();
                case 2:
                    return new yn5(null);
                case 3:
                    return new qr((byte) 1);
                case 4:
                    return new xsa();
            }
        }
        wd6.i(b00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final zpb l2() {
        return null;
    }

    @Override
    public final zl5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    zte.a(openRawResource);
                    zte.a(byteArrayOutputStream);
                    tm6 tm6Var = new tm6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = tm6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final vl5 newCameraUpdateLatLng(dm5 dm5Var) {
        LatLng latLng = new LatLng(dm5Var.a, dm5Var.b);
        try {
            pkd pkdVar = rzd.a;
            r0f.i(pkdVar, "CameraUpdateFactory is not initialized");
            Parcel R = pkdVar.R();
            ypd.b(R, latLng);
            Parcel Q = pkdVar.Q(R, 8);
            dn5 T = eu7.T(Q.readStrongBinder());
            Q.recycle();
            return new l25(new o15(T));
        } catch (RemoteException e2) {
            p4d.k(e2);
            return null;
        }
    }

    @Override
    public final vl5 newCameraUpdateLatLngBounds(xl5 xl5Var, int i) {
        LatLngBounds latLngBounds = ((m25) xl5Var).a;
        try {
            pkd pkdVar = rzd.a;
            r0f.i(pkdVar, "CameraUpdateFactory is not initialized");
            Parcel R = pkdVar.R();
            ypd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = pkdVar.Q(R, 10);
            dn5 T = eu7.T(Q.readStrongBinder());
            Q.recycle();
            return new l25(new o15(T));
        } catch (RemoteException e2) {
            p4d.k(e2);
            return null;
        }
    }

    @Override
    public final vl5 newCameraUpdateLatLngZoom(dm5 dm5Var, float f2) {
        LatLng latLng = new LatLng(dm5Var.a, dm5Var.b);
        try {
            pkd pkdVar = rzd.a;
            r0f.i(pkdVar, "CameraUpdateFactory is not initialized");
            Parcel R = pkdVar.R();
            ypd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = pkdVar.Q(R, 9);
            dn5 T = eu7.T(Q.readStrongBinder());
            Q.recycle();
            return new l25(new o15(T));
        } catch (RemoteException e2) {
            p4d.k(e2);
            return null;
        }
    }

    public final boolean o(np4 np4Var) {
        String str = np4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final wl5 onCreateCircleOptions() {
        zh4 zh4Var = new zh4((byte) 6);
        ?? obj = new Object();
        obj.a = null;
        obj.b = 0.0d;
        obj.c = 10.0f;
        obj.d = -16777216;
        obj.e = 0;
        obj.f = 0.0f;
        obj.h = true;
        obj.n = false;
        obj.r = null;
        zh4Var.b = obj;
        return zh4Var;
    }

    @Override
    public final yl5 onCreateLatLngBoundsBuilder() {
        bj4 bj4Var = new bj4((byte) 5);
        u16 u16Var = new u16((byte) 0);
        u16Var.b = Double.POSITIVE_INFINITY;
        u16Var.c = Double.NEGATIVE_INFINITY;
        u16Var.d = Double.NaN;
        u16Var.e = Double.NaN;
        bj4Var.b = u16Var;
        return bj4Var;
    }

    @Override
    public final am5 onCreateMapView(Context context) {
        km2 km2Var = new km2((byte) 6, false);
        km2Var.b = new st(km2Var, context);
        return km2Var;
    }

    @Override
    public final bm5 onCreateMarkerOptions() {
        yj3 yj3Var = new yj3((byte) 9, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        yj3Var.b = obj;
        return yj3Var;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                wd6.i(jl9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        wd6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final Object zza() {
        rg6 rg6Var = rqf.n;
        rg6 rg6Var2 = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        r0f.h(kd1Var);
        r0f.e("Must be called from the main thread.");
        return kd1Var.e.a;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void a1(fc2 fc2Var) {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void e2(fc2 fc2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
    }

    @Override
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(fc2 fc2Var, float f2, float f3) {
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
