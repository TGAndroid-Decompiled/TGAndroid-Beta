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
public final class ewe implements qp9, bm8, tlc, x03, b50, re4, IMapsProvider, yrc, ve2, k2d, i50 {
    public static final ewe a = new Object();
    public static final ewe b = new Object();
    public static final ewe c = new Object();
    public static final ewe d = new Object();
    public static final ewe e = new Object();
    public static final ewe f = new Object();
    public static final ewe h = new Object();
    public static final ewe n = new Object();
    public static final ewe r = new Object();
    public static final ewe s = new Object();
    public static final ewe w = new Object();
    public static final ewe x = new Object();
    public static final ewe y = new Object();

    public static gm6 e(fm6 fm6Var, rd rdVar) {
        IOException iOException = (IOException) rdVar.c;
        if (iOException instanceof rt5) {
            int i = ((rt5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!fm6Var.e) {
                    if (fm6Var.a(1)) {
                        return new gm6(1, 300000L);
                    }
                    if (fm6Var.a(2)) {
                        return new gm6(2, 60000L);
                    }
                    return null;
                } else if (fm6Var.a(2)) {
                    return new gm6(2, 60000L);
                } else {
                    if (fm6Var.a(1)) {
                        return new gm6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long g(rd rdVar) {
        for (Throwable th = (IOException) rdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof md8) && !(th instanceof FileNotFoundException) && !(th instanceof ot5) && !(th instanceof pm6)) {
                if ((th instanceof lb3) && ((lb3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((rdVar.b - 1) * 1000, 5000);
    }

    public static short j(short s2, short s3) {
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
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void E0() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final rkc I1(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i <= i2) {
            if (i3 != 1 && i3 != 2) {
                nn6.k(le9.l(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
        nn6.k("Illegal use of UpsampleAudioResampler");
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void S1(sfa sfaVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        jq6 jq6Var = c5e.H;
        ((exd) ((l7g) obj).k()).Z();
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

    @Override
    public final boolean b2(int i) {
        return false;
    }

    public final void c(h94 h94Var) {
        h94Var.a(qjf.class, eye.a);
        h94Var.a(erf.class, j9f.a);
        h94Var.a(tjf.class, jye.a);
        h94Var.a(hkf.class, tye.a);
        h94Var.a(yjf.class, pye.a);
        h94Var.a(dkf.class, yye.a);
        h94Var.a(yef.class, yte.a);
        h94Var.a(tef.class, ste.a);
        h94Var.a(mhf.class, swe.a);
        h94Var.a(sqf.class, m7f.a);
        h94Var.a(qef.class, mte.a);
        h94Var.a(kef.class, gte.a);
        h94Var.a(slf.class, n1f.a);
        h94Var.a(ctf.class, gve.a);
        h94Var.a(ugf.class, tve.a);
        h94Var.a(dgf.class, ave.a);
        h94Var.a(v0c.class, s1f.a);
        h94Var.a(hqf.class, y6f.a);
        h94Var.a(lqf.class, e7f.a);
        h94Var.a(vpf.class, s6f.a);
        h94Var.a(xkf.class, h0f.a);
        h94Var.a(atf.class, hoe.a);
        h94Var.a(dlf.class, n0f.a);
        h94Var.a(bmf.class, y1f.a);
        h94Var.a(knf.class, d3f.a);
        h94Var.a(bnf.class, x2f.a);
        h94Var.a(qmf.class, q2f.a);
        h94Var.a(cof.class, b4f.a);
        h94Var.a(fof.class, h4f.a);
        h94Var.a(mof.class, t4f.a);
        h94Var.a(iof.class, n4f.a);
        h94Var.a(tkf.class, c0f.a);
        h94Var.a(pof.class, y4f.a);
        h94Var.a(rof.class, c5f.a);
        h94Var.a(uof.class, g5f.a);
        h94Var.a(zof.class, m5f.a);
        h94Var.a(rpf.class, k6f.a);
        h94Var.a(opf.class, p6f.a);
        h94Var.a(ynf.class, h3f.a);
        h94Var.a(nif.class, wxe.a);
        h94Var.a(rnf.class, p3f.a);
        h94Var.a(nnf.class, l3f.a);
        h94Var.a(vnf.class, u3f.a);
        h94Var.a(nqf.class, i7f.a);
        h94Var.a(nrf.class, caf.a);
        h94Var.a(wbf.class, ype.a);
        h94Var.a(obf.class, jpe.a);
        h94Var.a(kbf.class, cpe.a);
        h94Var.a(sbf.class, ppe.a);
        h94Var.a(dcf.class, jqe.a);
        h94Var.a(bcf.class, dqe.a);
        h94Var.a(hcf.class, pqe.a);
        h94Var.a(kcf.class, uqe.a);
        h94Var.a(edf.class, bse.a);
        h94Var.a(mdf.class, gse.a);
        h94Var.a(pdf.class, kse.a);
        h94Var.a(bie.class, mne.a);
        h94Var.a(iie.class, xne.a);
        h94Var.a(eie.class, rne.a);
        h94Var.a(whf.class, kxe.a);
        h94Var.a(eff.class, fue.a);
        h94Var.a(y9.class, sie.a);
        h94Var.a(zbe.class, zie.a);
        h94Var.a(uff.class, que.a);
        h94Var.a(g36.class, rje.a);
        h94Var.a(ice.class, xje.a);
        h94Var.a(nee.class, yke.a);
        h94Var.a(fee.class, ele.a);
        h94Var.a(xce.class, dke.a);
        h94Var.a(sce.class, jke.a);
        h94Var.a(ofe.class, jle.a);
        h94Var.a(cfe.class, nle.a);
        h94Var.a(bge.class, sle.a);
        h94Var.a(vfe.class, wle.a);
        h94Var.a(whe.class, fne.a);
        h94Var.a(qhe.class, jne.a);
        h94Var.a(lge.class, bme.a);
        h94Var.a(hge.class, gme.a);
        h94Var.a(wge.class, lme.a);
        h94Var.a(sge.class, pme.a);
        h94Var.a(gsf.class, l8f.a);
        h94Var.a(prf.class, lue.a);
        h94Var.a(yrf.class, uze.a);
        h94Var.a(wrf.class, pze.a);
        h94Var.a(rrf.class, ove.a);
        h94Var.a(dsf.class, e8f.a);
        h94Var.a(bsf.class, b8f.a);
        h94Var.a(ksf.class, r8f.a);
        h94Var.a(urf.class, ywe.a);
        h94Var.a(rsf.class, laf.a);
        h94Var.a(psf.class, qaf.a);
        h94Var.a(msf.class, iaf.a);
        h94Var.a(tqf.class, v8f.a);
        h94Var.a(qhf.class, exe.a);
        h94Var.a(sif.class, aye.a);
        h94Var.a(ebf.class, noe.a);
        h94Var.a(ygf.class, lwe.a);
        h94Var.a(jif.class, pxe.a);
        h94Var.a(yff.class, vue.a);
        h94Var.a(mpa.class, jze.a);
        h94Var.a(lkf.class, eze.a);
        h94Var.a(tbe.class, oie.a);
        h94Var.a(hrf.class, p9f.a);
        h94Var.a(lrf.class, y9f.a);
        h94Var.a(irf.class, u9f.a);
        h94Var.a(zaf.class, aoe.a);
        h94Var.a(eef.class, zse.a);
        h94Var.a(aef.class, vse.a);
        h94Var.a(udf.class, rse.a);
        h94Var.a(glf.class, t0f.a);
        h94Var.a(olf.class, j1f.a);
        h94Var.a(dvb.class, z0f.a);
        h94Var.a(aee.class, pke.a);
        h94Var.a(ude.class, tke.a);
        h94Var.a(cpf.class, r5f.a);
        h94Var.a(npf.class, g6f.a);
        h94Var.a(gpf.class, w5f.a);
        h94Var.a(kpf.class, b6f.a);
        h94Var.a(jhe.class, ume.a);
        h94Var.a(dhe.class, yme.a);
        h94Var.a(yqf.class, e9f.a);
        h94Var.a(vqf.class, z8f.a);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final Object d(eu9 eu9Var) {
        return Integer.valueOf(((nse) eu9Var).b);
    }

    @Override
    public final l4c e2() {
        return null;
    }

    public final int f(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final int getInstallMapsString() {
        return 2131748881;
    }

    @Override
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(j(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (jx6.class) {
            jx6.f(context);
        }
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    public final java.lang.Object l(java.util.List r6, defpackage.sb3 r7, defpackage.w03 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewe.l(java.util.List, sb3, w03):java.lang.Object");
    }

    @Override
    public final av5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    ibf.a(openRawResource);
                    ibf.a(byteArrayOutputStream);
                    ax6 ax6Var = new ax6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = ax6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        return new gaa();
    }

    @Override
    public final wu5 newCameraUpdateLatLng(ev5 ev5Var) {
        LatLng latLng = new LatLng(ev5Var.a, ev5Var.b);
        try {
            n1e n1eVar = xge.a;
            mif.i(n1eVar, "CameraUpdateFactory is not initialized");
            Parcel R = n1eVar.R();
            u6e.b(R, latLng);
            Parcel Q = n1eVar.Q(R, 8);
            ew5 T = l58.T(Q.readStrongBinder());
            Q.recycle();
            return new gb5(new pl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hpd.i(e2);
            return null;
        }
    }

    @Override
    public final wu5 newCameraUpdateLatLngBounds(yu5 yu5Var, int i) {
        LatLngBounds latLngBounds = ((hb5) yu5Var).a;
        try {
            n1e n1eVar = xge.a;
            mif.i(n1eVar, "CameraUpdateFactory is not initialized");
            Parcel R = n1eVar.R();
            u6e.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = n1eVar.Q(R, 10);
            ew5 T = l58.T(Q.readStrongBinder());
            Q.recycle();
            return new gb5(new pl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hpd.i(e2);
            return null;
        }
    }

    @Override
    public final wu5 newCameraUpdateLatLngZoom(ev5 ev5Var, float f2) {
        LatLng latLng = new LatLng(ev5Var.a, ev5Var.b);
        try {
            n1e n1eVar = xge.a;
            mif.i(n1eVar, "CameraUpdateFactory is not initialized");
            Parcel R = n1eVar.R();
            u6e.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = n1eVar.Q(R, 9);
            ew5 T = l58.T(Q.readStrongBinder());
            Q.recycle();
            return new gb5(new pl0(T, (byte) 1));
        } catch (RemoteException e2) {
            hpd.i(e2);
            return null;
        }
    }

    @Override
    public final int o(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final xu5 onCreateCircleOptions() {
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
    public final zu5 onCreateLatLngBoundsBuilder() {
        br4 br4Var = new br4((byte) 5, false);
        kb6 kb6Var = new kb6((byte) 0);
        kb6Var.b = Double.POSITIVE_INFINITY;
        kb6Var.c = Double.NEGATIVE_INFINITY;
        kb6Var.d = Double.NaN;
        kb6Var.e = Double.NaN;
        br4Var.b = kb6Var;
        return br4Var;
    }

    @Override
    public final bv5 onCreateMapView(Context context) {
        pp2 pp2Var = new pp2((byte) 8, false);
        pp2Var.b = new gfa(pp2Var, context);
        return pp2Var;
    }

    @Override
    public final cv5 onCreateMarkerOptions() {
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.e = 0.5f;
        obj2.f = 1.0f;
        obj2.n = true;
        obj2.r = false;
        obj2.s = 0.0f;
        obj2.w = 0.5f;
        obj2.x = 0.0f;
        obj2.y = 1.0f;
        obj.a = obj2;
        return obj;
    }

    @Override
    public final h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
