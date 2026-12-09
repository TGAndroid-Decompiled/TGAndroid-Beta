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
public final class edf implements ts2, l43, vh9, kbc, nde, an5, f59, IMapsProvider, qhc, pd2, iqc, x40 {
    public static edf G;
    public static edf b;
    public final byte a;
    public static final edf c = new edf((byte) 1);
    public static final edf d = new edf((byte) 2);
    public static final edf e = new edf((byte) 3);
    public static final edf f = new edf((byte) 4);
    public static final edf h = new edf((byte) 5);
    public static final edf n = new edf((byte) 6);
    public static final edf r = new edf((byte) 7);
    public static final edf s = new edf((byte) 8);
    public static final edf w = new edf((byte) 9);
    public static final edf x = new edf((byte) 10);
    public static final edf y = new edf((byte) 11);
    public static final edf E = new edf((byte) 12);
    public static final edf F = new edf((byte) 13);

    public edf(byte b2) {
        this.a = b2;
    }

    public static void l(y9d y9dVar, boolean z) {
        String str;
        at0 at0Var;
        iu9 iu9Var;
        p9d g = s9d.g(y9dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(y9dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        op9.s(str, sb);
        if (z && g != null && (iu9Var = g.y) != null) {
            if (iu9Var.h0 && iu9Var.a0 != null) {
                iu9Var.t0();
                iu9Var.s0();
            }
        } else if (z && g != null && (at0Var = g.p) != null && at0Var.G) {
            at0Var.g();
            at0Var.e();
        }
    }

    public static synchronized void o() {
        synchronized (edf.class) {
            if (b == null) {
                b = new edf((byte) 0);
            }
        }
    }

    @Override
    public final boolean C1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final em8 K1() {
        return null;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        return null;
    }

    @Override
    public final int P(vd2 vd2Var) {
        return 0;
    }

    @Override
    public final tw1 R() {
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return true;
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        return null;
    }

    @Override
    public final d68 a(wm5 wm5Var, sm5 sm5Var) {
        return new zm5(wm5Var, sm5Var);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ek6 ek6Var = xsd.H;
        vkd vkdVar = (vkd) ((hvf) obj).k();
        vkdVar.W(vkdVar.R(), 19);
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

    public final void c(y54 y54Var) {
        y54Var.a(cwe.class, i8e.a);
        y54Var.a(x6f.class, xke.a);
        y54Var.a(dwe.class, m8e.a);
        y54Var.a(vwe.class, x8e.a);
        y54Var.a(jwe.class, w8e.a);
        y54Var.a(rwe.class, g9e.a);
        y54Var.a(hre.class, f4e.a);
        y54Var.a(ere.class, b4e.a);
        y54Var.a(ete.class, h6e.a);
        y54Var.a(o5f.class, nie.a);
        y54Var.a(dre.class, v3e.a);
        y54Var.a(vqe.class, p3e.a);
        y54Var.a(oye.class, cbe.a);
        y54Var.a(v9f.class, q5e.a);
        y54Var.a(lse.class, b6e.a);
        y54Var.a(fse.class, k5e.a);
        y54Var.a(pye.class, kbe.a);
        y54Var.a(b5f.class, yhe.a);
        y54Var.a(c5f.class, die.a);
        y54Var.a(w4f.class, rhe.a);
        y54Var.a(mxe.class, iae.a);
        y54Var.a(q9f.class, szd.a);
        y54Var.a(uxe.class, nae.a);
        y54Var.a(xye.class, pbe.a);
        y54Var.a(lze.class, ace.a);
        y54Var.a(dze.class, ybe.a);
        y54Var.a(cze.class, qbe.a);
        y54Var.a(i2f.class, rde.a);
        y54Var.a(j2f.class, wde.a);
        y54Var.a(w2f.class, iee.a);
        y54Var.a(r2f.class, cee.a);
        y54Var.a(lxe.class, eae.a);
        y54Var.a(x2f.class, nee.a);
        y54Var.a(h3f.class, ufe.a);
        y54Var.a(m3f.class, zfe.a);
        y54Var.a(n3f.class, jge.a);
        y54Var.a(n4f.class, fhe.a);
        y54Var.a(m4f.class, lhe.a);
        y54Var.a(d2f.class, gce.a);
        y54Var.a(hue.class, w7e.a);
        y54Var.a(d1f.class, cde.a);
        y54Var.a(a0f.class, vce.a);
        y54Var.a(t1f.class, ide.a);
        y54Var.a(j5f.class, iie.a);
        y54Var.a(j7f.class, tle.a);
        y54Var.a(vne.class, q0e.a);
        y54Var.a(ine.class, f0e.a);
        y54Var.a(cne.class, b0e.a);
        y54Var.a(nne.class, l0e.a);
        y54Var.a(goe.class, u1e.a);
        y54Var.a(aoe.class, o1e.a);
        y54Var.a(moe.class, z1e.a);
        y54Var.a(xoe.class, h2e.a);
        y54Var.a(cpe.class, m2e.a);
        y54Var.a(gpe.class, q2e.a);
        y54Var.a(qpe.class, w2e.a);
        y54Var.a(hsd.class, azd.a);
        y54Var.a(tsd.class, izd.a);
        y54Var.a(msd.class, gzd.a);
        y54Var.a(ote.class, k7e.a);
        y54Var.a(mre.class, m4e.a);
        y54Var.a(dod.class, ctd.a);
        y54Var.a(vnd.class, htd.a);
        y54Var.a(tre.class, x4e.a);
        y54Var.a(ood.class, ltd.a);
        y54Var.a(jod.class, qtd.a);
        y54Var.a(hqd.class, uvd.a);
        y54Var.a(zpd.class, bwd.a);
        y54Var.a(xod.class, utd.a);
        y54Var.a(sod.class, aud.a);
        y54Var.a(qqd.class, fwd.a);
        y54Var.a(kqd.class, kwd.a);
        y54Var.a(xqd.class, twd.a);
        y54Var.a(vqd.class, xwd.a);
        y54Var.a(esd.class, oyd.a);
        y54Var.a(bsd.class, uyd.a);
        y54Var.a(ird.class, dxd.a);
        y54Var.a(crd.class, lxd.a);
        y54Var.a(prd.class, txd.a);
        y54Var.a(mrd.class, zxd.a);
        y54Var.a(slb.class, gje.a);
        y54Var.a(r7f.class, q4e.a);
        y54Var.a(h8f.class, z9e.a);
        y54Var.a(d8f.class, u9e.a);
        y54Var.a(v7f.class, v5e.a);
        y54Var.a(r8f.class, yie.a);
        y54Var.a(j8f.class, sie.a);
        y54Var.a(w8f.class, lje.a);
        y54Var.a(w7f.class, l6e.a);
        y54Var.a(h9f.class, cme.a);
        y54Var.a(zqb.class, ime.a);
        y54Var.a(d9f.class, bme.a);
        y54Var.a(p5f.class, eke.a);
        y54Var.a(jte.class, s6e.a);
        y54Var.a(pue.class, d8e.a);
        y54Var.a(xme.class, vzd.a);
        y54Var.a(qse.class, g6e.a);
        y54Var.a(tte.class, q7e.a);
        y54Var.a(zre.class, d5e.a);
        y54Var.a(fxe.class, p9e.a);
        y54Var.a(wwe.class, l9e.a);
        y54Var.a(pnd.class, zsd.a);
        y54Var.a(y6f.class, dle.a);
        y54Var.a(i7f.class, ple.a);
        y54Var.a(f7f.class, ile.a);
        y54Var.a(rme.class, mzd.a);
        y54Var.a(pqe.class, i3e.a);
        y54Var.a(iqe.class, c3e.a);
        y54Var.a(rpe.class, b3e.a);
        y54Var.a(aye.class, rae.a);
        y54Var.a(jye.class, yae.a);
        y54Var.a(bye.class, xae.a);
        y54Var.a(vpd.class, hvd.a);
        y54Var.a(qpd.class, nvd.a);
        y54Var.a(w3f.class, kge.a);
        y54Var.a(h4f.class, zge.a);
        y54Var.a(a4f.class, oge.a);
        y54Var.a(b4f.class, yge.a);
        y54Var.a(xrd.class, fyd.a);
        y54Var.a(srd.class, lyd.a);
        y54Var.a(k6f.class, rke.a);
        y54Var.a(g6f.class, lke.a);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final d68 d() {
        return new zm5(wm5.o, null);
    }

    @Override
    public final fqc e(Class cls, m43 m43Var) {
        m43Var.getClass();
        return new o1a();
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new r89(we0.class, Executor.class));
                f2.getClass();
                return new y74((Executor) f2);
            default:
                return new g7e((mm7) ao2Var.a(mm7.class));
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Object mo9get() {
        return new ak5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748934;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final fqc i(ik2 ik2Var, m43 m43Var) {
        return kwb.a(this, ik2Var, m43Var);
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (rq6.class) {
            rq6.a(context);
        }
    }

    public final l8f j(ur4 ur4Var) {
        String str = ur4Var.t;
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
                    return new ps((byte) 0);
                case 1:
                    return new er5();
                case 2:
                    return new jr5(null);
                case 3:
                    return new ps((byte) 1);
                case 4:
                    return new mxa();
            }
        }
        jh6.j(k10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean j2(int i) {
        return false;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final jp5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    uye.a(openRawResource);
                    uye.a(byteArrayOutputStream);
                    iq6 iq6Var = new iq6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = iq6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        return null;
    }

    public final boolean n(ur4 ur4Var) {
        String str = ur4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        return false;
    }

    @Override
    public final fp5 newCameraUpdateLatLng(np5 np5Var) {
        LatLng latLng = new LatLng(np5Var.a, np5Var.b);
        try {
            gpd gpdVar = i4e.a;
            o5f.i(gpdVar, "CameraUpdateFactory is not initialized");
            Parcel R = gpdVar.R();
            oud.b(R, latLng);
            Parcel Q = gpdVar.Q(R, 8);
            nq5 T = uy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            c9d.j(e2);
            return null;
        }
    }

    @Override
    public final fp5 newCameraUpdateLatLngBounds(hp5 hp5Var, int i) {
        LatLngBounds latLngBounds = ((y55) hp5Var).a;
        try {
            gpd gpdVar = i4e.a;
            o5f.i(gpdVar, "CameraUpdateFactory is not initialized");
            Parcel R = gpdVar.R();
            oud.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = gpdVar.Q(R, 10);
            nq5 T = uy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            c9d.j(e2);
            return null;
        }
    }

    @Override
    public final fp5 newCameraUpdateLatLngZoom(np5 np5Var, float f2) {
        LatLng latLng = new LatLng(np5Var.a, np5Var.b);
        try {
            gpd gpdVar = i4e.a;
            o5f.i(gpdVar, "CameraUpdateFactory is not initialized");
            Parcel R = gpdVar.R();
            oud.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = gpdVar.Q(R, 9);
            nq5 T = uy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            c9d.j(e2);
            return null;
        }
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final gp5 onCreateCircleOptions() {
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
    public final ip5 onCreateLatLngBoundsBuilder() {
        tm4 tm4Var = new tm4((byte) 6);
        h56 h56Var = new h56((byte) 0);
        h56Var.b = Double.POSITIVE_INFINITY;
        h56Var.c = Double.NEGATIVE_INFINITY;
        h56Var.d = Double.NaN;
        h56Var.e = Double.NaN;
        tm4Var.b = h56Var;
        return tm4Var;
    }

    @Override
    public final kp5 onCreateMapView(Context context) {
        ao2 ao2Var = new ao2((byte) 6, false);
        ao2Var.b = new pu(ao2Var, context);
        return ao2Var;
    }

    @Override
    public final lp5 onCreateMarkerOptions() {
        so4 so4Var = new so4((byte) 6, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        so4Var.b = obj;
        return so4Var;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                jh6.j(op9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        jh6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final Object zza() {
        ek6 ek6Var = ivf.n;
        ek6 ek6Var2 = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        o5f.h(te1Var);
        o5f.e("Must be called from the main thread.");
        return te1Var.e.a;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void l2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void D0(vd2 vd2Var) {
    }

    @Override
    public final void F(vd2 vd2Var) {
    }

    @Override
    public final void H1(vd2 vd2Var) {
    }

    @Override
    public final void J1(vd2 vd2Var) {
    }

    @Override
    public final void K0(vd2 vd2Var) {
    }

    @Override
    public final void O(vd2 vd2Var) {
    }

    @Override
    public final void O0(vd2 vd2Var) {
    }

    @Override
    public final void O1(vd2 vd2Var) {
    }

    @Override
    public final void Q(vd2 vd2Var) {
    }

    @Override
    public final void S(pa7 pa7Var) {
    }

    @Override
    public final void W0(vd2 vd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(vd2 vd2Var) {
    }

    @Override
    public final void c1(vd2 vd2Var) {
    }

    @Override
    public final void d0(pa7 pa7Var) {
    }

    @Override
    public final void f2(vd2 vd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void j0(vd2 vd2Var) {
    }

    @Override
    public final void j1(vd2 vd2Var) {
    }

    @Override
    public final void k(vd2 vd2Var) {
    }

    @Override
    public final void n2(vd2 vd2Var) {
    }

    @Override
    public final void p1(ma7 ma7Var) {
    }

    @Override
    public final void x1(vd2 vd2Var) {
    }

    @Override
    public final void z(vd2 vd2Var) {
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void b2(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void i1(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
    }

    @Override
    public final void u(vd2 vd2Var, float f2, float f3) {
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
