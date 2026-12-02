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
public final class raf implements js2, a43, cf9, w8c, abe, il5, e29, IMapsProvider, afc, fd2, snc, m40 {
    public static raf G;
    public static raf b;
    public final byte a;
    public static final raf c = new raf((byte) 1);
    public static final raf d = new raf((byte) 2);
    public static final raf e = new raf((byte) 3);
    public static final raf f = new raf((byte) 4);
    public static final raf h = new raf((byte) 5);
    public static final raf n = new raf((byte) 6);
    public static final raf r = new raf((byte) 7);
    public static final raf s = new raf((byte) 8);
    public static final raf w = new raf((byte) 9);
    public static final raf x = new raf((byte) 10);
    public static final raf y = new raf((byte) 11);
    public static final raf E = new raf((byte) 12);
    public static final raf F = new raf((byte) 13);

    public raf(byte b2) {
        this.a = b2;
    }

    public static void k(j7d j7dVar, boolean z) {
        String str;
        ps0 ps0Var;
        xr9 xr9Var;
        y6d g = c7d.g(j7dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(j7dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        dn9.s(str, sb);
        if (z && g != null && (xr9Var = g.y) != null) {
            if (xr9Var.h0 && xr9Var.a0 != null) {
                xr9Var.t0();
                xr9Var.s0();
            }
        } else if (z && g != null && (ps0Var = g.p) != null && ps0Var.G) {
            ps0Var.g();
            ps0Var.f();
        }
    }

    public static synchronized void n() {
        synchronized (raf.class) {
            if (b == null) {
                b = new raf((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(om omVar) {
        return false;
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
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
    public final String M0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(t87 t87Var) {
        return true;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    @Override
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new t59(le0.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            default:
                return new t4e((pk7) rn2Var.b(pk7.class));
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void a(p54 p54Var) {
        p54Var.a(pte.class, v5e.a);
        p54Var.a(j4f.class, kie.a);
        p54Var.a(qte.class, z5e.a);
        p54Var.a(iue.class, k6e.a);
        p54Var.a(wte.class, j6e.a);
        p54Var.a(eue.class, t6e.a);
        p54Var.a(uoe.class, s1e.a);
        p54Var.a(roe.class, o1e.a);
        p54Var.a(rqe.class, u3e.a);
        p54Var.a(a3f.class, age.a);
        p54Var.a(qoe.class, i1e.a);
        p54Var.a(ioe.class, c1e.a);
        p54Var.a(awe.class, p8e.a);
        p54Var.a(h7f.class, d3e.a);
        p54Var.a(ype.class, o3e.a);
        p54Var.a(spe.class, x2e.a);
        p54Var.a(bwe.class, x8e.a);
        p54Var.a(n2f.class, lfe.a);
        p54Var.a(o2f.class, qfe.a);
        p54Var.a(i2f.class, efe.a);
        p54Var.a(zue.class, v7e.a);
        p54Var.a(c7f.class, fxd.a);
        p54Var.a(hve.class, a8e.a);
        p54Var.a(jwe.class, c9e.a);
        p54Var.a(xwe.class, n9e.a);
        p54Var.a(pwe.class, l9e.a);
        p54Var.a(owe.class, d9e.a);
        p54Var.a(uze.class, ebe.a);
        p54Var.a(uo6.class, jbe.a);
        p54Var.a(i0f.class, vbe.a);
        p54Var.a(d0f.class, pbe.a);
        p54Var.a(yue.class, r7e.a);
        p54Var.a(j0f.class, ace.a);
        p54Var.a(t0f.class, hde.a);
        p54Var.a(y0f.class, mde.a);
        p54Var.a(z0f.class, wde.a);
        p54Var.a(z1f.class, see.a);
        p54Var.a(y1f.class, yee.a);
        p54Var.a(pze.class, t9e.a);
        p54Var.a(ure.class, j5e.a);
        p54Var.a(pye.class, pae.a);
        p54Var.a(mxe.class, iae.a);
        p54Var.a(fze.class, vae.a);
        p54Var.a(v2f.class, vfe.a);
        p54Var.a(v4f.class, gje.a);
        p54Var.a(ile.class, eyd.a);
        p54Var.a(vke.class, txd.a);
        p54Var.a(pke.class, pxd.a);
        p54Var.a(ale.class, zxd.a);
        p54Var.a(tle.class, izd.a);
        p54Var.a(nle.class, czd.a);
        p54Var.a(zle.class, mzd.a);
        p54Var.a(kme.class, uzd.a);
        p54Var.a(pme.class, zzd.a);
        p54Var.a(tme.class, d0e.a);
        p54Var.a(dne.class, j0e.a);
        p54Var.a(vpd.class, nwd.a);
        p54Var.a(hqd.class, vwd.a);
        p54Var.a(aqd.class, twd.a);
        p54Var.a(bre.class, x4e.a);
        p54Var.a(zoe.class, z1e.a);
        p54Var.a(qld.class, qqd.a);
        p54Var.a(ild.class, vqd.a);
        p54Var.a(gpe.class, k2e.a);
        p54Var.a(bmd.class, zqd.a);
        p54Var.a(wld.class, erd.a);
        p54Var.a(und.class, itd.a);
        p54Var.a(mnd.class, otd.a);
        p54Var.a(kmd.class, ird.a);
        p54Var.a(fmd.class, ord.a);
        p54Var.a(eod.class, std.a);
        p54Var.a(xnd.class, xtd.a);
        p54Var.a(lod.class, gud.a);
        p54Var.a(jod.class, kud.a);
        p54Var.a(spd.class, bwd.a);
        p54Var.a(ppd.class, hwd.a);
        p54Var.a(wod.class, qud.a);
        p54Var.a(qod.class, yud.a);
        p54Var.a(dpd.class, gvd.a);
        p54Var.a(apd.class, mvd.a);
        p54Var.a(h6f.class, tge.a);
        p54Var.a(d5f.class, d2e.a);
        p54Var.a(t5f.class, m7e.a);
        p54Var.a(p5f.class, h7e.a);
        p54Var.a(h5f.class, i3e.a);
        p54Var.a(bjb.class, lge.a);
        p54Var.a(v5f.class, fge.a);
        p54Var.a(i6f.class, yge.a);
        p54Var.a(zda.class, y3e.a);
        p54Var.a(t6f.class, pje.a);
        p54Var.a(s6f.class, vje.a);
        p54Var.a(iob.class, oje.a);
        p54Var.a(b3f.class, rhe.a);
        p54Var.a(wqe.class, f4e.a);
        p54Var.a(cse.class, q5e.a);
        p54Var.a(kke.class, jxd.a);
        p54Var.a(dqe.class, t3e.a);
        p54Var.a(gre.class, d5e.a);
        p54Var.a(mpe.class, q2e.a);
        p54Var.a(sue.class, c7e.a);
        p54Var.a(jue.class, y6e.a);
        p54Var.a(cld.class, nqd.a);
        p54Var.a(k4f.class, qie.a);
        p54Var.a(u4f.class, cje.a);
        p54Var.a(r4f.class, vie.a);
        p54Var.a(eke.class, zwd.a);
        p54Var.a(coe.class, v0e.a);
        p54Var.a(vne.class, p0e.a);
        p54Var.a(ene.class, o0e.a);
        p54Var.a(mve.class, e8e.a);
        p54Var.a(vve.class, l8e.a);
        p54Var.a(nve.class, k8e.a);
        p54Var.a(ind.class, vsd.a);
        p54Var.a(dnd.class, btd.a);
        p54Var.a(i1f.class, xde.a);
        p54Var.a(t1f.class, mee.a);
        p54Var.a(m1f.class, bee.a);
        p54Var.a(n1f.class, lee.a);
        p54Var.a(lpd.class, svd.a);
        p54Var.a(gpd.class, yvd.a);
        p54Var.a(w3f.class, eie.a);
        p54Var.a(s3f.class, yhe.a);
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ji6 ji6Var = lqd.H;
        iid iidVar = (iid) ((tsf) obj).k();
        iidVar.W(iidVar.R(), 19);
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
    public final pnc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new bz9();
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final h38 e(el5 el5Var, al5 al5Var) {
        return new hl5(el5Var, al5Var);
    }

    @Override
    public final pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo11get() {
        return new hi5(Executors.newSingleThreadExecutor(), (byte) 1);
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
        synchronized (to6.class) {
            to6.a(context);
        }
    }

    public final t5f j(dr4 dr4Var) {
        String str = dr4Var.t;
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
                    return new cs((byte) 0);
                case 1:
                    return new lp5();
                case 2:
                    return new qp5(null);
                case 3:
                    return new cs((byte) 1);
                case 4:
                    return new vua();
            }
        }
        of6.i(z00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean j1(t87 t87Var) {
        return cq1.a(t87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        return false;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final asb l2() {
        return null;
    }

    @Override
    public final rn5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    bwe.a(openRawResource);
                    bwe.a(byteArrayOutputStream);
                    ko6 ko6Var = new ko6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = ko6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    public final boolean m(dr4 dr4Var) {
        String str = dr4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final nn5 newCameraUpdateLatLng(vn5 vn5Var) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLng);
            Parcel Q = tmdVar.Q(R, 8);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final nn5 newCameraUpdateLatLngBounds(pn5 pn5Var, int i) {
        LatLngBounds latLngBounds = ((f45) pn5Var).a;
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = tmdVar.Q(R, 10);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final nn5 newCameraUpdateLatLngZoom(vn5 vn5Var, float f2) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        try {
            tmd tmdVar = v1e.a;
            v2f.i(tmdVar, "CameraUpdateFactory is not initialized");
            Parcel R = tmdVar.R();
            csd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = tmdVar.Q(R, 9);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new e45(new uu2(T));
        } catch (RemoteException e2) {
            h7d.k(e2);
            return null;
        }
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final on5 onCreateCircleOptions() {
        zo3 zo3Var = new zo3((byte) 7, false);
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
        zo3Var.b = obj;
        return zo3Var;
    }

    @Override
    public final qn5 onCreateLatLngBoundsBuilder() {
        nz3 nz3Var = new nz3((byte) 9);
        m36 m36Var = new m36((byte) 0);
        m36Var.b = Double.POSITIVE_INFINITY;
        m36Var.c = Double.NEGATIVE_INFINITY;
        m36Var.d = Double.NaN;
        m36Var.e = Double.NaN;
        nz3Var.b = m36Var;
        return nz3Var;
    }

    @Override
    public final sn5 onCreateMapView(Context context) {
        rn2 rn2Var = new rn2((byte) 6, false);
        rn2Var.b = new eu(rn2Var, context);
        return rn2Var;
    }

    @Override
    public final tn5 onCreateMarkerOptions() {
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
        return new hl5(el5.o, null);
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                of6.i(dn9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        of6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k11.u(ld2Var.getContext(), str);
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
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
        ji6 ji6Var = usf.n;
        ji6 ji6Var2 = ie1.l;
        v2f.e("Must be called from the main thread.");
        ie1 ie1Var = ie1.n;
        v2f.h(ie1Var);
        v2f.e("Must be called from the main thread.");
        return ie1Var.e.a;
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
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void C0(ld2 ld2Var) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void G1(ld2 ld2Var) {
    }

    @Override
    public final void I1(ld2 ld2Var) {
    }

    @Override
    public final void J0(ld2 ld2Var) {
    }

    @Override
    public final void N0(ld2 ld2Var) {
    }

    @Override
    public final void N1(ld2 ld2Var) {
    }

    @Override
    public final void O(ld2 ld2Var) {
    }

    @Override
    public final void Q(ld2 ld2Var) {
    }

    @Override
    public final void T(t87 t87Var) {
    }

    @Override
    public final void T0(ld2 ld2Var) {
    }

    @Override
    public final void X0(ld2 ld2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(ld2 ld2Var) {
    }

    @Override
    public final void d0(t87 t87Var) {
    }

    @Override
    public final void e2(ld2 ld2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void m2(ld2 ld2Var) {
    }

    @Override
    public final void n1(q87 q87Var) {
    }

    @Override
    public final void v1(ld2 ld2Var) {
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(ld2 ld2Var, r88 r88Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
    }

    @Override
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void f1(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
