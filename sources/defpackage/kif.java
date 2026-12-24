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
public final class kif implements ct2, s43, pk9, xfc, vie, ko5, w79, IMapsProvider, xlc, rd2, kvc, y40 {
    public static kif G;
    public static kif b;
    public final byte a;
    public static final kif c = new kif((byte) 1);
    public static final kif d = new kif((byte) 2);
    public static final kif e = new kif((byte) 3);
    public static final kif f = new kif((byte) 4);
    public static final kif h = new kif((byte) 5);
    public static final kif n = new kif((byte) 6);
    public static final kif r = new kif((byte) 7);
    public static final kif s = new kif((byte) 8);
    public static final kif w = new kif((byte) 9);
    public static final kif x = new kif((byte) 10);
    public static final kif y = new kif((byte) 11);
    public static final kif E = new kif((byte) 12);
    public static final kif F = new kif((byte) 13);

    public kif(byte b2) {
        this.a = b2;
    }

    public static void d(ffd ffdVar, boolean z) {
        String str;
        ws0 ws0Var;
        hx9 hx9Var;
        wed g = zed.g(ffdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(ffdVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        nu9.s(str, sb);
        if (z && g != null && (hx9Var = g.y) != null) {
            if (hx9Var.h0 && hx9Var.a0 != null) {
                hx9Var.t0();
                hx9Var.s0();
            }
        } else if (z && g != null && (ws0Var = g.p) != null && ws0Var.G) {
            ws0Var.g();
            ws0Var.f();
        }
    }

    public static synchronized void m() {
        synchronized (kif.class) {
            if (b == null) {
                b = new kif((byte) 0);
            }
        }
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 1:
                Object j = ko2Var.j(new kb9(xe0.class, Executor.class));
                j.getClass();
                return new l84((Executor) j);
            default:
                return new nce((eo7) ko2Var.b(eo7.class));
        }
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void a(l64 l64Var) {
        l64Var.a(j1f.class, pde.a);
        l64Var.a(dcf.class, eqe.a);
        l64Var.a(k1f.class, tde.a);
        l64Var.a(c2f.class, eee.a);
        l64Var.a(q1f.class, dee.a);
        l64Var.a(y1f.class, nee.a);
        l64Var.a(owe.class, m9e.a);
        l64Var.a(lwe.class, i9e.a);
        l64Var.a(lye.class, obe.a);
        l64Var.a(uaf.class, vne.a);
        l64Var.a(kwe.class, c9e.a);
        l64Var.a(cwe.class, w8e.a);
        l64Var.a(u3f.class, kge.a);
        l64Var.a(bff.class, xae.a);
        l64Var.a(sxe.class, ibe.a);
        l64Var.a(mxe.class, rae.a);
        l64Var.a(v3f.class, sge.a);
        l64Var.a(haf.class, gne.a);
        l64Var.a(iaf.class, lne.a);
        l64Var.a(caf.class, zme.a);
        l64Var.a(t2f.class, pfe.a);
        l64Var.a(wef.class, a5e.a);
        l64Var.a(b3f.class, ufe.a);
        l64Var.a(d4f.class, xge.a);
        l64Var.a(r4f.class, ihe.a);
        l64Var.a(j4f.class, ghe.a);
        l64Var.a(i4f.class, yge.a);
        l64Var.a(o7f.class, zie.a);
        l64Var.a(ss6.class, eje.a);
        l64Var.a(c8f.class, qje.a);
        l64Var.a(x7f.class, kje.a);
        l64Var.a(s2f.class, lfe.a);
        l64Var.a(d8f.class, vje.a);
        l64Var.a(n8f.class, cle.a);
        l64Var.a(s8f.class, hle.a);
        l64Var.a(t8f.class, rle.a);
        l64Var.a(t9f.class, nme.a);
        l64Var.a(s9f.class, tme.a);
        l64Var.a(j7f.class, ohe.a);
        l64Var.a(oze.class, dde.a);
        l64Var.a(j6f.class, kie.a);
        l64Var.a(g5f.class, die.a);
        l64Var.a(z6f.class, qie.a);
        l64Var.a(paf.class, qne.a);
        l64Var.a(pcf.class, are.a);
        l64Var.a(cte.class, z5e.a);
        l64Var.a(pse.class, o5e.a);
        l64Var.a(jse.class, j5e.a);
        l64Var.a(use.class, u5e.a);
        l64Var.a(nte.class, c7e.a);
        l64Var.a(hte.class, w6e.a);
        l64Var.a(tte.class, g7e.a);
        l64Var.a(eue.class, o7e.a);
        l64Var.a(jue.class, t7e.a);
        l64Var.a(nue.class, x7e.a);
        l64Var.a(xue.class, d8e.a);
        l64Var.a(pxd.class, j4e.a);
        l64Var.a(byd.class, r4e.a);
        l64Var.a(uxd.class, p4e.a);
        l64Var.a(vye.class, rce.a);
        l64Var.a(twe.class, t9e.a);
        l64Var.a(ktd.class, kyd.a);
        l64Var.a(ctd.class, pyd.a);
        l64Var.a(axe.class, eae.a);
        l64Var.a(vtd.class, uyd.a);
        l64Var.a(qtd.class, zyd.a);
        l64Var.a(ovd.class, e1e.a);
        l64Var.a(gvd.class, k1e.a);
        l64Var.a(eud.class, dzd.a);
        l64Var.a(ztd.class, jzd.a);
        l64Var.a(yvd.class, o1e.a);
        l64Var.a(rvd.class, t1e.a);
        l64Var.a(fwd.class, c2e.a);
        l64Var.a(dwd.class, g2e.a);
        l64Var.a(mxd.class, x3e.a);
        l64Var.a(jxd.class, d4e.a);
        l64Var.a(qwd.class, m2e.a);
        l64Var.a(kwd.class, u2e.a);
        l64Var.a(xwd.class, c3e.a);
        l64Var.a(uwd.class, i3e.a);
        l64Var.a(bef.class, ooe.a);
        l64Var.a(xcf.class, x9e.a);
        l64Var.a(ndf.class, gfe.a);
        l64Var.a(jdf.class, bfe.a);
        l64Var.a(bdf.class, cbe.a);
        l64Var.a(xdf.class, goe.a);
        l64Var.a(pdf.class, aoe.a);
        l64Var.a(cef.class, toe.a);
        l64Var.a(cdf.class, sbe.a);
        l64Var.a(nef.class, jre.a);
        l64Var.a(mef.class, pre.a);
        l64Var.a(jef.class, ire.a);
        l64Var.a(vaf.class, lpe.a);
        l64Var.a(qye.class, zbe.a);
        l64Var.a(wze.class, kde.a);
        l64Var.a(ese.class, e5e.a);
        l64Var.a(xxe.class, nbe.a);
        l64Var.a(aze.class, xce.a);
        l64Var.a(gxe.class, kae.a);
        l64Var.a(m2f.class, wee.a);
        l64Var.a(d2f.class, see.a);
        l64Var.a(wsd.class, hyd.a);
        l64Var.a(ecf.class, kqe.a);
        l64Var.a(ocf.class, wqe.a);
        l64Var.a(lcf.class, pqe.a);
        l64Var.a(yre.class, v4e.a);
        l64Var.a(wve.class, p8e.a);
        l64Var.a(pve.class, j8e.a);
        l64Var.a(yue.class, i8e.a);
        l64Var.a(g3f.class, zfe.a);
        l64Var.a(p3f.class, gge.a);
        l64Var.a(h3f.class, fge.a);
        l64Var.a(cvd.class, r0e.a);
        l64Var.a(xud.class, x0e.a);
        l64Var.a(c9f.class, sle.a);
        l64Var.a(n9f.class, hme.a);
        l64Var.a(g9f.class, wle.a);
        l64Var.a(h9f.class, gme.a);
        l64Var.a(fxd.class, o3e.a);
        l64Var.a(axd.class, u3e.a);
        l64Var.a(qbf.class, ype.a);
        l64Var.a(mbf.class, spe.a);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ql6 ql6Var = fyd.H;
        cqd cqdVar = (cqd) ((n0g) obj).k();
        cqdVar.W(cqdVar.R(), 19);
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

    public final qdf c(is4 is4Var) {
        String str = is4Var.t;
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
                    return new os5();
                case 2:
                    return new ts5(null);
                case 3:
                    return new qs((byte) 1);
                case 4:
                    return new t0b();
            }
        }
        vi6.i(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final q88 e(go5 go5Var, co5 co5Var) {
        return new jo5(go5Var, co5Var);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final hvc f(Class cls, t43 t43Var) {
        t43Var.getClass();
        return new l4a();
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final hvc g(uk2 uk2Var, t43 t43Var) {
        return m0c.a(this, uk2Var, t43Var);
    }

    @Override
    public final Object mo8get() {
        return new kl5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748868;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                vi6.i(nu9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        vi6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean h0() {
        return false;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (rs6.class) {
            rs6.f(context);
        }
    }

    public final boolean j(is4 is4Var) {
        String str = is4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final tq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    v3f.a(openRawResource);
                    v3f.a(byteArrayOutputStream);
                    is6 is6Var = new is6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = is6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final pq5 newCameraUpdateLatLng(xq5 xq5Var) {
        LatLng latLng = new LatLng(xq5Var.a, xq5Var.b);
        try {
            nud nudVar = l9e.a;
            raf.i(nudVar, "CameraUpdateFactory is not initialized");
            Parcel R = nudVar.R();
            xzd.b(R, latLng);
            Parcel Q = nudVar.Q(R, 8);
            xr5 T = o08.T(Q.readStrongBinder());
            Q.recycle();
            return new a75(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hed.g(e2);
            return null;
        }
    }

    @Override
    public final pq5 newCameraUpdateLatLngBounds(rq5 rq5Var, int i) {
        LatLngBounds latLngBounds = ((b75) rq5Var).a;
        try {
            nud nudVar = l9e.a;
            raf.i(nudVar, "CameraUpdateFactory is not initialized");
            Parcel R = nudVar.R();
            xzd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = nudVar.Q(R, 10);
            xr5 T = o08.T(Q.readStrongBinder());
            Q.recycle();
            return new a75(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hed.g(e2);
            return null;
        }
    }

    @Override
    public final pq5 newCameraUpdateLatLngZoom(xq5 xq5Var, float f2) {
        LatLng latLng = new LatLng(xq5Var.a, xq5Var.b);
        try {
            nud nudVar = l9e.a;
            raf.i(nudVar, "CameraUpdateFactory is not initialized");
            Parcel R = nudVar.R();
            xzd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = nudVar.Q(R, 9);
            xr5 T = o08.T(Q.readStrongBinder());
            Q.recycle();
            return new a75(new dl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hed.g(e2);
            return null;
        }
    }

    @Override
    public final qq5 onCreateCircleOptions() {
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
    public final sq5 onCreateLatLngBoundsBuilder() {
        en4 en4Var = new en4((byte) 5);
        r66 r66Var = new r66((byte) 0);
        r66Var.b = Double.POSITIVE_INFINITY;
        r66Var.c = Double.NEGATIVE_INFINITY;
        r66Var.d = Double.NaN;
        r66Var.e = Double.NaN;
        en4Var.b = r66Var;
        return en4Var;
    }

    @Override
    public final uq5 onCreateMapView(Context context) {
        ko2 ko2Var = new ko2((byte) 5, false);
        ko2Var.b = new k9a(ko2Var, context);
        return ko2Var;
    }

    @Override
    public final vq5 onCreateMarkerOptions() {
        gm3 gm3Var = new gm3((byte) 10, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        gm3Var.b = obj;
        return gm3Var;
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final q88 q() {
        return new jo5(go5.o, null);
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final ryb x2() {
        return null;
    }

    @Override
    public final Object zza() {
        ql6 ql6Var = o0g.n;
        ql6 ql6Var2 = se1.l;
        raf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        raf.h(se1Var);
        raf.e("Must be called from the main thread.");
        return se1Var.e.a;
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w2() {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void g1(yd2 yd2Var) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void p2(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
