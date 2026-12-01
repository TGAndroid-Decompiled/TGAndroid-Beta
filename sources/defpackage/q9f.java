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
public final class q9f implements wr2, h33, le9, b8c, aae, ok5, m19, IMapsProvider, dec, sc2, tmc, z30 {
    public static q9f G;
    public static q9f b;
    public final byte a;
    public static final q9f c = new q9f((byte) 1);
    public static final q9f d = new q9f((byte) 2);
    public static final q9f e = new q9f((byte) 3);
    public static final q9f f = new q9f((byte) 4);
    public static final q9f h = new q9f((byte) 5);
    public static final q9f n = new q9f((byte) 6);
    public static final q9f r = new q9f((byte) 7);
    public static final q9f s = new q9f((byte) 8);
    public static final q9f w = new q9f((byte) 9);
    public static final q9f x = new q9f((byte) 10);
    public static final q9f y = new q9f((byte) 11);
    public static final q9f E = new q9f((byte) 12);
    public static final q9f F = new q9f((byte) 13);

    public q9f(byte b2) {
        this.a = b2;
    }

    public static void n(j6d j6dVar, boolean z) {
        String str;
        ds0 ds0Var;
        gr9 gr9Var;
        z5d g = d6d.g(j6dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(j6dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        mm9.r(str, sb);
        if (z && g != null && (gr9Var = g.y) != null) {
            if (gr9Var.h0 && gr9Var.a0 != null) {
                gr9Var.t0();
                gr9Var.s0();
            }
        } else if (z && g != null && (ds0Var = g.p) != null && ds0Var.G) {
            ds0Var.g();
            ds0Var.f();
        }
    }

    public static synchronized void p() {
        synchronized (q9f.class) {
            if (b == null) {
                b = new q9f((byte) 0);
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
    public final ri8 M1() {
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
    public final boolean U1(a87 a87Var) {
        return true;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new a59(yd0.class, Executor.class));
                f2.getClass();
                return new w64((Executor) f2);
            default:
                return new s3e((vj7) dn2Var.a(vj7.class));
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
    public final q28 a(kk5 kk5Var, gk5 gk5Var) {
        return new nk5(kk5Var, gk5Var);
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ph6 ph6Var = kpd.H;
        ihd ihdVar = (ihd) ((srf) obj).k();
        ihdVar.W(ihdVar.R(), 19);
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
    public final qmc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        return new ky9();
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void e(v44 v44Var) {
        v44Var.a(pse.class, v4e.a);
        v44Var.a(k3f.class, khe.a);
        v44Var.a(qse.class, z4e.a);
        v44Var.a(ite.class, k5e.a);
        v44Var.a(wse.class, j5e.a);
        v44Var.a(ete.class, t5e.a);
        v44Var.a(une.class, r0e.a);
        v44Var.a(rne.class, n0e.a);
        v44Var.a(rpe.class, t2e.a);
        v44Var.a(b2f.class, afe.a);
        v44Var.a(qne.class, h0e.a);
        v44Var.a(ine.class, b0e.a);
        v44Var.a(bve.class, p7e.a);
        v44Var.a(h6f.class, c2e.a);
        v44Var.a(yoe.class, n2e.a);
        v44Var.a(soe.class, w1e.a);
        v44Var.a(cve.class, x7e.a);
        v44Var.a(o1f.class, lee.a);
        v44Var.a(p1f.class, qee.a);
        v44Var.a(j1f.class, eee.a);
        v44Var.a(aue.class, v6e.a);
        v44Var.a(c6f.class, fwd.a);
        v44Var.a(iue.class, a7e.a);
        v44Var.a(kve.class, c8e.a);
        v44Var.a(yve.class, n8e.a);
        v44Var.a(qve.class, l8e.a);
        v44Var.a(pve.class, d8e.a);
        v44Var.a(vye.class, eae.a);
        v44Var.a(bo6.class, jae.a);
        v44Var.a(jze.class, vae.a);
        v44Var.a(eze.class, pae.a);
        v44Var.a(zte.class, r6e.a);
        v44Var.a(kze.class, abe.a);
        v44Var.a(uze.class, hce.a);
        v44Var.a(zze.class, mce.a);
        v44Var.a(a0f.class, wce.a);
        v44Var.a(a1f.class, sde.a);
        v44Var.a(z0f.class, yde.a);
        v44Var.a(qye.class, t8e.a);
        v44Var.a(uqe.class, j4e.a);
        v44Var.a(qxe.class, p9e.a);
        v44Var.a(nwe.class, i9e.a);
        v44Var.a(gye.class, v9e.a);
        v44Var.a(w1f.class, vee.a);
        v44Var.a(w3f.class, gie.a);
        v44Var.a(ike.class, dxd.a);
        v44Var.a(vje.class, swd.a);
        v44Var.a(pje.class, owd.a);
        v44Var.a(ake.class, ywd.a);
        v44Var.a(tke.class, hyd.a);
        v44Var.a(nke.class, byd.a);
        v44Var.a(zke.class, lyd.a);
        v44Var.a(kle.class, tyd.a);
        v44Var.a(ple.class, yyd.a);
        v44Var.a(tle.class, czd.a);
        v44Var.a(dme.class, izd.a);
        v44Var.a(uod.class, nvd.a);
        v44Var.a(gpd.class, vvd.a);
        v44Var.a(zod.class, tvd.a);
        v44Var.a(bqe.class, x3e.a);
        v44Var.a(zne.class, y0e.a);
        v44Var.a(pkd.class, ppd.a);
        v44Var.a(hkd.class, upd.a);
        v44Var.a(goe.class, j1e.a);
        v44Var.a(ald.class, ypd.a);
        v44Var.a(vkd.class, dqd.a);
        v44Var.a(tmd.class, hsd.a);
        v44Var.a(lmd.class, osd.a);
        v44Var.a(jld.class, hqd.a);
        v44Var.a(eld.class, nqd.a);
        v44Var.a(dnd.class, ssd.a);
        v44Var.a(wmd.class, xsd.a);
        v44Var.a(knd.class, gtd.a);
        v44Var.a(ind.class, ktd.a);
        v44Var.a(rod.class, bvd.a);
        v44Var.a(ood.class, hvd.a);
        v44Var.a(vnd.class, qtd.a);
        v44Var.a(pnd.class, ytd.a);
        v44Var.a(cod.class, gud.a);
        v44Var.a(znd.class, mud.a);
        v44Var.a(h5f.class, tfe.a);
        v44Var.a(e4f.class, c1e.a);
        v44Var.a(u4f.class, m6e.a);
        v44Var.a(q4f.class, h6e.a);
        v44Var.a(i4f.class, h2e.a);
        v44Var.a(hib.class, lfe.a);
        v44Var.a(v4f.class, ffe.a);
        v44Var.a(i5f.class, yfe.a);
        v44Var.a(jda.class, x2e.a);
        v44Var.a(t5f.class, pie.a);
        v44Var.a(s5f.class, vie.a);
        v44Var.a(onb.class, oie.a);
        v44Var.a(c2f.class, rge.a);
        v44Var.a(wpe.class, e3e.a);
        v44Var.a(cre.class, q4e.a);
        v44Var.a(kje.class, iwd.a);
        v44Var.a(dpe.class, s2e.a);
        v44Var.a(gqe.class, d4e.a);
        v44Var.a(moe.class, p1e.a);
        v44Var.a(ste.class, c6e.a);
        v44Var.a(jte.class, y5e.a);
        v44Var.a(bkd.class, mpd.a);
        v44Var.a(l3f.class, qhe.a);
        v44Var.a(v3f.class, cie.a);
        v44Var.a(s3f.class, vhe.a);
        v44Var.a(eje.class, zvd.a);
        v44Var.a(cne.class, uzd.a);
        v44Var.a(vme.class, ozd.a);
        v44Var.a(eme.class, nzd.a);
        v44Var.a(nue.class, e7e.a);
        v44Var.a(wue.class, l7e.a);
        v44Var.a(oue.class, k7e.a);
        v44Var.a(hmd.class, urd.a);
        v44Var.a(cmd.class, asd.a);
        v44Var.a(j0f.class, xce.a);
        v44Var.a(u0f.class, mde.a);
        v44Var.a(n0f.class, bde.a);
        v44Var.a(o0f.class, lde.a);
        v44Var.a(kod.class, sud.a);
        v44Var.a(fod.class, yud.a);
        v44Var.a(x2f.class, ehe.a);
        v44Var.a(t2f.class, yge.a);
    }

    @Override
    public final q28 f() {
        return new nk5(kk5.o, null);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo15get() {
        return new nh5(Executors.newSingleThreadExecutor(), (byte) 1);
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
        synchronized (ao6.class) {
            ao6.a(context);
        }
    }

    @Override
    public final qmc j(mj2 mj2Var, i33 i33Var) {
        return nsb.a(this, mj2Var, i33Var);
    }

    public final u4f k(kq4 kq4Var) {
        String str = kq4Var.t;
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
                    return new ro5();
                case 2:
                    return new wo5(null);
                case 3:
                    return new pr((byte) 1);
                case 4:
                    return new bua();
            }
        }
        ue6.j(m00.i("Attempted to create decoder for unsupported MIME type: ", str));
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
    public final xm5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    cve.a(openRawResource);
                    cve.a(byteArrayOutputStream);
                    rn6 rn6Var = new rn6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = rn6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m1(a87 a87Var) {
        return pp1.a(a87Var);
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
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
        return false;
    }

    @Override
    public final tm5 newCameraUpdateLatLng(bn5 bn5Var) {
        LatLng latLng = new LatLng(bn5Var.a, bn5Var.b);
        try {
            sld sldVar = u0e.a;
            w1f.i(sldVar, "CameraUpdateFactory is not initialized");
            Parcel R = sldVar.R();
            brd.b(R, latLng);
            Parcel Q = sldVar.Q(R, 8);
            bo5 T = iv7.T(Q.readStrongBinder());
            Q.recycle();
            return new k35(new m25(T));
        } catch (RemoteException e2) {
            s5d.k(e2);
            return null;
        }
    }

    @Override
    public final tm5 newCameraUpdateLatLngBounds(vm5 vm5Var, int i) {
        LatLngBounds latLngBounds = ((l35) vm5Var).a;
        try {
            sld sldVar = u0e.a;
            w1f.i(sldVar, "CameraUpdateFactory is not initialized");
            Parcel R = sldVar.R();
            brd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = sldVar.Q(R, 10);
            bo5 T = iv7.T(Q.readStrongBinder());
            Q.recycle();
            return new k35(new m25(T));
        } catch (RemoteException e2) {
            s5d.k(e2);
            return null;
        }
    }

    @Override
    public final tm5 newCameraUpdateLatLngZoom(bn5 bn5Var, float f2) {
        LatLng latLng = new LatLng(bn5Var.a, bn5Var.b);
        try {
            sld sldVar = u0e.a;
            w1f.i(sldVar, "CameraUpdateFactory is not initialized");
            Parcel R = sldVar.R();
            brd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = sldVar.Q(R, 9);
            bo5 T = iv7.T(Q.readStrongBinder());
            Q.recycle();
            return new k35(new m25(T));
        } catch (RemoteException e2) {
            s5d.k(e2);
            return null;
        }
    }

    public final boolean o(kq4 kq4Var) {
        String str = kq4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final um5 onCreateCircleOptions() {
        fo3 fo3Var = new fo3((byte) 8, false);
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
        fo3Var.b = obj;
        return fo3Var;
    }

    @Override
    public final wm5 onCreateLatLngBoundsBuilder() {
        ?? obj = new Object();
        s26 s26Var = new s26((byte) 0);
        s26Var.b = Double.POSITIVE_INFINITY;
        s26Var.c = Double.NEGATIVE_INFINITY;
        s26Var.d = Double.NaN;
        s26Var.e = Double.NaN;
        obj.a = s26Var;
        return obj;
    }

    @Override
    public final ym5 onCreateMapView(Context context) {
        dn2 dn2Var = new dn2((byte) 6, false);
        dn2Var.b = new rt(dn2Var, context);
        return dn2Var;
    }

    @Override
    public final zm5 onCreateMarkerOptions() {
        mi4 mi4Var = new mi4((byte) 6, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        mi4Var.b = obj;
        return mi4Var;
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final frb p2() {
        return null;
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                ue6.j(mm9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        ue6.j("Illegal use of UpsampleAudioResampler");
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
        ph6 ph6Var = trf.n;
        ph6 ph6Var2 = wd1.l;
        w1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        w1f.h(wd1Var);
        w1f.e("Must be called from the main thread.");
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
    public final void T(a87 a87Var) {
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
    public final void e0(a87 a87Var) {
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
    public final void q1(x77 x77Var) {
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
    public final void P1(yc2 yc2Var, a88 a88Var) {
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
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
