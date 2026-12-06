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
public final class lcf implements os2, f43, rg9, qac, uce, wl5, u39, IMapsProvider, wgc, kd2, opc, s40 {
    public static lcf G;
    public static lcf b;
    public final byte a;
    public static final lcf c = new lcf((byte) 1);
    public static final lcf d = new lcf((byte) 2);
    public static final lcf e = new lcf((byte) 3);
    public static final lcf f = new lcf((byte) 4);
    public static final lcf h = new lcf((byte) 5);
    public static final lcf n = new lcf((byte) 6);
    public static final lcf r = new lcf((byte) 7);
    public static final lcf s = new lcf((byte) 8);
    public static final lcf w = new lcf((byte) 9);
    public static final lcf x = new lcf((byte) 10);
    public static final lcf y = new lcf((byte) 11);
    public static final lcf E = new lcf((byte) 12);
    public static final lcf F = new lcf((byte) 13);

    public lcf(byte b2) {
        this.a = b2;
    }

    public static void d(f9d f9dVar, boolean z) {
        String str;
        vs0 vs0Var;
        nt9 nt9Var;
        w8d g = z8d.g(f9dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(f9dVar.a);
        sb.append(": engine process died");
        if (z) {
            str = ", restarting";
        } else {
            str = "";
        }
        to9.s(str, sb);
        if (z && g != null && (nt9Var = g.y) != null) {
            if (nt9Var.h0 && nt9Var.a0 != null) {
                nt9Var.t0();
                nt9Var.s0();
            }
        } else if (z && g != null && (vs0Var = g.p) != null && vs0Var.G) {
            vs0Var.g();
            vs0Var.e();
        }
    }

    public static synchronized void o() {
        synchronized (lcf.class) {
            if (b == null) {
                b = new lcf((byte) 0);
            }
        }
    }

    @Override
    public final boolean C1(um umVar) {
        return false;
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final xk8 I1() {
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override
    public final pw1 R() {
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    public final void a(u54 u54Var) {
        u54Var.a(jve.class, p7e.a);
        u54Var.a(d6f.class, eke.a);
        u54Var.a(kve.class, t7e.a);
        u54Var.a(cwe.class, e8e.a);
        u54Var.a(qve.class, d8e.a);
        u54Var.a(yve.class, n8e.a);
        u54Var.a(oqe.class, m3e.a);
        u54Var.a(lqe.class, i3e.a);
        u54Var.a(lse.class, o5e.a);
        u54Var.a(u4f.class, uhe.a);
        u54Var.a(kqe.class, c3e.a);
        u54Var.a(cqe.class, w2e.a);
        u54Var.a(uxe.class, jae.a);
        u54Var.a(b9f.class, x4e.a);
        u54Var.a(sre.class, i5e.a);
        u54Var.a(mre.class, r4e.a);
        u54Var.a(vxe.class, rae.a);
        u54Var.a(h4f.class, fhe.a);
        u54Var.a(i4f.class, khe.a);
        u54Var.a(c4f.class, yge.a);
        u54Var.a(twe.class, p9e.a);
        u54Var.a(w8f.class, zyd.a);
        u54Var.a(bxe.class, u9e.a);
        u54Var.a(dye.class, wae.a);
        u54Var.a(rye.class, hbe.a);
        u54Var.a(jye.class, fbe.a);
        u54Var.a(iye.class, xae.a);
        u54Var.a(o1f.class, yce.a);
        u54Var.a(lp6.class, dde.a);
        u54Var.a(c2f.class, pde.a);
        u54Var.a(x1f.class, jde.a);
        u54Var.a(swe.class, l9e.a);
        u54Var.a(d2f.class, ude.a);
        u54Var.a(n2f.class, bfe.a);
        u54Var.a(s2f.class, gfe.a);
        u54Var.a(t2f.class, qfe.a);
        u54Var.a(t3f.class, mge.a);
        u54Var.a(s3f.class, sge.a);
        u54Var.a(j1f.class, nbe.a);
        u54Var.a(ote.class, d7e.a);
        u54Var.a(j0f.class, jce.a);
        u54Var.a(gze.class, cce.a);
        u54Var.a(z0f.class, pce.a);
        u54Var.a(p4f.class, phe.a);
        u54Var.a(p6f.class, ale.a);
        u54Var.a(cne.class, xzd.a);
        u54Var.a(pme.class, mzd.a);
        u54Var.a(jme.class, izd.a);
        u54Var.a(ume.class, szd.a);
        u54Var.a(nne.class, b1e.a);
        u54Var.a(hne.class, v0e.a);
        u54Var.a(tne.class, g1e.a);
        u54Var.a(eoe.class, o1e.a);
        u54Var.a(joe.class, t1e.a);
        u54Var.a(noe.class, x1e.a);
        u54Var.a(xoe.class, d2e.a);
        u54Var.a(prd.class, hyd.a);
        u54Var.a(bsd.class, pyd.a);
        u54Var.a(urd.class, nyd.a);
        u54Var.a(vse.class, r6e.a);
        u54Var.a(tqe.class, t3e.a);
        u54Var.a(knd.class, ksd.a);
        u54Var.a(cnd.class, psd.a);
        u54Var.a(are.class, e4e.a);
        u54Var.a(vnd.class, tsd.a);
        u54Var.a(qnd.class, ysd.a);
        u54Var.a(opd.class, cvd.a);
        u54Var.a(gpd.class, ivd.a);
        u54Var.a(eod.class, ctd.a);
        u54Var.a(znd.class, itd.a);
        u54Var.a(xpd.class, mvd.a);
        u54Var.a(rpd.class, rvd.a);
        u54Var.a(eqd.class, awd.a);
        u54Var.a(cqd.class, ewd.a);
        u54Var.a(mrd.class, vxd.a);
        u54Var.a(jrd.class, byd.a);
        u54Var.a(pqd.class, kwd.a);
        u54Var.a(jqd.class, swd.a);
        u54Var.a(wqd.class, axd.a);
        u54Var.a(tqd.class, gxd.a);
        u54Var.a(b8f.class, nie.a);
        u54Var.a(x6f.class, x3e.a);
        u54Var.a(n7f.class, g9e.a);
        u54Var.a(j7f.class, b9e.a);
        u54Var.a(b7f.class, c5e.a);
        u54Var.a(x7f.class, fie.a);
        u54Var.a(p7f.class, zhe.a);
        u54Var.a(c8f.class, sie.a);
        u54Var.a(c7f.class, s5e.a);
        u54Var.a(n8f.class, jle.a);
        u54Var.a(m8f.class, ple.a);
        u54Var.a(j8f.class, ile.a);
        u54Var.a(v4f.class, lje.a);
        u54Var.a(qse.class, z5e.a);
        u54Var.a(wte.class, k7e.a);
        u54Var.a(eme.class, czd.a);
        u54Var.a(xre.class, n5e.a);
        u54Var.a(ate.class, x6e.a);
        u54Var.a(gre.class, k4e.a);
        u54Var.a(mwe.class, w8e.a);
        u54Var.a(dwe.class, s8e.a);
        u54Var.a(wmd.class, hsd.a);
        u54Var.a(e6f.class, kke.a);
        u54Var.a(o6f.class, wke.a);
        u54Var.a(l6f.class, pke.a);
        u54Var.a(yle.class, tyd.a);
        u54Var.a(wpe.class, p2e.a);
        u54Var.a(ppe.class, j2e.a);
        u54Var.a(yoe.class, i2e.a);
        u54Var.a(gxe.class, y9e.a);
        u54Var.a(pxe.class, fae.a);
        u54Var.a(hxe.class, eae.a);
        u54Var.a(cpd.class, pud.a);
        u54Var.a(xod.class, vud.a);
        u54Var.a(c3f.class, rfe.a);
        u54Var.a(n3f.class, gge.a);
        u54Var.a(g3f.class, vfe.a);
        u54Var.a(h3f.class, fge.a);
        u54Var.a(frd.class, mxd.a);
        u54Var.a(zqd.class, sxd.a);
        u54Var.a(q5f.class, yje.a);
        u54Var.a(m5f.class, sje.a);
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zi6 zi6Var = fsd.H;
        ckd ckdVar = (ckd) ((ouf) obj).k();
        ckdVar.W(ckdVar.R(), 19);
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
    public final boolean b0() {
        return false;
    }

    public final q7f c(or4 or4Var) {
        String str = or4Var.t;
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
                    return new is((byte) 0);
                case 1:
                    return new aq5();
                case 2:
                    return new fq5(null);
                case 3:
                    return new is((byte) 1);
                case 4:
                    return new qwa();
            }
        }
        eg6.i(f10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object j = vn2Var.j(new l79(re0.class, Executor.class));
                j.getClass();
                return new u74((Executor) j);
            default:
                return new n6e((gl7) vn2Var.b(gl7.class));
        }
    }

    @Override
    public final lpc e(Class cls, g43 g43Var) {
        g43Var.getClass();
        return new t0a();
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Object mo0get() {
        return new wi5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748943;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final v48 h(sl5 sl5Var, ol5 ol5Var) {
        return new vl5(sl5Var, ol5Var);
    }

    @Override
    public final boolean h2(int i) {
        return false;
    }

    @Override
    public final lpc i(ek2 ek2Var, g43 g43Var) {
        return pvb.a(this, ek2Var, g43Var);
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (kp6.class) {
            kp6.a(context);
        }
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override
    public final utb k2() {
        return null;
    }

    public final boolean l(or4 or4Var) {
        String str = or4Var.t;
        if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final fo5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    vxe.a(openRawResource);
                    vxe.a(byteArrayOutputStream);
                    bp6 bp6Var = new bp6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = bp6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override
    public final v48 n() {
        return new vl5(sl5.o, null);
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    @Override
    public final bo5 newCameraUpdateLatLng(jo5 jo5Var) {
        LatLng latLng = new LatLng(jo5Var.a, jo5Var.b);
        try {
            nod nodVar = p3e.a;
            r4f.i(nodVar, "CameraUpdateFactory is not initialized");
            Parcel R = nodVar.R();
            wtd.b(R, latLng);
            Parcel Q = nodVar.Q(R, 8);
            jp5 T = px7.T(Q.readStrongBinder());
            Q.recycle();
            return new t45(new yk0(T, (byte) 1));
        } catch (RemoteException e2) {
            i8d.j(e2);
            return null;
        }
    }

    @Override
    public final bo5 newCameraUpdateLatLngBounds(do5 do5Var, int i) {
        LatLngBounds latLngBounds = ((u45) do5Var).a;
        try {
            nod nodVar = p3e.a;
            r4f.i(nodVar, "CameraUpdateFactory is not initialized");
            Parcel R = nodVar.R();
            wtd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = nodVar.Q(R, 10);
            jp5 T = px7.T(Q.readStrongBinder());
            Q.recycle();
            return new t45(new yk0(T, (byte) 1));
        } catch (RemoteException e2) {
            i8d.j(e2);
            return null;
        }
    }

    @Override
    public final bo5 newCameraUpdateLatLngZoom(jo5 jo5Var, float f2) {
        LatLng latLng = new LatLng(jo5Var.a, jo5Var.b);
        try {
            nod nodVar = p3e.a;
            r4f.i(nodVar, "CameraUpdateFactory is not initialized");
            Parcel R = nodVar.R();
            wtd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = nodVar.Q(R, 9);
            jp5 T = px7.T(Q.readStrongBinder());
            Q.recycle();
            return new t45(new yk0(T, (byte) 1));
        } catch (RemoteException e2) {
            i8d.j(e2);
            return null;
        }
    }

    @Override
    public final co5 onCreateCircleOptions() {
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
    public final eo5 onCreateLatLngBoundsBuilder() {
        ad3 ad3Var = new ad3((byte) 12);
        b46 b46Var = new b46((byte) 0);
        b46Var.b = Double.POSITIVE_INFINITY;
        b46Var.c = Double.NEGATIVE_INFINITY;
        b46Var.d = Double.NaN;
        b46Var.e = Double.NaN;
        ad3Var.b = b46Var;
        return ad3Var;
    }

    @Override
    public final go5 onCreateMapView(Context context) {
        vn2 vn2Var = new vn2((byte) 6, false);
        vn2Var.b = new ku(vn2Var, context);
        return vn2Var;
    }

    @Override
    public final ho5 onCreateMarkerOptions() {
        xu4 xu4Var = new xu4((byte) 3, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        xu4Var.b = obj;
        return xu4Var;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                eg6.i(to9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        eg6.i("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final Object zza() {
        zi6 zi6Var = puf.n;
        zi6 zi6Var2 = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        r4f.h(oe1Var);
        r4f.e("Must be called from the main thread.");
        return oe1Var.e.a;
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void j2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void A(qd2 qd2Var) {
    }

    @Override
    public final void B0(qd2 qd2Var) {
    }

    @Override
    public final void F1(qd2 qd2Var) {
    }

    @Override
    public final void G(qd2 qd2Var) {
    }

    @Override
    public final void H1(qd2 qd2Var) {
    }

    @Override
    public final void J0(qd2 qd2Var) {
    }

    @Override
    public final void M1(qd2 qd2Var) {
    }

    @Override
    public final void N(qd2 qd2Var) {
    }

    @Override
    public final void O0(qd2 qd2Var) {
    }

    @Override
    public final void P(qd2 qd2Var) {
    }

    @Override
    public final void S(k97 k97Var) {
    }

    @Override
    public final void W0(qd2 qd2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void a1(qd2 qd2Var) {
    }

    @Override
    public final void c0(k97 k97Var) {
    }

    @Override
    public final void c1(qd2 qd2Var) {
    }

    @Override
    public final void d2(qd2 qd2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void i0(qd2 qd2Var) {
    }

    @Override
    public final void j1(qd2 qd2Var) {
    }

    @Override
    public final void k(qd2 qd2Var) {
    }

    @Override
    public final void l2(qd2 qd2Var) {
    }

    @Override
    public final void p1(h97 h97Var) {
    }

    @Override
    public final void x1(qd2 qd2Var) {
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void i1(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override
    public final void u(qd2 qd2Var, float f2, float f3) {
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
