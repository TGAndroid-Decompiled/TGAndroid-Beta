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
public final class oef implements et2, w43, oi9, xcc, yee, un5, w59, IMapsProvider, yic, sd2, rrc, y40 {
    public static oef G;
    public static oef b;
    public final byte a;
    public static final oef c = new oef((byte) 1);
    public static final oef d = new oef((byte) 2);
    public static final oef e = new oef((byte) 3);
    public static final oef f = new oef((byte) 4);
    public static final oef h = new oef((byte) 5);
    public static final oef n = new oef((byte) 6);
    public static final oef r = new oef((byte) 7);
    public static final oef s = new oef((byte) 8);
    public static final oef w = new oef((byte) 9);
    public static final oef x = new oef((byte) 10);
    public static final oef y = new oef((byte) 11);
    public static final oef E = new oef((byte) 12);
    public static final oef F = new oef((byte) 13);

    public oef(byte b2) {
        this.a = b2;
    }

    public static void j(kbd kbdVar, boolean z) {
        String str;
        at0 at0Var;
        gv9 gv9Var;
        bbd g = ebd.g(kbdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(kbdVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        ms9.r(str, sb);
        if (z && g != null && (gv9Var = g.y) != null) {
            if (gv9Var.h0 && gv9Var.a0 != null) {
                gv9Var.t0();
                gv9Var.s0();
            }
        } else if (z && g != null && (at0Var = g.p) != null && at0Var.G) {
            at0Var.g();
            at0Var.f();
        }
    }

    public static synchronized void l() {
        synchronized (oef.class) {
            if (b == null) {
                b = new oef((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final zvb B2() {
        return null;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object m = mo2Var.m(new j99(xe0.class, Executor.class));
                m.getClass();
                return new l84((Executor) m);
            default:
                return new r8e((wm7) mo2Var.a(wm7.class));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final um8 Y1() {
        return null;
    }

    @Override
    public final t68 a(qn5 qn5Var, mn5 mn5Var) {
        return new tn5(qn5Var, mn5Var);
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zk6 zk6Var = iud.H;
        hmd hmdVar = (hmd) ((rwf) obj).k();
        hmdVar.W(hmdVar.R(), 19);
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
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final t68 c() {
        return new tn5(qn5.o, null);
    }

    public final void d(k64 k64Var) {
        k64Var.a(nxe.class, t9e.a);
        k64Var.a(h8f.class, ime.a);
        k64Var.a(oxe.class, x9e.a);
        k64Var.a(gye.class, iae.a);
        k64Var.a(uxe.class, hae.a);
        k64Var.a(cye.class, rae.a);
        k64Var.a(sse.class, q5e.a);
        k64Var.a(pse.class, m5e.a);
        k64Var.a(pue.class, s7e.a);
        k64Var.a(y6f.class, yje.a);
        k64Var.a(ose.class, g5e.a);
        k64Var.a(gse.class, a5e.a);
        k64Var.a(yze.class, nce.a);
        k64Var.a(fbf.class, b7e.a);
        k64Var.a(wte.class, n7e.a);
        k64Var.a(qte.class, v6e.a);
        k64Var.a(zze.class, vce.a);
        k64Var.a(l6f.class, jje.a);
        k64Var.a(m6f.class, oje.a);
        k64Var.a(g6f.class, cje.a);
        k64Var.a(xye.class, tbe.a);
        k64Var.a(abf.class, e1e.a);
        k64Var.a(fze.class, ybe.a);
        k64Var.a(h0f.class, ade.a);
        k64Var.a(v0f.class, lde.a);
        k64Var.a(n0f.class, jde.a);
        k64Var.a(m0f.class, bde.a);
        k64Var.a(s3f.class, cfe.a);
        k64Var.a(t3f.class, hfe.a);
        k64Var.a(g4f.class, tfe.a);
        k64Var.a(b4f.class, nfe.a);
        k64Var.a(wye.class, pbe.a);
        k64Var.a(h4f.class, yfe.a);
        k64Var.a(r4f.class, fhe.a);
        k64Var.a(w4f.class, khe.a);
        k64Var.a(x4f.class, uhe.a);
        k64Var.a(x5f.class, qie.a);
        k64Var.a(w5f.class, wie.a);
        k64Var.a(n3f.class, rde.a);
        k64Var.a(sve.class, h9e.a);
        k64Var.a(n2f.class, nee.a);
        k64Var.a(k1f.class, gee.a);
        k64Var.a(d3f.class, tee.a);
        k64Var.a(t6f.class, tje.a);
        k64Var.a(t8f.class, ene.a);
        k64Var.a(gpe.class, c2e.a);
        k64Var.a(toe.class, r1e.a);
        k64Var.a(noe.class, n1e.a);
        k64Var.a(yoe.class, x1e.a);
        k64Var.a(rpe.class, f3e.a);
        k64Var.a(lpe.class, z2e.a);
        k64Var.a(xpe.class, k3e.a);
        k64Var.a(iqe.class, s3e.a);
        k64Var.a(nqe.class, x3e.a);
        k64Var.a(rqe.class, b4e.a);
        k64Var.a(bre.class, h4e.a);
        k64Var.a(std.class, l0e.a);
        k64Var.a(eud.class, t0e.a);
        k64Var.a(xtd.class, r0e.a);
        k64Var.a(zue.class, v8e.a);
        k64Var.a(xse.class, x5e.a);
        k64Var.a(opd.class, nud.a);
        k64Var.a(gpd.class, sud.a);
        k64Var.a(ete.class, i6e.a);
        k64Var.a(zpd.class, wud.a);
        k64Var.a(upd.class, bvd.a);
        k64Var.a(srd.class, fxd.a);
        k64Var.a(krd.class, lxd.a);
        k64Var.a(iqd.class, fvd.a);
        k64Var.a(dqd.class, lvd.a);
        k64Var.a(bsd.class, qxd.a);
        k64Var.a(vrd.class, vxd.a);
        k64Var.a(isd.class, eyd.a);
        k64Var.a(gsd.class, iyd.a);
        k64Var.a(ptd.class, zzd.a);
        k64Var.a(mtd.class, f0e.a);
        k64Var.a(tsd.class, oyd.a);
        k64Var.a(nsd.class, wyd.a);
        k64Var.a(atd.class, ezd.a);
        k64Var.a(xsd.class, kzd.a);
        k64Var.a(gaf.class, rke.a);
        k64Var.a(b9f.class, b6e.a);
        k64Var.a(r9f.class, kbe.a);
        k64Var.a(n9f.class, fbe.a);
        k64Var.a(f9f.class, g7e.a);
        k64Var.a(baf.class, jke.a);
        k64Var.a(t9f.class, dke.a);
        k64Var.a(zmb.class, wke.a);
        k64Var.a(g9f.class, w7e.a);
        k64Var.a(hsb.class, nne.a);
        k64Var.a(raf.class, tne.a);
        k64Var.a(naf.class, mne.a);
        k64Var.a(z6f.class, ple.a);
        k64Var.a(uue.class, d8e.a);
        k64Var.a(awe.class, o9e.a);
        k64Var.a(ioe.class, h1e.a);
        k64Var.a(bue.class, r7e.a);
        k64Var.a(eve.class, b9e.a);
        k64Var.a(kte.class, o6e.a);
        k64Var.a(qye.class, abe.a);
        k64Var.a(hye.class, wae.a);
        k64Var.a(apd.class, kud.a);
        k64Var.a(i8f.class, ome.a);
        k64Var.a(s8f.class, ane.a);
        k64Var.a(p8f.class, tme.a);
        k64Var.a(coe.class, x0e.a);
        k64Var.a(ase.class, t4e.a);
        k64Var.a(tre.class, n4e.a);
        k64Var.a(cre.class, m4e.a);
        k64Var.a(kze.class, cce.a);
        k64Var.a(tze.class, jce.a);
        k64Var.a(lze.class, ice.a);
        k64Var.a(grd.class, swd.a);
        k64Var.a(brd.class, ywd.a);
        k64Var.a(g5f.class, vhe.a);
        k64Var.a(r5f.class, kie.a);
        k64Var.a(k5f.class, zhe.a);
        k64Var.a(l5f.class, jie.a);
        k64Var.a(itd.class, qzd.a);
        k64Var.a(dtd.class, wzd.a);
        k64Var.a(u7f.class, cme.a);
        k64Var.a(q7f.class, wle.a);
    }

    @Override
    public final orc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new l2a();
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final orc f(uk2 uk2Var, x43 x43Var) {
        return c4c.a(this, uk2Var, x43Var);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    public final y9f g(fs4 fs4Var) {
        String str = fs4Var.t;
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
                    return new qs((byte) 0);
                case 1:
                    return new yr5();
                case 2:
                    return new ds5(null);
                case 3:
                    return new qs((byte) 1);
                case 4:
                    return new pya();
            }
        }
        ei6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final Object mo21get() {
        return new uk5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748917;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                ei6.j(ms9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        ei6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (kr6.class) {
            kr6.a(context);
        }
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    public final boolean k(fs4 fs4Var) {
        String str = fs4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final dq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    h0f.a(openRawResource);
                    h0f.a(byteArrayOutputStream);
                    br6 br6Var = new br6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = br6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final zp5 newCameraUpdateLatLng(hq5 hq5Var) {
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        try {
            rqd rqdVar = t5e.a;
            z6f.i(rqdVar, "CameraUpdateFactory is not initialized");
            Parcel R = rqdVar.R();
            zvd.b(R, latLng);
            Parcel Q = rqdVar.Q(R, 8);
            hr5 T = ez7.T(Q.readStrongBinder());
            Q.recycle();
            return new n65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            oad.g(e2);
            return null;
        }
    }

    @Override
    public final zp5 newCameraUpdateLatLngBounds(bq5 bq5Var, int i) {
        LatLngBounds latLngBounds = ((o65) bq5Var).a;
        try {
            rqd rqdVar = t5e.a;
            z6f.i(rqdVar, "CameraUpdateFactory is not initialized");
            Parcel R = rqdVar.R();
            zvd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = rqdVar.Q(R, 10);
            hr5 T = ez7.T(Q.readStrongBinder());
            Q.recycle();
            return new n65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            oad.g(e2);
            return null;
        }
    }

    @Override
    public final zp5 newCameraUpdateLatLngZoom(hq5 hq5Var, float f2) {
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        try {
            rqd rqdVar = t5e.a;
            z6f.i(rqdVar, "CameraUpdateFactory is not initialized");
            Parcel R = rqdVar.R();
            zvd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = rqdVar.Q(R, 9);
            hr5 T = ez7.T(Q.readStrongBinder());
            Q.recycle();
            return new n65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            oad.g(e2);
            return null;
        }
    }

    @Override
    public final aq5 onCreateCircleOptions() {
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
    public final cq5 onCreateLatLngBoundsBuilder() {
        pd3 pd3Var = new pd3((byte) 12);
        a66 a66Var = new a66((byte) 0);
        a66Var.b = Double.POSITIVE_INFINITY;
        a66Var.c = Double.NEGATIVE_INFINITY;
        a66Var.d = Double.NaN;
        a66Var.e = Double.NaN;
        pd3Var.b = a66Var;
        return pd3Var;
    }

    @Override
    public final eq5 onCreateMapView(Context context) {
        mo2 mo2Var = new mo2((byte) 6, false);
        mo2Var.b = new j7a(mo2Var, context);
        return mo2Var;
    }

    @Override
    public final fq5 onCreateMarkerOptions() {
        vl4 vl4Var = new vl4((byte) 7, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        vl4Var.b = obj;
        return vl4Var;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zza() {
        zk6 zk6Var = swf.n;
        zk6 zk6Var2 = we1.l;
        z6f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        z6f.h(we1Var);
        z6f.e("Must be called from the main thread.");
        return we1Var.e.a;
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(ua7 ua7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(xa7 xa7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void l0(xa7 xa7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
