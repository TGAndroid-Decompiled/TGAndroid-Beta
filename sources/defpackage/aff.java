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
public final class aff implements et2, w43, si9, gdc, kfe, xn5, a69, IMapsProvider, hjc, sd2, bsc, y40 {
    public static aff G;
    public static aff b;
    public final byte a;
    public static final aff c = new aff((byte) 1);
    public static final aff d = new aff((byte) 2);
    public static final aff e = new aff((byte) 3);
    public static final aff f = new aff((byte) 4);
    public static final aff h = new aff((byte) 5);
    public static final aff n = new aff((byte) 6);
    public static final aff r = new aff((byte) 7);
    public static final aff s = new aff((byte) 8);
    public static final aff w = new aff((byte) 9);
    public static final aff x = new aff((byte) 10);
    public static final aff y = new aff((byte) 11);
    public static final aff E = new aff((byte) 12);
    public static final aff F = new aff((byte) 13);

    public aff(byte b2) {
        this.a = b2;
    }

    public static void j(vbd vbdVar, boolean z) {
        String str;
        at0 at0Var;
        kv9 kv9Var;
        mbd g = pbd.g(vbdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(vbdVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        qs9.r(str, sb);
        if (z && g != null && (kv9Var = g.y) != null) {
            if (kv9Var.h0 && kv9Var.a0 != null) {
                kv9Var.t0();
                kv9Var.s0();
            }
        } else if (z && g != null && (at0Var = g.p) != null && at0Var.G) {
            at0Var.g();
            at0Var.f();
        }
    }

    public static synchronized void l() {
        synchronized (aff.class) {
            if (b == null) {
                b = new aff((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(bb7 bb7Var) {
        return ds1.a(bb7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final iwb B2() {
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
                Object l = mo2Var.l(new n99(xe0.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            default:
                return new d9e((an7) mo2Var.a(an7.class));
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
    public final ym8 Y1() {
        return null;
    }

    @Override
    public final x68 a(tn5 tn5Var, pn5 pn5Var) {
        return new wn5(tn5Var, pn5Var);
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cl6 cl6Var = uud.H;
        smd smdVar = (smd) ((dxf) obj).k();
        smdVar.W(smdVar.R(), 19);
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
    public final x68 c() {
        return new wn5(tn5.o, null);
    }

    public final void d(n64 n64Var) {
        n64Var.a(zxe.class, fae.a);
        n64Var.a(t8f.class, ume.a);
        n64Var.a(aye.class, jae.a);
        n64Var.a(sye.class, uae.a);
        n64Var.a(gye.class, tae.a);
        n64Var.a(oye.class, dbe.a);
        n64Var.a(ete.class, c6e.a);
        n64Var.a(bte.class, y5e.a);
        n64Var.a(bve.class, e8e.a);
        n64Var.a(k7f.class, kke.a);
        n64Var.a(ate.class, s5e.a);
        n64Var.a(sse.class, m5e.a);
        n64Var.a(k0f.class, zce.a);
        n64Var.a(rbf.class, n7e.a);
        n64Var.a(iue.class, z7e.a);
        n64Var.a(cue.class, h7e.a);
        n64Var.a(l0f.class, hde.a);
        n64Var.a(x6f.class, vje.a);
        n64Var.a(y6f.class, ake.a);
        n64Var.a(s6f.class, oje.a);
        n64Var.a(jze.class, fce.a);
        n64Var.a(mbf.class, q1e.a);
        n64Var.a(rze.class, kce.a);
        n64Var.a(t0f.class, mde.a);
        n64Var.a(h1f.class, xde.a);
        n64Var.a(z0f.class, vde.a);
        n64Var.a(y0f.class, nde.a);
        n64Var.a(e4f.class, ofe.a);
        n64Var.a(f4f.class, tfe.a);
        n64Var.a(s4f.class, fge.a);
        n64Var.a(n4f.class, zfe.a);
        n64Var.a(ize.class, bce.a);
        n64Var.a(t4f.class, kge.a);
        n64Var.a(d5f.class, rhe.a);
        n64Var.a(i5f.class, whe.a);
        n64Var.a(j5f.class, gie.a);
        n64Var.a(j6f.class, cje.a);
        n64Var.a(i6f.class, ije.a);
        n64Var.a(z3f.class, dee.a);
        n64Var.a(ewe.class, t9e.a);
        n64Var.a(z2f.class, zee.a);
        n64Var.a(w1f.class, see.a);
        n64Var.a(p3f.class, ffe.a);
        n64Var.a(f7f.class, fke.a);
        n64Var.a(f9f.class, qne.a);
        n64Var.a(spe.class, o2e.a);
        n64Var.a(fpe.class, d2e.a);
        n64Var.a(zoe.class, z1e.a);
        n64Var.a(kpe.class, j2e.a);
        n64Var.a(dqe.class, r3e.a);
        n64Var.a(xpe.class, l3e.a);
        n64Var.a(jqe.class, w3e.a);
        n64Var.a(uqe.class, e4e.a);
        n64Var.a(zqe.class, j4e.a);
        n64Var.a(dre.class, n4e.a);
        n64Var.a(nre.class, t4e.a);
        n64Var.a(eud.class, x0e.a);
        n64Var.a(qud.class, f1e.a);
        n64Var.a(jud.class, d1e.a);
        n64Var.a(lve.class, h9e.a);
        n64Var.a(jte.class, j6e.a);
        n64Var.a(aqd.class, zud.a);
        n64Var.a(spd.class, evd.a);
        n64Var.a(qte.class, u6e.a);
        n64Var.a(lqd.class, ivd.a);
        n64Var.a(gqd.class, nvd.a);
        n64Var.a(esd.class, rxd.a);
        n64Var.a(wrd.class, xxd.a);
        n64Var.a(uqd.class, rvd.a);
        n64Var.a(pqd.class, xvd.a);
        n64Var.a(nsd.class, cyd.a);
        n64Var.a(hsd.class, hyd.a);
        n64Var.a(usd.class, qyd.a);
        n64Var.a(ssd.class, uyd.a);
        n64Var.a(bud.class, l0e.a);
        n64Var.a(ytd.class, r0e.a);
        n64Var.a(ftd.class, azd.a);
        n64Var.a(zsd.class, izd.a);
        n64Var.a(mtd.class, qzd.a);
        n64Var.a(jtd.class, wzd.a);
        n64Var.a(saf.class, dle.a);
        n64Var.a(n9f.class, n6e.a);
        n64Var.a(daf.class, wbe.a);
        n64Var.a(z9f.class, rbe.a);
        n64Var.a(r9f.class, s7e.a);
        n64Var.a(naf.class, vke.a);
        n64Var.a(faf.class, pke.a);
        n64Var.a(jnb.class, ile.a);
        n64Var.a(s9f.class, i8e.a);
        n64Var.a(rsb.class, zne.a);
        n64Var.a(dbf.class, foe.a);
        n64Var.a(zaf.class, yne.a);
        n64Var.a(l7f.class, bme.a);
        n64Var.a(gve.class, p8e.a);
        n64Var.a(mwe.class, aae.a);
        n64Var.a(uoe.class, t1e.a);
        n64Var.a(nue.class, d8e.a);
        n64Var.a(qve.class, n9e.a);
        n64Var.a(wte.class, a7e.a);
        n64Var.a(cze.class, mbe.a);
        n64Var.a(tye.class, ibe.a);
        n64Var.a(mpd.class, wud.a);
        n64Var.a(u8f.class, ane.a);
        n64Var.a(e9f.class, mne.a);
        n64Var.a(b9f.class, fne.a);
        n64Var.a(ooe.class, j1e.a);
        n64Var.a(mse.class, f5e.a);
        n64Var.a(fse.class, z4e.a);
        n64Var.a(ore.class, y4e.a);
        n64Var.a(wze.class, oce.a);
        n64Var.a(f0f.class, vce.a);
        n64Var.a(xze.class, uce.a);
        n64Var.a(srd.class, exd.a);
        n64Var.a(nrd.class, kxd.a);
        n64Var.a(s5f.class, hie.a);
        n64Var.a(d6f.class, wie.a);
        n64Var.a(w5f.class, lie.a);
        n64Var.a(x5f.class, vie.a);
        n64Var.a(utd.class, c0e.a);
        n64Var.a(ptd.class, i0e.a);
        n64Var.a(g8f.class, ome.a);
        n64Var.a(c8f.class, ime.a);
    }

    @Override
    public final yrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new p2a();
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final yrc f(uk2 uk2Var, x43 x43Var) {
        return l4c.a(this, uk2Var, x43Var);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(bb7 bb7Var) {
        return true;
    }

    public final kaf g(is4 is4Var) {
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
                    return new bs5();
                case 2:
                    return new gs5(null);
                case 3:
                    return new qs((byte) 1);
                case 4:
                    return new tya();
            }
        }
        hi6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final Object mo22get() {
        return new xk5(Executors.newSingleThreadExecutor(), (byte) 1);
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
                hi6.j(qs9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        hi6.j("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (nr6.class) {
            nr6.a(context);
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
    public final gq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    t0f.a(openRawResource);
                    t0f.a(byteArrayOutputStream);
                    er6 er6Var = new er6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = er6Var;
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
    public final cq5 newCameraUpdateLatLng(kq5 kq5Var) {
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLng);
            Parcel Q = drdVar.Q(R, 8);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override
    public final cq5 newCameraUpdateLatLngBounds(eq5 eq5Var, int i) {
        LatLngBounds latLngBounds = ((r65) eq5Var).a;
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = drdVar.Q(R, 10);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override
    public final cq5 newCameraUpdateLatLngZoom(kq5 kq5Var, float f2) {
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        try {
            drd drdVar = f6e.a;
            l7f.i(drdVar, "CameraUpdateFactory is not initialized");
            Parcel R = drdVar.R();
            lwd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = drdVar.Q(R, 9);
            kr5 T = iz7.T(Q.readStrongBinder());
            Q.recycle();
            return new q65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            zad.g(e2);
            return null;
        }
    }

    @Override
    public final dq5 onCreateCircleOptions() {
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
    public final fq5 onCreateLatLngBoundsBuilder() {
        pd3 pd3Var = new pd3((byte) 12);
        d66 d66Var = new d66((byte) 0);
        d66Var.b = Double.POSITIVE_INFINITY;
        d66Var.c = Double.NEGATIVE_INFINITY;
        d66Var.d = Double.NaN;
        d66Var.e = Double.NaN;
        pd3Var.b = d66Var;
        return pd3Var;
    }

    @Override
    public final hq5 onCreateMapView(Context context) {
        mo2 mo2Var = new mo2((byte) 6, false);
        mo2Var.b = new n7a(mo2Var, context);
        return mo2Var;
    }

    @Override
    public final iq5 onCreateMarkerOptions() {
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
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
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
        cl6 cl6Var = exf.n;
        cl6 cl6Var2 = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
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
    public final void E1(ya7 ya7Var) {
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
    public final void b0(bb7 bb7Var) {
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
    public final void l0(bb7 bb7Var) {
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
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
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
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
