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
public final class qaf implements ks2, b43, cf9, w8c, zae, jl5, e29, IMapsProvider, afc, gd2, snc, n40 {
    public static qaf G;
    public static qaf b;
    public final byte a;
    public static final qaf c = new qaf((byte) 1);
    public static final qaf d = new qaf((byte) 2);
    public static final qaf e = new qaf((byte) 3);
    public static final qaf f = new qaf((byte) 4);
    public static final qaf h = new qaf((byte) 5);
    public static final qaf n = new qaf((byte) 6);
    public static final qaf r = new qaf((byte) 7);
    public static final qaf s = new qaf((byte) 8);
    public static final qaf w = new qaf((byte) 9);
    public static final qaf x = new qaf((byte) 10);
    public static final qaf y = new qaf((byte) 11);
    public static final qaf E = new qaf((byte) 12);
    public static final qaf F = new qaf((byte) 13);

    public qaf(byte b2) {
        this.a = b2;
    }

    public static void k(j7d j7dVar, boolean z) {
        String str;
        qs0 qs0Var;
        xr9 xr9Var;
        z6d g = c7d.g(j7dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(j7dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        ep9.r(str, sb);
        if (z && g != null && (xr9Var = g.y) != null) {
            if (xr9Var.h0 && xr9Var.a0 != null) {
                xr9Var.t0();
                xr9Var.s0();
            }
        } else if (z && g != null && (qs0Var = g.p) != null && qs0Var.G) {
            qs0Var.g();
            qs0Var.f();
        }
    }

    public static synchronized void n() {
        synchronized (qaf.class) {
            if (b == null) {
                b = new qaf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(pm pmVar) {
        return false;
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final ij8 J1() {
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
    public final String M0(md2 md2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(md2 md2Var) {
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return true;
    }

    @Override
    public final lw1 S() {
        return null;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        return false;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 1:
                Object j = sn2Var.j(new t59(me0.class, Executor.class));
                j.getClass();
                return new r74((Executor) j);
            default:
                return new s4e((pk7) sn2Var.b(pk7.class));
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void a(q54 q54Var) {
        q54Var.a(ote.class, u5e.a);
        q54Var.a(i4f.class, jie.a);
        q54Var.a(pte.class, y5e.a);
        q54Var.a(hue.class, j6e.a);
        q54Var.a(vte.class, i6e.a);
        q54Var.a(due.class, s6e.a);
        q54Var.a(toe.class, r1e.a);
        q54Var.a(qoe.class, n1e.a);
        q54Var.a(qqe.class, t3e.a);
        q54Var.a(z2f.class, zfe.a);
        q54Var.a(poe.class, h1e.a);
        q54Var.a(hoe.class, b1e.a);
        q54Var.a(zve.class, o8e.a);
        q54Var.a(g7f.class, c3e.a);
        q54Var.a(xpe.class, n3e.a);
        q54Var.a(rpe.class, w2e.a);
        q54Var.a(awe.class, w8e.a);
        q54Var.a(m2f.class, kfe.a);
        q54Var.a(n2f.class, pfe.a);
        q54Var.a(h2f.class, dfe.a);
        q54Var.a(yue.class, u7e.a);
        q54Var.a(b7f.class, exd.a);
        q54Var.a(gve.class, z7e.a);
        q54Var.a(iwe.class, b9e.a);
        q54Var.a(wwe.class, m9e.a);
        q54Var.a(owe.class, k9e.a);
        q54Var.a(nwe.class, c9e.a);
        q54Var.a(tze.class, dbe.a);
        q54Var.a(vo6.class, ibe.a);
        q54Var.a(h0f.class, ube.a);
        q54Var.a(c0f.class, obe.a);
        q54Var.a(xue.class, q7e.a);
        q54Var.a(i0f.class, zbe.a);
        q54Var.a(s0f.class, gde.a);
        q54Var.a(x0f.class, lde.a);
        q54Var.a(y0f.class, vde.a);
        q54Var.a(y1f.class, ree.a);
        q54Var.a(x1f.class, xee.a);
        q54Var.a(oze.class, s9e.a);
        q54Var.a(tre.class, i5e.a);
        q54Var.a(oye.class, oae.a);
        q54Var.a(lxe.class, hae.a);
        q54Var.a(eze.class, uae.a);
        q54Var.a(u2f.class, ufe.a);
        q54Var.a(u4f.class, fje.a);
        q54Var.a(hle.class, dyd.a);
        q54Var.a(uke.class, sxd.a);
        q54Var.a(oke.class, oxd.a);
        q54Var.a(zke.class, yxd.a);
        q54Var.a(sle.class, hzd.a);
        q54Var.a(mle.class, bzd.a);
        q54Var.a(yle.class, lzd.a);
        q54Var.a(jme.class, tzd.a);
        q54Var.a(ome.class, yzd.a);
        q54Var.a(sme.class, c0e.a);
        q54Var.a(cne.class, i0e.a);
        q54Var.a(upd.class, mwd.a);
        q54Var.a(gqd.class, uwd.a);
        q54Var.a(zpd.class, swd.a);
        q54Var.a(are.class, w4e.a);
        q54Var.a(yoe.class, y1e.a);
        q54Var.a(pld.class, pqd.a);
        q54Var.a(hld.class, uqd.a);
        q54Var.a(fpe.class, j2e.a);
        q54Var.a(amd.class, yqd.a);
        q54Var.a(vld.class, drd.a);
        q54Var.a(tnd.class, htd.a);
        q54Var.a(lnd.class, ntd.a);
        q54Var.a(jmd.class, hrd.a);
        q54Var.a(emd.class, nrd.a);
        q54Var.a(dod.class, rtd.a);
        q54Var.a(wnd.class, wtd.a);
        q54Var.a(kod.class, fud.a);
        q54Var.a(iod.class, jud.a);
        q54Var.a(rpd.class, awd.a);
        q54Var.a(opd.class, gwd.a);
        q54Var.a(vod.class, pud.a);
        q54Var.a(pod.class, xud.a);
        q54Var.a(cpd.class, fvd.a);
        q54Var.a(zod.class, lvd.a);
        q54Var.a(g6f.class, sge.a);
        q54Var.a(c5f.class, c2e.a);
        q54Var.a(s5f.class, l7e.a);
        q54Var.a(o5f.class, g7e.a);
        q54Var.a(g5f.class, h3e.a);
        q54Var.a(bjb.class, kge.a);
        q54Var.a(u5f.class, ege.a);
        q54Var.a(h6f.class, xge.a);
        q54Var.a(zda.class, x3e.a);
        q54Var.a(s6f.class, oje.a);
        q54Var.a(r6f.class, uje.a);
        q54Var.a(iob.class, nje.a);
        q54Var.a(a3f.class, qhe.a);
        q54Var.a(vqe.class, e4e.a);
        q54Var.a(bse.class, p5e.a);
        q54Var.a(jke.class, ixd.a);
        q54Var.a(cqe.class, s3e.a);
        q54Var.a(fre.class, c5e.a);
        q54Var.a(lpe.class, p2e.a);
        q54Var.a(rue.class, b7e.a);
        q54Var.a(iue.class, x6e.a);
        q54Var.a(bld.class, mqd.a);
        q54Var.a(j4f.class, pie.a);
        q54Var.a(t4f.class, bje.a);
        q54Var.a(q4f.class, uie.a);
        q54Var.a(dke.class, ywd.a);
        q54Var.a(boe.class, u0e.a);
        q54Var.a(une.class, o0e.a);
        q54Var.a(dne.class, n0e.a);
        q54Var.a(lve.class, d8e.a);
        q54Var.a(uve.class, k8e.a);
        q54Var.a(mve.class, j8e.a);
        q54Var.a(hnd.class, usd.a);
        q54Var.a(cnd.class, atd.a);
        q54Var.a(h1f.class, wde.a);
        q54Var.a(s1f.class, lee.a);
        q54Var.a(l1f.class, aee.a);
        q54Var.a(m1f.class, kee.a);
        q54Var.a(kpd.class, rvd.a);
        q54Var.a(fpd.class, xvd.a);
        q54Var.a(v3f.class, die.a);
        q54Var.a(r3f.class, xhe.a);
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ki6 ki6Var = kqd.H;
        hid hidVar = (hid) ((ssf) obj).k();
        hidVar.W(hidVar.R(), 19);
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
    public final pnc c(Class cls, c43 c43Var) {
        c43Var.getClass();
        return new bz9();
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final h38 e(fl5 fl5Var, bl5 bl5Var) {
        return new il5(fl5Var, bl5Var);
    }

    @Override
    public final pnc f(ak2 ak2Var, c43 c43Var) {
        return zzb.a(this, ak2Var, c43Var);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo11get() {
        return new ii5(Executors.newSingleThreadExecutor(), (byte) 1);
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
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (uo6.class) {
            uo6.a(context);
        }
    }

    public final s5f j(er4 er4Var) {
        String str = er4Var.t;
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
                    return new ds((byte) 0);
                case 1:
                    return new mp5();
                case 2:
                    return new rp5(null);
                case 3:
                    return new ds((byte) 1);
                case 4:
                    return new vua();
            }
        }
        pf6.i(a10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean j1(u87 u87Var) {
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
        return null;
    }

    @Override
    public final sn5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    awe.a(openRawResource);
                    awe.a(byteArrayOutputStream);
                    lo6 lo6Var = new lo6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = lo6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    public final boolean m(er4 er4Var) {
        String str = er4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final on5 newCameraUpdateLatLng(wn5 wn5Var) {
        LatLng latLng = new LatLng(wn5Var.a, wn5Var.b);
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLng);
            Parcel Q = smdVar.Q(R, 8);
            wo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new f45(new vu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final on5 newCameraUpdateLatLngBounds(qn5 qn5Var, int i) {
        LatLngBounds latLngBounds = ((g45) qn5Var).a;
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = smdVar.Q(R, 10);
            wo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new f45(new vu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final on5 newCameraUpdateLatLngZoom(wn5 wn5Var, float f2) {
        LatLng latLng = new LatLng(wn5Var.a, wn5Var.b);
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = smdVar.Q(R, 9);
            wo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new f45(new vu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final pn5 onCreateCircleOptions() {
        ap3 ap3Var = new ap3((byte) 7, false);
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
        ap3Var.b = obj;
        return ap3Var;
    }

    @Override
    public final rn5 onCreateLatLngBoundsBuilder() {
        oz3 oz3Var = new oz3((byte) 9);
        n36 n36Var = new n36((byte) 0);
        n36Var.b = Double.POSITIVE_INFINITY;
        n36Var.c = Double.NEGATIVE_INFINITY;
        n36Var.d = Double.NaN;
        n36Var.e = Double.NaN;
        oz3Var.b = n36Var;
        return oz3Var;
    }

    @Override
    public final tn5 onCreateMapView(Context context) {
        sn2 sn2Var = new sn2((byte) 6, false);
        sn2Var.b = new fu(sn2Var, context);
        return sn2Var;
    }

    @Override
    public final un5 onCreateMarkerOptions() {
        gj4 gj4Var = new gj4((byte) 6, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        gj4Var.b = obj;
        return gj4Var;
    }

    @Override
    public final h38 q() {
        return new il5(fl5.o, null);
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                pf6.i(ep9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        pf6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final boolean w0(md2 md2Var) {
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
        ki6 ki6Var = tsf.n;
        ki6 ki6Var2 = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        u2f.h(je1Var);
        u2f.e("Must be called from the main thread.");
        return je1Var.e.a;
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
    public final void h() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(md2 md2Var) {
    }

    @Override
    public final void C0(md2 md2Var) {
    }

    @Override
    public final void G(md2 md2Var) {
    }

    @Override
    public final void G1(md2 md2Var) {
    }

    @Override
    public final void I1(md2 md2Var) {
    }

    @Override
    public final void J0(md2 md2Var) {
    }

    @Override
    public final void N0(md2 md2Var) {
    }

    @Override
    public final void N1(md2 md2Var) {
    }

    @Override
    public final void O(md2 md2Var) {
    }

    @Override
    public final void Q(md2 md2Var) {
    }

    @Override
    public final void T(u87 u87Var) {
    }

    @Override
    public final void T0(md2 md2Var) {
    }

    @Override
    public final void X0(md2 md2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(md2 md2Var) {
    }

    @Override
    public final void d0(u87 u87Var) {
    }

    @Override
    public final void e2(md2 md2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(md2 md2Var) {
    }

    @Override
    public final void j0(md2 md2Var) {
    }

    @Override
    public final void l(md2 md2Var) {
    }

    @Override
    public final void m2(md2 md2Var) {
    }

    @Override
    public final void n1(r87 r87Var) {
    }

    @Override
    public final void v1(md2 md2Var) {
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(md2 md2Var, int i) {
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
    }

    @Override
    public final void q1(md2 md2Var, int i) {
    }

    @Override
    public final void u0(md2 md2Var, long j) {
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void f1(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(md2 md2Var, float f2, float f3) {
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
