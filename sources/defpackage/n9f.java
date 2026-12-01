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
public final class n9f implements wr2, h33, ie9, y7c, x9e, nk5, j19, IMapsProvider, aec, sc2, qmc, z30 {
    public static n9f G;
    public static n9f b;
    public final byte a;
    public static final n9f c = new n9f((byte) 1);
    public static final n9f d = new n9f((byte) 2);
    public static final n9f e = new n9f((byte) 3);
    public static final n9f f = new n9f((byte) 4);
    public static final n9f h = new n9f((byte) 5);
    public static final n9f n = new n9f((byte) 6);
    public static final n9f r = new n9f((byte) 7);
    public static final n9f s = new n9f((byte) 8);
    public static final n9f w = new n9f((byte) 9);
    public static final n9f x = new n9f((byte) 10);
    public static final n9f y = new n9f((byte) 11);
    public static final n9f E = new n9f((byte) 12);
    public static final n9f F = new n9f((byte) 13);

    public n9f(byte b2) {
        this.a = b2;
    }

    public static void n(g6d g6dVar, boolean z) {
        String str;
        ds0 ds0Var;
        dr9 dr9Var;
        x5d g = a6d.g(g6dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(g6dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        jm9.r(str, sb);
        if (z && g != null && (dr9Var = g.y) != null) {
            if (dr9Var.h0 && dr9Var.a0 != null) {
                dr9Var.t0();
                dr9Var.s0();
            }
        } else if (z && g != null && (ds0Var = g.p) != null && ds0Var.G) {
            ds0Var.g();
            ds0Var.f();
        }
    }

    public static synchronized void p() {
        synchronized (n9f.class) {
            if (b == null) {
                b = new n9f((byte) 0);
            }
        }
    }

    @Override
    public final boolean A0(long j) {
        return false;
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final oi8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        return false;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new x49(yd0.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            default:
                return new p3e((uj7) dn2Var.a(uj7.class));
        }
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override
    public final n28 a(jk5 jk5Var, fk5 fk5Var) {
        return new mk5(jk5Var, fk5Var);
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        oh6 oh6Var = hpd.H;
        fhd fhdVar = (fhd) ((prf) obj).k();
        fhdVar.W(fhdVar.R(), 19);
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
    public final nmc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        return new hy9();
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void e(u44 u44Var) {
        u44Var.a(mse.class, s4e.a);
        u44Var.a(h3f.class, hhe.a);
        u44Var.a(nse.class, w4e.a);
        u44Var.a(fte.class, h5e.a);
        u44Var.a(tse.class, g5e.a);
        u44Var.a(bte.class, q5e.a);
        u44Var.a(rne.class, o0e.a);
        u44Var.a(one.class, k0e.a);
        u44Var.a(ope.class, q2e.a);
        u44Var.a(y1f.class, xee.a);
        u44Var.a(nne.class, e0e.a);
        u44Var.a(fne.class, yzd.a);
        u44Var.a(yue.class, m7e.a);
        u44Var.a(e6f.class, z1e.a);
        u44Var.a(voe.class, k2e.a);
        u44Var.a(poe.class, t1e.a);
        u44Var.a(zue.class, u7e.a);
        u44Var.a(l1f.class, iee.a);
        u44Var.a(m1f.class, nee.a);
        u44Var.a(g1f.class, bee.a);
        u44Var.a(xte.class, s6e.a);
        u44Var.a(z5f.class, cwd.a);
        u44Var.a(fue.class, x6e.a);
        u44Var.a(hve.class, z7e.a);
        u44Var.a(vve.class, k8e.a);
        u44Var.a(nve.class, i8e.a);
        u44Var.a(mve.class, a8e.a);
        u44Var.a(sye.class, bae.a);
        u44Var.a(ao6.class, gae.a);
        u44Var.a(gze.class, sae.a);
        u44Var.a(bze.class, mae.a);
        u44Var.a(wte.class, o6e.a);
        u44Var.a(hze.class, xae.a);
        u44Var.a(rze.class, ece.a);
        u44Var.a(wze.class, jce.a);
        u44Var.a(xze.class, tce.a);
        u44Var.a(x0f.class, pde.a);
        u44Var.a(w0f.class, vde.a);
        u44Var.a(nye.class, q8e.a);
        u44Var.a(rqe.class, g4e.a);
        u44Var.a(nxe.class, m9e.a);
        u44Var.a(kwe.class, f9e.a);
        u44Var.a(dye.class, s9e.a);
        u44Var.a(t1f.class, see.a);
        u44Var.a(t3f.class, die.a);
        u44Var.a(fke.class, axd.a);
        u44Var.a(sje.class, pwd.a);
        u44Var.a(mje.class, lwd.a);
        u44Var.a(xje.class, vwd.a);
        u44Var.a(qke.class, eyd.a);
        u44Var.a(kke.class, yxd.a);
        u44Var.a(wke.class, iyd.a);
        u44Var.a(hle.class, qyd.a);
        u44Var.a(mle.class, vyd.a);
        u44Var.a(qle.class, zyd.a);
        u44Var.a(ame.class, fzd.a);
        u44Var.a(rod.class, kvd.a);
        u44Var.a(dpd.class, svd.a);
        u44Var.a(wod.class, qvd.a);
        u44Var.a(ype.class, u3e.a);
        u44Var.a(wne.class, v0e.a);
        u44Var.a(mkd.class, mpd.a);
        u44Var.a(ekd.class, rpd.a);
        u44Var.a(doe.class, g1e.a);
        u44Var.a(xkd.class, vpd.a);
        u44Var.a(skd.class, aqd.a);
        u44Var.a(qmd.class, esd.a);
        u44Var.a(imd.class, lsd.a);
        u44Var.a(gld.class, eqd.a);
        u44Var.a(bld.class, kqd.a);
        u44Var.a(and.class, psd.a);
        u44Var.a(tmd.class, usd.a);
        u44Var.a(hnd.class, dtd.a);
        u44Var.a(fnd.class, htd.a);
        u44Var.a(ood.class, yud.a);
        u44Var.a(lod.class, evd.a);
        u44Var.a(snd.class, ntd.a);
        u44Var.a(mnd.class, vtd.a);
        u44Var.a(znd.class, dud.a);
        u44Var.a(wnd.class, jud.a);
        u44Var.a(e5f.class, qfe.a);
        u44Var.a(b4f.class, z0e.a);
        u44Var.a(r4f.class, j6e.a);
        u44Var.a(n4f.class, e6e.a);
        u44Var.a(f4f.class, e2e.a);
        u44Var.a(eib.class, ife.a);
        u44Var.a(s4f.class, cfe.a);
        u44Var.a(f5f.class, vfe.a);
        u44Var.a(gda.class, u2e.a);
        u44Var.a(q5f.class, mie.a);
        u44Var.a(p5f.class, sie.a);
        u44Var.a(lnb.class, lie.a);
        u44Var.a(z1f.class, oge.a);
        u44Var.a(tpe.class, b3e.a);
        u44Var.a(zqe.class, n4e.a);
        u44Var.a(hje.class, fwd.a);
        u44Var.a(ape.class, p2e.a);
        u44Var.a(dqe.class, a4e.a);
        u44Var.a(joe.class, m1e.a);
        u44Var.a(pte.class, z5e.a);
        u44Var.a(gte.class, v5e.a);
        u44Var.a(yjd.class, jpd.a);
        u44Var.a(i3f.class, nhe.a);
        u44Var.a(s3f.class, zhe.a);
        u44Var.a(p3f.class, she.a);
        u44Var.a(bje.class, wvd.a);
        u44Var.a(zme.class, rzd.a);
        u44Var.a(sme.class, lzd.a);
        u44Var.a(bme.class, kzd.a);
        u44Var.a(kue.class, b7e.a);
        u44Var.a(tue.class, i7e.a);
        u44Var.a(lue.class, h7e.a);
        u44Var.a(emd.class, rrd.a);
        u44Var.a(zld.class, xrd.a);
        u44Var.a(g0f.class, uce.a);
        u44Var.a(r0f.class, jde.a);
        u44Var.a(k0f.class, yce.a);
        u44Var.a(l0f.class, ide.a);
        u44Var.a(hod.class, pud.a);
        u44Var.a(cod.class, vud.a);
        u44Var.a(u2f.class, bhe.a);
        u44Var.a(q2f.class, vge.a);
    }

    @Override
    public final n28 f() {
        return new mk5(jk5.o, null);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo14get() {
        return new mh5(Executors.newSingleThreadExecutor(), (byte) 1);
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
    public final void initializeMaps(Context context) {
        synchronized (zn6.class) {
            zn6.a(context);
        }
    }

    @Override
    public final nmc j(mj2 mj2Var, i33 i33Var) {
        return ksb.a(this, mj2Var, i33Var);
    }

    public final r4f k(jq4 jq4Var) {
        String str = jq4Var.t;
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
                    return new pr((byte) 0);
                case 1:
                    return new qo5();
                case 2:
                    return new vo5(null);
                case 3:
                    return new pr((byte) 1);
                case 4:
                    return new yta();
            }
        }
        te6.j(m00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final wm5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    zue.a(openRawResource);
                    zue.a(byteArrayOutputStream);
                    qn6 qn6Var = new qn6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = qn6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final sm5 newCameraUpdateLatLng(an5 an5Var) {
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        try {
            pld pldVar = r0e.a;
            t1f.i(pldVar, "CameraUpdateFactory is not initialized");
            Parcel R = pldVar.R();
            yqd.b(R, latLng);
            Parcel Q = pldVar.Q(R, 8);
            ao5 T = fv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            p5d.k(e2);
            return null;
        }
    }

    @Override
    public final sm5 newCameraUpdateLatLngBounds(um5 um5Var, int i) {
        LatLngBounds latLngBounds = ((k35) um5Var).a;
        try {
            pld pldVar = r0e.a;
            t1f.i(pldVar, "CameraUpdateFactory is not initialized");
            Parcel R = pldVar.R();
            yqd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = pldVar.Q(R, 10);
            ao5 T = fv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            p5d.k(e2);
            return null;
        }
    }

    @Override
    public final sm5 newCameraUpdateLatLngZoom(an5 an5Var, float f2) {
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        try {
            pld pldVar = r0e.a;
            t1f.i(pldVar, "CameraUpdateFactory is not initialized");
            Parcel R = pldVar.R();
            yqd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = pldVar.Q(R, 9);
            ao5 T = fv7.T(Q.readStrongBinder());
            Q.recycle();
            return new j35(new l25(T));
        } catch (RemoteException e2) {
            p5d.k(e2);
            return null;
        }
    }

    public final boolean o(jq4 jq4Var) {
        String str = jq4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final tm5 onCreateCircleOptions() {
        eo3 eo3Var = new eo3((byte) 8, false);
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
        eo3Var.b = obj;
        return eo3Var;
    }

    @Override
    public final vm5 onCreateLatLngBoundsBuilder() {
        ?? obj = new Object();
        r26 r26Var = new r26((byte) 0);
        r26Var.b = Double.POSITIVE_INFINITY;
        r26Var.c = Double.NEGATIVE_INFINITY;
        r26Var.d = Double.NaN;
        r26Var.e = Double.NaN;
        obj.a = r26Var;
        return obj;
    }

    @Override
    public final xm5 onCreateMapView(Context context) {
        dn2 dn2Var = new dn2((byte) 6, false);
        dn2Var.b = new rt(dn2Var, context);
        return dn2Var;
    }

    @Override
    public final ym5 onCreateMarkerOptions() {
        li4 li4Var = new li4((byte) 6, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        li4Var.b = obj;
        return li4Var;
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final crb p2() {
        return null;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                te6.j(jm9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        te6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zza() {
        oh6 oh6Var = qrf.n;
        oh6 oh6Var2 = wd1.l;
        t1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        t1f.h(wd1Var);
        t1f.e("Must be called from the main thread.");
        return wd1Var.e.a;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void T(z77 z77Var) {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(yc2 yc2Var) {
    }

    @Override
    public final void e0(z77 z77Var) {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void q1(w77 w77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, x78 x78Var) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void d2(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final void u(yc2 yc2Var, float f2, float f3) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
