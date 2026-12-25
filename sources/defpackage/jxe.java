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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class jxe implements iq9, nm8, pmc, x13, b60, tf4, IMapsProvider, xsc, wf2, j3d, i60 {
    public static final jxe a = new Object();
    public static final jxe b = new Object();
    public static final jxe c = new Object();
    public static final jxe d = new Object();
    public static final jxe e = new Object();
    public static final jxe f = new Object();
    public static final jxe h = new Object();
    public static final jxe n = new Object();
    public static final jxe r = new Object();
    public static final jxe s = new Object();
    public static final jxe w = new Object();
    public static final jxe x = new Object();
    public static final jxe y = new Object();

    public static mn6 e(ln6 ln6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (iOException instanceof uu5) {
            int i = ((uu5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!ln6Var.e) {
                    if (ln6Var.a(1)) {
                        return new mn6(1, 300000L);
                    }
                    if (ln6Var.a(2)) {
                        return new mn6(2, 60000L);
                    }
                    return null;
                } else if (ln6Var.a(2)) {
                    return new mn6(2, 60000L);
                } else {
                    if (ln6Var.a(1)) {
                        return new mn6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long i(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof be8) && !(th instanceof FileNotFoundException) && !(th instanceof ru5) && !(th instanceof vn6)) {
                if ((th instanceof nc3) && ((nc3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((reVar.b - 1) * 1000, 5000);
    }

    public static short l(short s2, short s3) {
        int i;
        int i2 = s2 + 32768;
        int i3 = s3 + 32768;
        int i4 = 65535;
        if (i2 >= 32768 && i3 >= 32768) {
            i = (((i2 + i3) << 1) - ((i2 * i3) / 32768)) - 65535;
        } else {
            i = (i2 * i3) / 32768;
        }
        if (i != 65536) {
            i4 = i;
        }
        return (short) (i4 - 32768);
    }

    @Override
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final cu8 G1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I1(long j) {
        return false;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                to6.k(bxb.i(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        to6.k("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        return null;
    }

    @Override
    public final int P(dg2 dg2Var) {
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return true;
    }

    @Override
    public final gy1 R() {
        return null;
    }

    @Override
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        return null;
    }

    @Override
    public final void Z() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        pr6 pr6Var = i6e.H;
        ((jyd) ((o8g) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    public final void c(ma4 ma4Var) {
        ma4Var.c(ukf.class, jze.a);
        ma4Var.c(isf.class, naf.a);
        ma4Var.c(xkf.class, oze.a);
        ma4Var.c(llf.class, yze.a);
        ma4Var.c(clf.class, uze.a);
        ma4Var.c(hlf.class, d0f.a);
        ma4Var.c(fy6.class, eve.a);
        ma4Var.c(xff.class, yue.a);
        ma4Var.c(qif.class, xxe.a);
        ma4Var.c(wrf.class, q8f.a);
        ma4Var.c(uff.class, sue.a);
        ma4Var.c(off.class, mue.a);
        ma4Var.c(wmf.class, s2f.a);
        ma4Var.c(guf.class, lwe.a);
        ma4Var.c(yhf.class, ywe.a);
        ma4Var.c(hhf.class, fwe.a);
        ma4Var.c(bnf.class, x2f.a);
        ma4Var.c(lrf.class, c8f.a);
        ma4Var.c(prf.class, i8f.a);
        ma4Var.c(zqf.class, w7f.a);
        ma4Var.c(bmf.class, m1f.a);
        ma4Var.c(euf.class, npe.a);
        ma4Var.c(hmf.class, s1f.a);
        ma4Var.c(fnf.class, d3f.a);
        ma4Var.c(oof.class, h4f.a);
        ma4Var.c(fof.class, b4f.a);
        ma4Var.c(unf.class, u3f.a);
        ma4Var.c(gpf.class, f5f.a);
        ma4Var.c(jpf.class, l5f.a);
        ma4Var.c(qpf.class, x5f.a);
        ma4Var.c(mpf.class, r5f.a);
        ma4Var.c(xlf.class, h1f.a);
        ma4Var.c(tpf.class, c6f.a);
        ma4Var.c(pwc.class, g6f.a);
        ma4Var.c(ypf.class, k6f.a);
        ma4Var.c(dqf.class, q6f.a);
        ma4Var.c(vqf.class, o7f.a);
        ma4Var.c(sqf.class, t7f.a);
        ma4Var.c(cpf.class, l4f.a);
        ma4Var.c(rjf.class, bze.a);
        ma4Var.c(vof.class, t4f.a);
        ma4Var.c(rof.class, p4f.a);
        ma4Var.c(zof.class, y4f.a);
        ma4Var.c(rrf.class, m8f.a);
        ma4Var.c(rsf.class, gbf.a);
        ma4Var.c(adf.class, ere.a);
        ma4Var.c(scf.class, pqe.a);
        ma4Var.c(ocf.class, iqe.a);
        ma4Var.c(wcf.class, vqe.a);
        ma4Var.c(hdf.class, pre.a);
        ma4Var.c(fdf.class, jre.a);
        ma4Var.c(ldf.class, vre.a);
        ma4Var.c(odf.class, ase.a);
        ma4Var.c(ief.class, hte.a);
        ma4Var.c(qef.class, mte.a);
        ma4Var.c(tef.class, qte.a);
        ma4Var.c(ije.class, soe.a);
        ma4Var.c(pje.class, dpe.a);
        ma4Var.c(lje.class, xoe.a);
        ma4Var.c(ajf.class, pye.a);
        ma4Var.c(igf.class, lve.a);
        ma4Var.c(w9.class, zje.a);
        ma4Var.c(hde.class, gke.a);
        ma4Var.c(ygf.class, vve.a);
        ma4Var.c(vde.class, yke.a);
        ma4Var.c(qde.class, ele.a);
        ma4Var.c(ufe.class, eme.a);
        ma4Var.c(mfe.class, kme.a);
        ma4Var.c(fee.class, kle.a);
        ma4Var.c(aee.class, rle.a);
        ma4Var.c(vge.class, pme.a);
        ma4Var.c(jge.class, tme.a);
        ma4Var.c(ihe.class, yme.a);
        ma4Var.c(che.class, cne.a);
        ma4Var.c(dje.class, loe.a);
        ma4Var.c(xie.class, poe.a);
        ma4Var.c(she.class, hne.a);
        ma4Var.c(ohe.class, mne.a);
        ma4Var.c(die.class, rne.a);
        ma4Var.c(zhe.class, vne.a);
        ma4Var.c(ktf.class, p9f.a);
        ma4Var.c(tsf.class, qve.a);
        ma4Var.c(ctf.class, z0f.a);
        ma4Var.c(atf.class, u0f.a);
        ma4Var.c(vsf.class, twe.a);
        ma4Var.c(htf.class, i9f.a);
        ma4Var.c(ftf.class, f9f.a);
        ma4Var.c(otf.class, v9f.a);
        ma4Var.c(ysf.class, dye.a);
        ma4Var.c(dse.class, pbf.a);
        ma4Var.c(ttf.class, ubf.a);
        ma4Var.c(qtf.class, mbf.a);
        ma4Var.c(xrf.class, z9f.a);
        ma4Var.c(uif.class, jye.a);
        ma4Var.c(wjf.class, fze.a);
        ma4Var.c(icf.class, tpe.a);
        ma4Var.c(cif.class, qxe.a);
        ma4Var.c(njf.class, uye.a);
        ma4Var.c(chf.class, awe.a);
        ma4Var.c(ulf.class, o0f.a);
        ma4Var.c(plf.class, j0f.a);
        ma4Var.c(bde.class, vje.a);
        ma4Var.c(lsf.class, taf.a);
        ma4Var.c(psf.class, cbf.a);
        ma4Var.c(x1e.class, yaf.a);
        ma4Var.c(dcf.class, gpe.a);
        ma4Var.c(iff.class, fue.a);
        ma4Var.c(eff.class, bue.a);
        ma4Var.c(yef.class, xte.a);
        ma4Var.c(kmf.class, y1f.a);
        ma4Var.c(smf.class, o2f.a);
        ma4Var.c(omf.class, e2f.a);
        ma4Var.c(ife.class, vle.a);
        ma4Var.c(cfe.class, zle.a);
        ma4Var.c(gqf.class, v6f.a);
        ma4Var.c(rqf.class, k7f.a);
        ma4Var.c(kqf.class, a7f.a);
        ma4Var.c(oqf.class, f7f.a);
        ma4Var.c(qie.class, aoe.a);
        ma4Var.c(kie.class, eoe.a);
        ma4Var.c(csf.class, iaf.a);
        ma4Var.c(zrf.class, daf.a);
    }

    @Override
    public final Object d(vu9 vu9Var) {
        return Integer.valueOf(((tte) vu9Var).b);
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        return bs1.a(qh7Var);
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        return false;
    }

    public final int g(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748838;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final g3d h(Class cls, d73 d73Var) {
        d73Var.getClass();
        return new uaa();
    }

    @Override
    public final boolean h0(dg2 dg2Var, boolean z) {
        return false;
    }

    @Override
    public final g5c h2() {
        return null;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (ey6.class) {
            ey6.a(context);
        }
    }

    @Override
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final dw5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    ncf.a(openRawResource);
                    ncf.a(byteArrayOutputStream);
                    vx6 vx6Var = new vx6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = vx6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final llc m1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final zv5 newCameraUpdateLatLng(hw5 hw5Var) {
        LatLng latLng = new LatLng(hw5Var.a, hw5Var.b);
        try {
            s2e s2eVar = kie.a;
            rjf.i(s2eVar, "CameraUpdateFactory is not initialized");
            Parcel R = s2eVar.R();
            a8e.b(R, latLng);
            Parcel Q = s2eVar.Q(R, 8);
            hx5 T = m68.T(Q.readStrongBinder());
            Q.recycle();
            return new mc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            pod.k(e2);
            return null;
        }
    }

    @Override
    public final zv5 newCameraUpdateLatLngBounds(bw5 bw5Var, int i) {
        LatLngBounds latLngBounds = ((nc5) bw5Var).a;
        try {
            s2e s2eVar = kie.a;
            rjf.i(s2eVar, "CameraUpdateFactory is not initialized");
            Parcel R = s2eVar.R();
            a8e.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = s2eVar.Q(R, 10);
            hx5 T = m68.T(Q.readStrongBinder());
            Q.recycle();
            return new mc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            pod.k(e2);
            return null;
        }
    }

    @Override
    public final zv5 newCameraUpdateLatLngZoom(hw5 hw5Var, float f2) {
        LatLng latLng = new LatLng(hw5Var.a, hw5Var.b);
        try {
            s2e s2eVar = kie.a;
            rjf.i(s2eVar, "CameraUpdateFactory is not initialized");
            Parcel R = s2eVar.R();
            a8e.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = s2eVar.Q(R, 9);
            hx5 T = m68.T(Q.readStrongBinder());
            Q.recycle();
            return new mc5(new pm0(T, (byte) 1));
        } catch (RemoteException e2) {
            pod.k(e2);
            return null;
        }
    }

    @Override
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final aw5 onCreateCircleOptions() {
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
    public final cw5 onCreateLatLngBoundsBuilder() {
        sp4 sp4Var = new sp4((byte) 7, false);
        qc6 qc6Var = new qc6((byte) 0);
        qc6Var.b = Double.POSITIVE_INFINITY;
        qc6Var.c = Double.NEGATIVE_INFINITY;
        qc6Var.d = Double.NaN;
        qc6Var.e = Double.NaN;
        sp4Var.b = qc6Var;
        return sp4Var;
    }

    @Override
    public final ew5 onCreateMapView(Context context) {
        pq2 pq2Var = new pq2((byte) 8, false);
        pq2Var.b = new xfa(pq2Var, context);
        return pq2Var;
    }

    @Override
    public final fw5 onCreateMarkerOptions() {
        mo4 mo4Var = new mo4((byte) 7, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        mo4Var.b = obj;
        return mo4Var;
    }

    public final java.lang.Object p(java.util.List r6, defpackage.uc3 r7, defpackage.w13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxe.p(java.util.List, uc3, w13):java.lang.Object");
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        k31.u(dg2Var.getContext(), str);
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        return false;
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final boolean s1() {
        return false;
    }

    @Override
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }

    @Override
    public final boolean w0(long j) {
        return false;
    }

    @Override
    public final boolean x1(co coVar) {
        return false;
    }

    @Override
    public final void z1(iga igaVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void B0(dg2 dg2Var) {
    }

    @Override
    public final void D1(dg2 dg2Var) {
    }

    @Override
    public final void E(dg2 dg2Var) {
    }

    @Override
    public final void F1(dg2 dg2Var) {
    }

    @Override
    public final void K0(dg2 dg2Var) {
    }

    @Override
    public final void M1(dg2 dg2Var) {
    }

    @Override
    public final void O(dg2 dg2Var) {
    }

    @Override
    public final void O0(dg2 dg2Var) {
    }

    @Override
    public final void Q(dg2 dg2Var) {
    }

    @Override
    public final void R0(dg2 dg2Var) {
    }

    @Override
    public final void S(qh7 qh7Var) {
    }

    @Override
    public final void U0(dg2 dg2Var) {
    }

    @Override
    public final void V(int i) {
    }

    @Override
    public final void W0(dg2 dg2Var) {
    }

    @Override
    public final void b0(qh7 qh7Var) {
    }

    @Override
    public final void b2(dg2 dg2Var) {
    }

    @Override
    public final void c0(String str) {
    }

    @Override
    public final void c1(dg2 dg2Var) {
    }

    @Override
    public final void f0(dg2 dg2Var) {
    }

    @Override
    public final void i1(nh7 nh7Var) {
    }

    @Override
    public final void i2(dg2 dg2Var) {
    }

    @Override
    public final void k(dg2 dg2Var) {
    }

    @Override
    public final void r1(dg2 dg2Var) {
    }

    @Override
    public final void z(dg2 dg2Var) {
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void H1(String str, String str2) {
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void L0(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void Z1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void b1(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(dg2 dg2Var, float f2, float f3) {
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
