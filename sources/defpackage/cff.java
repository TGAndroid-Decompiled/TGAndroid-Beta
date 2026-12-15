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
public final class cff implements et2, w43, ui9, idc, mfe, zn5, c69, IMapsProvider, jjc, sd2, dsc, y40 {
    public static cff G;
    public static cff b;
    public final byte a;
    public static final cff c = new cff((byte) 1);
    public static final cff d = new cff((byte) 2);
    public static final cff e = new cff((byte) 3);
    public static final cff f = new cff((byte) 4);
    public static final cff h = new cff((byte) 5);
    public static final cff n = new cff((byte) 6);
    public static final cff r = new cff((byte) 7);
    public static final cff s = new cff((byte) 8);
    public static final cff w = new cff((byte) 9);
    public static final cff x = new cff((byte) 10);
    public static final cff y = new cff((byte) 11);
    public static final cff E = new cff((byte) 12);
    public static final cff F = new cff((byte) 13);

    public cff(byte b2) {
        this.a = b2;
    }

    public static void j(xbd xbdVar, boolean z) {
        String str;
        at0 at0Var;
        mv9 mv9Var;
        obd g = rbd.g(xbdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(xbdVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        ss9.r(str, sb);
        if (z && g != null && (mv9Var = g.y) != null) {
            if (mv9Var.h0 && mv9Var.a0 != null) {
                mv9Var.t0();
                mv9Var.s0();
            }
        } else if (z && g != null && (at0Var = g.p) != null && at0Var.G) {
            at0Var.g();
            at0Var.f();
        }
    }

    public static synchronized void l() {
        synchronized (cff.class) {
            if (b == null) {
                b = new cff((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(db7 db7Var) {
        return ds1.a(db7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final kwb B2() {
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
                Object l = mo2Var.l(new p99(xe0.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            default:
                return new f9e((cn7) mo2Var.a(cn7.class));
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
    public final an8 Y1() {
        return null;
    }

    @Override
    public final z68 a(vn5 vn5Var, rn5 rn5Var) {
        return new yn5(vn5Var, rn5Var);
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        el6 el6Var = wud.H;
        umd umdVar = (umd) ((fxf) obj).k();
        umdVar.W(umdVar.R(), 19);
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
    public final z68 c() {
        return new yn5(vn5.o, null);
    }

    public final void d(n64 n64Var) {
        n64Var.a(bye.class, hae.a);
        n64Var.a(v8f.class, wme.a);
        n64Var.a(cye.class, lae.a);
        n64Var.a(uye.class, wae.a);
        n64Var.a(iye.class, vae.a);
        n64Var.a(qye.class, fbe.a);
        n64Var.a(gte.class, e6e.a);
        n64Var.a(dte.class, a6e.a);
        n64Var.a(dve.class, g8e.a);
        n64Var.a(m7f.class, mke.a);
        n64Var.a(cte.class, u5e.a);
        n64Var.a(use.class, o5e.a);
        n64Var.a(m0f.class, bde.a);
        n64Var.a(tbf.class, p7e.a);
        n64Var.a(kue.class, b8e.a);
        n64Var.a(eue.class, j7e.a);
        n64Var.a(n0f.class, jde.a);
        n64Var.a(z6f.class, xje.a);
        n64Var.a(a7f.class, cke.a);
        n64Var.a(u6f.class, qje.a);
        n64Var.a(lze.class, hce.a);
        n64Var.a(obf.class, s1e.a);
        n64Var.a(tze.class, mce.a);
        n64Var.a(v0f.class, ode.a);
        n64Var.a(j1f.class, zde.a);
        n64Var.a(b1f.class, xde.a);
        n64Var.a(a1f.class, pde.a);
        n64Var.a(g4f.class, qfe.a);
        n64Var.a(h4f.class, vfe.a);
        n64Var.a(u4f.class, hge.a);
        n64Var.a(p4f.class, bge.a);
        n64Var.a(kze.class, dce.a);
        n64Var.a(v4f.class, mge.a);
        n64Var.a(f5f.class, the.a);
        n64Var.a(k5f.class, yhe.a);
        n64Var.a(l5f.class, iie.a);
        n64Var.a(l6f.class, eje.a);
        n64Var.a(k6f.class, kje.a);
        n64Var.a(b4f.class, fee.a);
        n64Var.a(gwe.class, v9e.a);
        n64Var.a(b3f.class, bfe.a);
        n64Var.a(y1f.class, uee.a);
        n64Var.a(r3f.class, hfe.a);
        n64Var.a(h7f.class, hke.a);
        n64Var.a(h9f.class, sne.a);
        n64Var.a(upe.class, q2e.a);
        n64Var.a(hpe.class, f2e.a);
        n64Var.a(bpe.class, b2e.a);
        n64Var.a(mpe.class, l2e.a);
        n64Var.a(fqe.class, t3e.a);
        n64Var.a(zpe.class, n3e.a);
        n64Var.a(lqe.class, y3e.a);
        n64Var.a(wqe.class, g4e.a);
        n64Var.a(bre.class, l4e.a);
        n64Var.a(fre.class, p4e.a);
        n64Var.a(pre.class, v4e.a);
        n64Var.a(gud.class, z0e.a);
        n64Var.a(sud.class, h1e.a);
        n64Var.a(lud.class, f1e.a);
        n64Var.a(nve.class, j9e.a);
        n64Var.a(lte.class, l6e.a);
        n64Var.a(cqd.class, bvd.a);
        n64Var.a(upd.class, gvd.a);
        n64Var.a(ste.class, w6e.a);
        n64Var.a(nqd.class, kvd.a);
        n64Var.a(iqd.class, pvd.a);
        n64Var.a(gsd.class, txd.a);
        n64Var.a(yrd.class, zxd.a);
        n64Var.a(wqd.class, tvd.a);
        n64Var.a(rqd.class, zvd.a);
        n64Var.a(psd.class, eyd.a);
        n64Var.a(jsd.class, jyd.a);
        n64Var.a(wsd.class, syd.a);
        n64Var.a(usd.class, wyd.a);
        n64Var.a(dud.class, n0e.a);
        n64Var.a(aud.class, t0e.a);
        n64Var.a(htd.class, czd.a);
        n64Var.a(btd.class, kzd.a);
        n64Var.a(otd.class, szd.a);
        n64Var.a(ltd.class, yzd.a);
        n64Var.a(uaf.class, fle.a);
        n64Var.a(p9f.class, p6e.a);
        n64Var.a(faf.class, ybe.a);
        n64Var.a(baf.class, tbe.a);
        n64Var.a(t9f.class, u7e.a);
        n64Var.a(paf.class, xke.a);
        n64Var.a(haf.class, rke.a);
        n64Var.a(lnb.class, kle.a);
        n64Var.a(u9f.class, k8e.a);
        n64Var.a(usb.class, boe.a);
        n64Var.a(fbf.class, hoe.a);
        n64Var.a(bbf.class, aoe.a);
        n64Var.a(n7f.class, dme.a);
        n64Var.a(ive.class, r8e.a);
        n64Var.a(owe.class, cae.a);
        n64Var.a(woe.class, v1e.a);
        n64Var.a(pue.class, f8e.a);
        n64Var.a(sve.class, p9e.a);
        n64Var.a(yte.class, c7e.a);
        n64Var.a(eze.class, obe.a);
        n64Var.a(vye.class, kbe.a);
        n64Var.a(opd.class, yud.a);
        n64Var.a(w8f.class, cne.a);
        n64Var.a(g9f.class, one.a);
        n64Var.a(d9f.class, hne.a);
        n64Var.a(qoe.class, l1e.a);
        n64Var.a(ose.class, h5e.a);
        n64Var.a(hse.class, b5e.a);
        n64Var.a(qre.class, a5e.a);
        n64Var.a(yze.class, qce.a);
        n64Var.a(h0f.class, xce.a);
        n64Var.a(zze.class, wce.a);
        n64Var.a(urd.class, gxd.a);
        n64Var.a(prd.class, mxd.a);
        n64Var.a(u5f.class, jie.a);
        n64Var.a(f6f.class, yie.a);
        n64Var.a(y5f.class, nie.a);
        n64Var.a(z5f.class, xie.a);
        n64Var.a(wtd.class, e0e.a);
        n64Var.a(rtd.class, k0e.a);
        n64Var.a(i8f.class, qme.a);
        n64Var.a(e8f.class, kme.a);
    }

    @Override
    public final asc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new r2a();
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final asc f(uk2 uk2Var, x43 x43Var) {
        return n4c.a(this, uk2Var, x43Var);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(db7 db7Var) {
        return true;
    }

    public final maf g(is4 is4Var) {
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
                    return new ds5();
                case 2:
                    return new is5(null);
                case 3:
                    return new qs((byte) 1);
                case 4:
                    return new vya();
            }
        }
        ji6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final Object mo22get() {
        return new zk5(Executors.newSingleThreadExecutor(), (byte) 1);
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
                ji6.j(ss9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        ji6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (pr6.class) {
            pr6.a(context);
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

    public final boolean k(is4 is4Var) {
        String str = is4Var.t;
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
    public final iq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    v0f.a(openRawResource);
                    v0f.a(byteArrayOutputStream);
                    gr6 gr6Var = new gr6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = gr6Var;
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
    public final eq5 newCameraUpdateLatLng(mq5 mq5Var) {
        LatLng latLng = new LatLng(mq5Var.a, mq5Var.b);
        try {
            frd frdVar = h6e.a;
            n7f.i(frdVar, "CameraUpdateFactory is not initialized");
            Parcel R = frdVar.R();
            nwd.b(R, latLng);
            Parcel Q = frdVar.Q(R, 8);
            mr5 T = kz7.T(Q.readStrongBinder());
            Q.recycle();
            return new s65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            bbd.g(e2);
            return null;
        }
    }

    @Override
    public final eq5 newCameraUpdateLatLngBounds(gq5 gq5Var, int i) {
        LatLngBounds latLngBounds = ((t65) gq5Var).a;
        try {
            frd frdVar = h6e.a;
            n7f.i(frdVar, "CameraUpdateFactory is not initialized");
            Parcel R = frdVar.R();
            nwd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = frdVar.Q(R, 10);
            mr5 T = kz7.T(Q.readStrongBinder());
            Q.recycle();
            return new s65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            bbd.g(e2);
            return null;
        }
    }

    @Override
    public final eq5 newCameraUpdateLatLngZoom(mq5 mq5Var, float f2) {
        LatLng latLng = new LatLng(mq5Var.a, mq5Var.b);
        try {
            frd frdVar = h6e.a;
            n7f.i(frdVar, "CameraUpdateFactory is not initialized");
            Parcel R = frdVar.R();
            nwd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = frdVar.Q(R, 9);
            mr5 T = kz7.T(Q.readStrongBinder());
            Q.recycle();
            return new s65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            bbd.g(e2);
            return null;
        }
    }

    @Override
    public final fq5 onCreateCircleOptions() {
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
    public final hq5 onCreateLatLngBoundsBuilder() {
        pd3 pd3Var = new pd3((byte) 12);
        f66 f66Var = new f66((byte) 0);
        f66Var.b = Double.POSITIVE_INFINITY;
        f66Var.c = Double.NEGATIVE_INFINITY;
        f66Var.d = Double.NaN;
        f66Var.e = Double.NaN;
        pd3Var.b = f66Var;
        return pd3Var;
    }

    @Override
    public final jq5 onCreateMapView(Context context) {
        mo2 mo2Var = new mo2((byte) 6, false);
        mo2Var.b = new p7a(mo2Var, context);
        return mo2Var;
    }

    @Override
    public final kq5 onCreateMarkerOptions() {
        yl4 yl4Var = new yl4((byte) 7, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        yl4Var.b = obj;
        return yl4Var;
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
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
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
        el6 el6Var = gxf.n;
        el6 el6Var2 = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        n7f.h(we1Var);
        n7f.e("Must be called from the main thread.");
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
    public final void E1(ab7 ab7Var) {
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
    public final void b0(db7 db7Var) {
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
    public final void l0(db7 db7Var) {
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
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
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
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
