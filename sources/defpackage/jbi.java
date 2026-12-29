package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;
public final class jbi implements qs2, z33, pj9, g1f, p5h, l55, zz1, k55, zla, r50, zb4, IMapsProvider, t7f, id2, lif {
    public static jbi b;
    public final byte a;
    public static final jbi c = new jbi((byte) 1);
    public static final jbi d = new jbi((byte) 2);
    public static final jbi e = new jbi((byte) 3);
    public static final jbi f = new jbi((byte) 4);
    public static final jbi h = new jbi((byte) 5);
    public static final jbi n = new jbi((byte) 6);
    public static final jbi r = new jbi((byte) 7);
    public static final jbi s = new jbi((byte) 8);
    public static final jbi w = new jbi((byte) 9);
    public static final jbi x = new jbi((byte) 10);
    public static final jbi y = new jbi((byte) 11);
    public static final jbi H = new jbi((byte) 12);
    public static final jbi I = new jbi((byte) 13);

    public jbi(byte b2) {
        this.a = b2;
    }

    public static ila C1(jbi jbiVar) {
        return new ila(System.currentTimeMillis() + 3600000, new i50(8), new l20(true, false, false), 10.0d, 1.2d, 60);
    }

    public static dz2 F1(Editable editable, int i) {
        Object[] objArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    dz2 dz2Var = objArr[i2];
                    if (dz2Var.a == i) {
                        return dz2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean H1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = cz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new nn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), nn.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (nn) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        } else if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new dz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object F1 = F1(editable, 0);
            if (F1 != null) {
                int spanStart2 = editable.getSpanStart(F1);
                editable.removeSpan(F1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(F1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = cz2.a("language", attributes);
                if (a2 == null) {
                    a2 = cz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = cz2.a("lng", attributes);
                }
                editable.setSpan(new dz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object F12 = F1(editable, 1);
            if (F12 != null) {
                int spanStart3 = editable.getSpanStart(F12);
                editable.removeSpan(F12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(F12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = cz2.a("class", attributes);
                    if (cz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new dz2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                dz2[] dz2VarArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
                for (int length2 = dz2VarArr.length - 1; length2 >= 0; length2--) {
                    dz2 dz2Var = dz2VarArr[length2];
                    if (editable.getSpanFlags(dz2Var) == 17 && ((b2 = dz2Var.a) == 2 || b2 == 3)) {
                        obj = dz2Var;
                        break;
                    }
                }
                if (obj != null) {
                    int spanStart4 = editable.getSpanStart(obj);
                    editable.removeSpan(obj);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(obj, spanStart4, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new dz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object F13 = F1(editable, 3);
                if (F13 != null) {
                    int spanStart5 = editable.getSpanStart(F13);
                    editable.removeSpan(F13);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(F13, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static synchronized void I1() {
        synchronized (jbi.class) {
            if (b == null) {
                b = new jbi((byte) 0);
            }
        }
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final pv1 D() {
        return null;
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final hif M0(Class cls, a43 a43Var) {
        a43Var.getClass();
        return new r3a();
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final ila N0(jbi jbiVar, JSONObject jSONObject) {
        return C1(jbiVar);
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final e0f Z0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zl6 zl6Var = alg.H;
        adg adgVar = (adg) ((fni) obj).k();
        adgVar.W(adgVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void e(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        switch (this.a) {
            case 19:
                if (i >= i2) {
                    if (i3 != 1 && i3 != 2) {
                        ej6.j(mob.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
                        return;
                    }
                    int remaining = shortBuffer.remaining() / i3;
                    int ceil = (int) Math.ceil((i2 / i) * remaining);
                    int i4 = remaining - ceil;
                    float f2 = ceil;
                    float f3 = f2 / f2;
                    float f4 = i4;
                    float f5 = f4 / f4;
                    while (ceil > 0 && i4 > 0) {
                        if (f3 >= f5) {
                            shortBuffer2.put(shortBuffer.get());
                            if (i3 == 2) {
                                shortBuffer2.put(shortBuffer.get());
                            }
                            ceil--;
                            f3 = ceil / f2;
                        } else {
                            shortBuffer.position(shortBuffer.position() + i3);
                            i4--;
                            f5 = i4 / f4;
                        }
                    }
                    return;
                }
                ej6.j("Illegal use of DownsampleAudioResampler");
                return;
            default:
                if (i <= i2) {
                    if (i3 != 1 && i3 != 2) {
                        ej6.j(mob.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
                        return;
                    }
                    int remaining2 = shortBuffer.remaining() / i3;
                    int ceil2 = ((int) Math.ceil((i2 / i) * remaining2)) - remaining2;
                    float f6 = remaining2;
                    float f7 = f6 / f6;
                    float f8 = ceil2;
                    float f9 = f8 / f8;
                    while (remaining2 > 0 && ceil2 > 0) {
                        if (f7 >= f9) {
                            shortBuffer2.put(shortBuffer.get());
                            if (i3 == 2) {
                                shortBuffer2.put(shortBuffer.get());
                            }
                            remaining2--;
                            f7 = remaining2 / f6;
                        } else {
                            shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                            if (i3 == 2) {
                                shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                            }
                            ceil2--;
                            f9 = ceil2 / f8;
                        }
                    }
                    return;
                }
                ej6.j("Illegal use of UpsampleAudioResampler");
                return;
        }
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final ukc g() {
        return null;
    }

    @Override
    public final boolean g2(int i) {
        return false;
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
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    @Override
    public final void h1(b9a b9aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (vs6.class) {
            vs6.a(context);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final TL_stories.StoryItem k0() {
        return null;
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final lq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    krh.a(openRawResource);
                    krh.a(byteArrayOutputStream);
                    ms6 ms6Var = new ms6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = ms6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m0(long j) {
        return false;
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final hq5 newCameraUpdateLatLng(pq5 pq5Var) {
        LatLng latLng = new LatLng(pq5Var.a, pq5Var.b);
        try {
            khg khgVar = oxg.a;
            ryh.i(khgVar, "CameraUpdateFactory is not initialized");
            Parcel R = khgVar.R();
            smg.b(R, latLng);
            Parcel Q = khgVar.Q(R, 8);
            pr5 T = u08.T(Q.readStrongBinder());
            Q.recycle();
            return new h85(new oag(T));
        } catch (RemoteException e2) {
            i3g.k(e2);
            return null;
        }
    }

    @Override
    public final hq5 newCameraUpdateLatLngBounds(jq5 jq5Var, int i) {
        LatLngBounds latLngBounds = ((i85) jq5Var).a;
        try {
            khg khgVar = oxg.a;
            ryh.i(khgVar, "CameraUpdateFactory is not initialized");
            Parcel R = khgVar.R();
            smg.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = khgVar.Q(R, 10);
            pr5 T = u08.T(Q.readStrongBinder());
            Q.recycle();
            return new h85(new oag(T));
        } catch (RemoteException e2) {
            i3g.k(e2);
            return null;
        }
    }

    @Override
    public final hq5 newCameraUpdateLatLngZoom(pq5 pq5Var, float f2) {
        LatLng latLng = new LatLng(pq5Var.a, pq5Var.b);
        try {
            khg khgVar = oxg.a;
            ryh.i(khgVar, "CameraUpdateFactory is not initialized");
            Parcel R = khgVar.R();
            smg.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = khgVar.Q(R, 9);
            pr5 T = u08.T(Q.readStrongBinder());
            Q.recycle();
            return new h85(new oag(T));
        } catch (RemoteException e2) {
            i3g.k(e2);
            return null;
        }
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final iq5 onCreateCircleOptions() {
        zd3 zd3Var = new zd3((byte) 13);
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
        zd3Var.b = obj;
        return zd3Var;
    }

    @Override
    public final kq5 onCreateLatLngBoundsBuilder() {
        be3 be3Var = new be3((byte) 11, false);
        q66 q66Var = new q66((byte) 0);
        q66Var.b = Double.POSITIVE_INFINITY;
        q66Var.c = Double.NEGATIVE_INFINITY;
        q66Var.d = Double.NaN;
        q66Var.e = Double.NaN;
        be3Var.b = q66Var;
        return be3Var;
    }

    @Override
    public final mq5 onCreateMapView(Context context) {
        vn2 vn2Var = new vn2((byte) 8, false);
        vn2Var.b = new p8a(vn2Var, context);
        return vn2Var;
    }

    @Override
    public final nq5 onCreateMarkerOptions() {
        cf3 cf3Var = new cf3((byte) 11, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        cf3Var.b = obj;
        return cf3Var;
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final i9d q() {
        return null;
    }

    @Override
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object i = vn2Var.i(new sa9(la6.class, Executor.class));
                i.getClass();
                return new w84((Executor) i);
            default:
                return new izg((do7) vn2Var.b(do7.class));
        }
    }

    @Override
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        return mob.a(this, fk2Var, a43Var);
    }

    @Override
    public final boolean t0() {
        return false;
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    public final void w1(t64 t64Var) {
        t64Var.a(coh.class, k0h.a);
        t64Var.a(vyh.class, ych.a);
        t64Var.a(doh.class, o0h.a);
        t64Var.a(voh.class, z0h.a);
        t64Var.a(joh.class, y0h.a);
        t64Var.a(roh.class, i1h.a);
        t64Var.a(hjh.class, hwg.a);
        t64Var.a(ejh.class, dwg.a);
        t64Var.a(elh.class, kyg.a);
        t64Var.a(nxh.class, pah.a);
        t64Var.a(djh.class, xvg.a);
        t64Var.a(vih.class, rvg.a);
        t64Var.a(nqh.class, e3h.a);
        t64Var.a(t1i.class, sxg.a);
        t64Var.a(lkh.class, eyg.a);
        t64Var.a(fkh.class, mxg.a);
        t64Var.a(oqh.class, m3h.a);
        t64Var.a(axh.class, aah.a);
        t64Var.a(bxh.class, fah.a);
        t64Var.a(vwh.class, t9h.a);
        t64Var.a(mph.class, k2h.a);
        t64Var.a(p1i.class, vrg.a);
        t64Var.a(uph.class, p2h.a);
        t64Var.a(wqh.class, r3h.a);
        t64Var.a(krh.class, c4h.a);
        t64Var.a(crh.class, a4h.a);
        t64Var.a(brh.class, s3h.a);
        t64Var.a(huh.class, t5h.a);
        t64Var.a(iuh.class, y5h.a);
        t64Var.a(wuh.class, k6h.a);
        t64Var.a(ruh.class, e6h.a);
        t64Var.a(lph.class, g2h.a);
        t64Var.a(xuh.class, p6h.a);
        t64Var.a(gvh.class, w7h.a);
        t64Var.a(lvh.class, b8h.a);
        t64Var.a(mvh.class, l8h.a);
        t64Var.a(mwh.class, h9h.a);
        t64Var.a(lwh.class, n9h.a);
        t64Var.a(cuh.class, i4h.a);
        t64Var.a(hmh.class, yzg.a);
        t64Var.a(cth.class, e5h.a);
        t64Var.a(zrh.class, x4h.a);
        t64Var.a(sth.class, k5h.a);
        t64Var.a(ixh.class, kah.a);
        t64Var.a(hzh.class, udh.a);
        t64Var.a(vfh.class, tsg.a);
        t64Var.a(ifh.class, jsg.a);
        t64Var.a(on2.class, fsg.a);
        t64Var.a(nfh.class, psg.a);
        t64Var.a(ggh.class, xtg.a);
        t64Var.a(agh.class, rtg.a);
        t64Var.a(mgh.class, bug.a);
        t64Var.a(xgh.class, jug.a);
        t64Var.a(chh.class, oug.a);
        t64Var.a(ghh.class, sug.a);
        t64Var.a(qhh.class, yug.a);
        t64Var.a(jkg.class, drg.a);
        t64Var.a(vkg.class, lrg.a);
        t64Var.a(okg.class, jrg.a);
        t64Var.a(olh.class, mzg.a);
        t64Var.a(mjh.class, owg.a);
        t64Var.a(hgg.class, flg.a);
        t64Var.a(zfg.class, klg.a);
        t64Var.a(tjh.class, zwg.a);
        t64Var.a(sgg.class, plg.a);
        t64Var.a(ngg.class, ulg.a);
        t64Var.a(iig.class, yng.a);
        t64Var.a(cig.class, eog.a);
        t64Var.a(bhg.class, ylg.a);
        t64Var.a(wgg.class, emg.a);
        t64Var.a(rig.class, iog.a);
        t64Var.a(lig.class, nog.a);
        t64Var.a(yig.class, wog.a);
        t64Var.a(wig.class, apg.a);
        t64Var.a(gkg.class, rqg.a);
        t64Var.a(dkg.class, xqg.a);
        t64Var.a(jjg.class, gpg.a);
        t64Var.a(djg.class, opg.a);
        t64Var.a(qjg.class, wpg.a);
        t64Var.a(njg.class, cqg.a);
        t64Var.a(u0i.class, ibh.a);
        t64Var.a(pzh.class, swg.a);
        t64Var.a(g0i.class, b2h.a);
        t64Var.a(c0i.class, w1h.a);
        t64Var.a(tzh.class, xxg.a);
        t64Var.a(p0i.class, abh.a);
        t64Var.a(h0i.class, uah.a);
        t64Var.a(v0i.class, nbh.a);
        t64Var.a(uzh.class, oyg.a);
        t64Var.a(g1i.class, deh.a);
        t64Var.a(f1i.class, jeh.a);
        t64Var.a(b1i.class, ceh.a);
        t64Var.a(oxh.class, fch.a);
        t64Var.a(jlh.class, vyg.a);
        t64Var.a(pmh.class, f0h.a);
        t64Var.a(yeh.class, asg.a);
        t64Var.a(qkh.class, jyg.a);
        t64Var.a(tlh.class, szg.a);
        t64Var.a(zjh.class, fxg.a);
        t64Var.a(fph.class, r1h.a);
        t64Var.a(woh.class, n1h.a);
        t64Var.a(tfg.class, clg.a);
        t64Var.a(wyh.class, edh.a);
        t64Var.a(gzh.class, qdh.a);
        t64Var.a(dzh.class, jdh.a);
        t64Var.a(seh.class, prg.a);
        t64Var.a(pih.class, kvg.a);
        t64Var.a(iih.class, evg.a);
        t64Var.a(rhh.class, dvg.a);
        t64Var.a(zph.class, t2h.a);
        t64Var.a(iqh.class, a3h.a);
        t64Var.a(aqh.class, z2h.a);
        t64Var.a(yhg.class, lng.a);
        t64Var.a(thg.class, rng.a);
        t64Var.a(vvh.class, m8h.a);
        t64Var.a(gwh.class, b9h.a);
        t64Var.a(zvh.class, q8h.a);
        t64Var.a(awh.class, a9h.a);
        t64Var.a(zjg.class, iqg.a);
        t64Var.a(ujg.class, oqg.a);
        t64Var.a(jyh.class, sch.a);
        t64Var.a(fyh.class, mch.a);
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z0() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final Object zza() {
        zl6 zl6Var = gni.n;
        zl6 zl6Var2 = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        ryh.h(ze1Var);
        ryh.e("Must be called from the main thread.");
        return ze1Var.e.a;
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void Z() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void v1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void I(n55 n55Var) {
    }

    @Override
    public final void I0(CharSequence charSequence) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q0(int i) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(boolean z) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f0(int i) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void i(float f2) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(n55 n55Var, long j) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void v(float f2, int i) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void E0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void o0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f2, float f3) {
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f2, float f3) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void i1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
