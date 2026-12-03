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
public final class qaf implements js2, a43, bf9, v8c, zae, hl5, d29, IMapsProvider, zec, fd2, rnc, m40 {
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

    public static void k(i7d i7dVar, boolean z) {
        String str;
        ps0 ps0Var;
        wr9 wr9Var;
        x6d g = b7d.g(i7dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(i7dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        cn9.s(str, sb);
        if (z && g != null && (wr9Var = g.y) != null) {
            if (wr9Var.h0 && wr9Var.a0 != null) {
                wr9Var.t0();
                wr9Var.s0();
            }
        } else if (z && g != null && (ps0Var = g.p) != null && ps0Var.G) {
            ps0Var.g();
            ps0Var.f();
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
    public final hj8 J1() {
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
    public final boolean R1(s87 s87Var) {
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
                Object j = rn2Var.j(new s59(le0.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            default:
                return new s4e((ok7) rn2Var.b(ok7.class));
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final void a(p54 p54Var) {
        p54Var.a(ote.class, u5e.a);
        p54Var.a(i4f.class, jie.a);
        p54Var.a(pte.class, y5e.a);
        p54Var.a(hue.class, j6e.a);
        p54Var.a(vte.class, i6e.a);
        p54Var.a(due.class, s6e.a);
        p54Var.a(toe.class, r1e.a);
        p54Var.a(qoe.class, n1e.a);
        p54Var.a(qqe.class, t3e.a);
        p54Var.a(z2f.class, zfe.a);
        p54Var.a(poe.class, h1e.a);
        p54Var.a(hoe.class, b1e.a);
        p54Var.a(zve.class, o8e.a);
        p54Var.a(g7f.class, c3e.a);
        p54Var.a(xpe.class, n3e.a);
        p54Var.a(rpe.class, w2e.a);
        p54Var.a(awe.class, w8e.a);
        p54Var.a(m2f.class, kfe.a);
        p54Var.a(n2f.class, pfe.a);
        p54Var.a(h2f.class, dfe.a);
        p54Var.a(yue.class, u7e.a);
        p54Var.a(b7f.class, exd.a);
        p54Var.a(gve.class, z7e.a);
        p54Var.a(iwe.class, b9e.a);
        p54Var.a(wwe.class, m9e.a);
        p54Var.a(owe.class, k9e.a);
        p54Var.a(nwe.class, c9e.a);
        p54Var.a(tze.class, dbe.a);
        p54Var.a(to6.class, ibe.a);
        p54Var.a(h0f.class, ube.a);
        p54Var.a(c0f.class, obe.a);
        p54Var.a(xue.class, q7e.a);
        p54Var.a(i0f.class, zbe.a);
        p54Var.a(s0f.class, gde.a);
        p54Var.a(x0f.class, lde.a);
        p54Var.a(y0f.class, vde.a);
        p54Var.a(y1f.class, ree.a);
        p54Var.a(x1f.class, xee.a);
        p54Var.a(oze.class, s9e.a);
        p54Var.a(tre.class, i5e.a);
        p54Var.a(oye.class, oae.a);
        p54Var.a(lxe.class, hae.a);
        p54Var.a(eze.class, uae.a);
        p54Var.a(u2f.class, ufe.a);
        p54Var.a(u4f.class, fje.a);
        p54Var.a(hle.class, dyd.a);
        p54Var.a(uke.class, sxd.a);
        p54Var.a(oke.class, oxd.a);
        p54Var.a(zke.class, yxd.a);
        p54Var.a(sle.class, hzd.a);
        p54Var.a(mle.class, bzd.a);
        p54Var.a(yle.class, lzd.a);
        p54Var.a(jme.class, tzd.a);
        p54Var.a(ome.class, yzd.a);
        p54Var.a(sme.class, c0e.a);
        p54Var.a(cne.class, i0e.a);
        p54Var.a(upd.class, mwd.a);
        p54Var.a(gqd.class, uwd.a);
        p54Var.a(zpd.class, swd.a);
        p54Var.a(are.class, w4e.a);
        p54Var.a(yoe.class, y1e.a);
        p54Var.a(pld.class, pqd.a);
        p54Var.a(hld.class, uqd.a);
        p54Var.a(fpe.class, j2e.a);
        p54Var.a(amd.class, yqd.a);
        p54Var.a(vld.class, drd.a);
        p54Var.a(tnd.class, htd.a);
        p54Var.a(lnd.class, ntd.a);
        p54Var.a(jmd.class, hrd.a);
        p54Var.a(emd.class, nrd.a);
        p54Var.a(dod.class, rtd.a);
        p54Var.a(wnd.class, wtd.a);
        p54Var.a(kod.class, fud.a);
        p54Var.a(iod.class, jud.a);
        p54Var.a(rpd.class, awd.a);
        p54Var.a(opd.class, gwd.a);
        p54Var.a(vod.class, pud.a);
        p54Var.a(pod.class, xud.a);
        p54Var.a(cpd.class, fvd.a);
        p54Var.a(zod.class, lvd.a);
        p54Var.a(g6f.class, sge.a);
        p54Var.a(c5f.class, c2e.a);
        p54Var.a(s5f.class, l7e.a);
        p54Var.a(o5f.class, g7e.a);
        p54Var.a(g5f.class, h3e.a);
        p54Var.a(ajb.class, kge.a);
        p54Var.a(u5f.class, ege.a);
        p54Var.a(h6f.class, xge.a);
        p54Var.a(yda.class, x3e.a);
        p54Var.a(s6f.class, oje.a);
        p54Var.a(r6f.class, uje.a);
        p54Var.a(hob.class, nje.a);
        p54Var.a(a3f.class, qhe.a);
        p54Var.a(vqe.class, e4e.a);
        p54Var.a(bse.class, p5e.a);
        p54Var.a(jke.class, ixd.a);
        p54Var.a(cqe.class, s3e.a);
        p54Var.a(fre.class, c5e.a);
        p54Var.a(lpe.class, p2e.a);
        p54Var.a(rue.class, b7e.a);
        p54Var.a(iue.class, x6e.a);
        p54Var.a(bld.class, mqd.a);
        p54Var.a(j4f.class, pie.a);
        p54Var.a(t4f.class, bje.a);
        p54Var.a(q4f.class, uie.a);
        p54Var.a(dke.class, ywd.a);
        p54Var.a(boe.class, u0e.a);
        p54Var.a(une.class, o0e.a);
        p54Var.a(dne.class, n0e.a);
        p54Var.a(lve.class, d8e.a);
        p54Var.a(uve.class, k8e.a);
        p54Var.a(mve.class, j8e.a);
        p54Var.a(hnd.class, usd.a);
        p54Var.a(cnd.class, atd.a);
        p54Var.a(h1f.class, wde.a);
        p54Var.a(s1f.class, lee.a);
        p54Var.a(l1f.class, aee.a);
        p54Var.a(m1f.class, kee.a);
        p54Var.a(kpd.class, rvd.a);
        p54Var.a(fpd.class, xvd.a);
        p54Var.a(v3f.class, die.a);
        p54Var.a(r3f.class, xhe.a);
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ii6 ii6Var = kqd.H;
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
    public final onc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new az9();
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final g38 e(dl5 dl5Var, zk5 zk5Var) {
        return new gl5(dl5Var, zk5Var);
    }

    @Override
    public final onc f(zj2 zj2Var, b43 b43Var) {
        return ttb.a(this, zj2Var, b43Var);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo11get() {
        return new gi5(Executors.newSingleThreadExecutor(), (byte) 1);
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
        synchronized (so6.class) {
            so6.a(context);
        }
    }

    public final s5f j(cr4 cr4Var) {
        String str = cr4Var.t;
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
                    return new kp5();
                case 2:
                    return new pp5(null);
                case 3:
                    return new cs((byte) 1);
                case 4:
                    return new uua();
            }
        }
        nf6.i(z00.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final boolean j1(s87 s87Var) {
        return cq1.a(s87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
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
    public final zrb l2() {
        return null;
    }

    @Override
    public final qn5 loadRawResourceStyle(Context context, int i) {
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
                    jo6 jo6Var = new jo6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = jo6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    public final boolean m(cr4 cr4Var) {
        String str = cr4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final mn5 newCameraUpdateLatLng(un5 un5Var) {
        LatLng latLng = new LatLng(un5Var.a, un5Var.b);
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLng);
            Parcel Q = smdVar.Q(R, 8);
            uo5 T = yv7.T(Q.readStrongBinder());
            Q.recycle();
            return new d45(new uu2(T));
        } catch (RemoteException e2) {
            g7d.k(e2);
            return null;
        }
    }

    @Override
    public final mn5 newCameraUpdateLatLngBounds(on5 on5Var, int i) {
        LatLngBounds latLngBounds = ((e45) on5Var).a;
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = smdVar.Q(R, 10);
            uo5 T = yv7.T(Q.readStrongBinder());
            Q.recycle();
            return new d45(new uu2(T));
        } catch (RemoteException e2) {
            g7d.k(e2);
            return null;
        }
    }

    @Override
    public final mn5 newCameraUpdateLatLngZoom(un5 un5Var, float f2) {
        LatLng latLng = new LatLng(un5Var.a, un5Var.b);
        try {
            smd smdVar = u1e.a;
            u2f.i(smdVar, "CameraUpdateFactory is not initialized");
            Parcel R = smdVar.R();
            bsd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = smdVar.Q(R, 9);
            uo5 T = yv7.T(Q.readStrongBinder());
            Q.recycle();
            return new d45(new uu2(T));
        } catch (RemoteException e2) {
            g7d.k(e2);
            return null;
        }
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final nn5 onCreateCircleOptions() {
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
    public final pn5 onCreateLatLngBoundsBuilder() {
        nz3 nz3Var = new nz3((byte) 9);
        l36 l36Var = new l36((byte) 0);
        l36Var.b = Double.POSITIVE_INFINITY;
        l36Var.c = Double.NEGATIVE_INFINITY;
        l36Var.d = Double.NaN;
        l36Var.e = Double.NaN;
        nz3Var.b = l36Var;
        return nz3Var;
    }

    @Override
    public final rn5 onCreateMapView(Context context) {
        rn2 rn2Var = new rn2((byte) 6, false);
        rn2Var.b = new eu(rn2Var, context);
        return rn2Var;
    }

    @Override
    public final sn5 onCreateMarkerOptions() {
        fj4 fj4Var = new fj4((byte) 6, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        fj4Var.b = obj;
        return fj4Var;
    }

    @Override
    public final g38 q() {
        return new gl5(dl5.o, null);
    }

    @Override
    public final void s(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                nf6.i(cn9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        nf6.i("Illegal use of UpsampleAudioResampler");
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
        ii6 ii6Var = tsf.n;
        ii6 ii6Var2 = ie1.l;
        u2f.e("Must be called from the main thread.");
        ie1 ie1Var = ie1.n;
        u2f.h(ie1Var);
        u2f.e("Must be called from the main thread.");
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
    public final void T(s87 s87Var) {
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
    public final void d0(s87 s87Var) {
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
    public final void n1(p87 p87Var) {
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
    public final void M1(ld2 ld2Var, q88 q88Var) {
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
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
