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
public final class q7i implements ps2, y33, xh9, dye, v1h, k55, yz1, j55, eka, r50, yb4, IMapsProvider, c4f, hd2, oef {
    public static q7i b;
    public final byte a;
    public static final q7i c = new q7i((byte) 1);
    public static final q7i d = new q7i((byte) 2);
    public static final q7i e = new q7i((byte) 3);
    public static final q7i f = new q7i((byte) 4);
    public static final q7i h = new q7i((byte) 5);
    public static final q7i n = new q7i((byte) 6);
    public static final q7i r = new q7i((byte) 7);
    public static final q7i s = new q7i((byte) 8);
    public static final q7i w = new q7i((byte) 9);
    public static final q7i x = new q7i((byte) 10);
    public static final q7i y = new q7i((byte) 11);
    public static final q7i H = new q7i((byte) 12);
    public static final q7i I = new q7i((byte) 13);

    public q7i(byte b2) {
        this.a = b2;
    }

    public static bz2 C1(Editable editable, int i) {
        Object[] objArr = (bz2[]) editable.getSpans(0, editable.length(), bz2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    bz2 bz2Var = objArr[i2];
                    if (bz2Var.a == i) {
                        return bz2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean F1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = az2.a("data-document-id", attributes);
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
                editable.setSpan(new bz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object C1 = C1(editable, 0);
            if (C1 != null) {
                int spanStart2 = editable.getSpanStart(C1);
                editable.removeSpan(C1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(C1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = az2.a("language", attributes);
                if (a2 == null) {
                    a2 = az2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = az2.a("lng", attributes);
                }
                editable.setSpan(new bz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object C12 = C1(editable, 1);
            if (C12 != null) {
                int spanStart3 = editable.getSpanStart(C12);
                editable.removeSpan(C12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(C12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = az2.a("class", attributes);
                    if (az2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new bz2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                bz2[] bz2VarArr = (bz2[]) editable.getSpans(0, editable.length(), bz2.class);
                for (int length2 = bz2VarArr.length - 1; length2 >= 0; length2--) {
                    bz2 bz2Var = bz2VarArr[length2];
                    if (editable.getSpanFlags(bz2Var) == 17 && ((b2 = bz2Var.a) == 2 || b2 == 3)) {
                        obj = bz2Var;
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
                    editable.setSpan(new bz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object C13 = C1(editable, 3);
                if (C13 != null) {
                    int spanStart5 = editable.getSpanStart(C13);
                    editable.removeSpan(C13);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(C13, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static synchronized void H1() {
        synchronized (q7i.class) {
            if (b == null) {
                b = new q7i((byte) 0);
            }
        }
    }

    public static nja w1(q7i q7iVar) {
        return new nja(System.currentTimeMillis() + 3600000, new i50(8), new l20(true, false, false), 10.0d, 1.2d, 60);
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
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
    public final boolean I0() {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final kef L0(Class cls, z33 z33Var) {
        z33Var.getClass();
        return new w1a();
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final nja M0(q7i q7iVar, JSONObject jSONObject) {
        return w1(q7iVar);
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final axe X0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    @Override
    public final void Z0(f7a f7aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        el6 el6Var = ghg.H;
        g9g g9gVar = (g9g) ((lji) obj).k();
        g9gVar.W(g9gVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b0() {
        return false;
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
                        ji6.l(emb.j(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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
                ji6.l("Illegal use of DownsampleAudioResampler");
                return;
            default:
                if (i <= i2) {
                    if (i3 != 1 && i3 != 2) {
                        ji6.l(emb.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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
                ji6.l("Illegal use of UpsampleAudioResampler");
                return;
        }
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final cic g() {
        return null;
    }

    @Override
    public final int g0() {
        return 0;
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
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    @Override
    public final void initializeMaps(Context context) {
        synchronized (or6.class) {
            or6.a(context);
        }
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final TL_stories.StoryItem j0() {
        return null;
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final boolean l0(long j) {
        return false;
    }

    @Override
    public final jq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = openRawResource.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    rnh.a(openRawResource);
                    rnh.a(byteArrayOutputStream);
                    fr6 fr6Var = new fr6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    ?? obj = new Object();
                    obj.a = fr6Var;
                    return obj;
                }
            }
        } catch (IOException e2) {
            String obj2 = e2.toString();
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + obj2);
        }
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final void n0() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final fq5 newCameraUpdateLatLng(nq5 nq5Var) {
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        try {
            qdg qdgVar = utg.a;
            dvh.i(qdgVar, "CameraUpdateFactory is not initialized");
            Parcel R = qdgVar.R();
            yig.b(R, latLng);
            Parcel Q = qdgVar.Q(R, 8);
            nr5 T = oz7.T(Q.readStrongBinder());
            Q.recycle();
            return new g85(new u6g(T));
        } catch (RemoteException e2) {
            i1g.i(e2);
            return null;
        }
    }

    @Override
    public final fq5 newCameraUpdateLatLngBounds(hq5 hq5Var, int i) {
        LatLngBounds latLngBounds = ((h85) hq5Var).a;
        try {
            qdg qdgVar = utg.a;
            dvh.i(qdgVar, "CameraUpdateFactory is not initialized");
            Parcel R = qdgVar.R();
            yig.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = qdgVar.Q(R, 10);
            nr5 T = oz7.T(Q.readStrongBinder());
            Q.recycle();
            return new g85(new u6g(T));
        } catch (RemoteException e2) {
            i1g.i(e2);
            return null;
        }
    }

    @Override
    public final fq5 newCameraUpdateLatLngZoom(nq5 nq5Var, float f2) {
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        try {
            qdg qdgVar = utg.a;
            dvh.i(qdgVar, "CameraUpdateFactory is not initialized");
            Parcel R = qdgVar.R();
            yig.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = qdgVar.Q(R, 9);
            nr5 T = oz7.T(Q.readStrongBinder());
            Q.recycle();
            return new g85(new u6g(T));
        } catch (RemoteException e2) {
            i1g.i(e2);
            return null;
        }
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final gq5 onCreateCircleOptions() {
        yd3 yd3Var = new yd3((byte) 13);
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
        yd3Var.b = obj;
        return yd3Var;
    }

    @Override
    public final iq5 onCreateLatLngBoundsBuilder() {
        ae3 ae3Var = new ae3((byte) 11, false);
        n66 n66Var = new n66((byte) 0);
        n66Var.b = Double.POSITIVE_INFINITY;
        n66Var.c = Double.NEGATIVE_INFINITY;
        n66Var.d = Double.NaN;
        n66Var.e = Double.NaN;
        ae3Var.b = n66Var;
        return ae3Var;
    }

    @Override
    public final kq5 onCreateMapView(Context context) {
        un2 un2Var = new un2((byte) 8, false);
        un2Var.b = new u6a(un2Var, context);
        return un2Var;
    }

    @Override
    public final lq5 onCreateMarkerOptions() {
        bf3 bf3Var = new bf3((byte) 11, false);
        ?? obj = new Object();
        obj.e = 0.5f;
        obj.f = 1.0f;
        obj.n = true;
        obj.r = false;
        obj.s = 0.0f;
        obj.w = 0.5f;
        obj.x = 0.0f;
        obj.y = 1.0f;
        bf3Var.b = obj;
        return bf3Var;
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final o6d q() {
        return null;
    }

    @Override
    public final kef q1(ek2 ek2Var, z33 z33Var) {
        return emb.a(this, ek2Var, z33Var);
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                Object i = un2Var.i(new z89(ha6.class, Executor.class));
                i.getClass();
                return new v84((Executor) i);
            default:
                return new ovg((ym7) un2Var.b(ym7.class));
        }
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void v1(s64 s64Var) {
        s64Var.a(ikh.class, qwg.a);
        s64Var.a(cvh.class, e9h.a);
        s64Var.a(jkh.class, uwg.a);
        s64Var.a(blh.class, fxg.a);
        s64Var.a(pkh.class, exg.a);
        s64Var.a(xkh.class, oxg.a);
        s64Var.a(nfh.class, msg.a);
        s64Var.a(kfh.class, isg.a);
        s64Var.a(khh.class, pug.a);
        s64Var.a(tth.class, v6h.a);
        s64Var.a(jfh.class, csg.a);
        s64Var.a(bfh.class, wrg.a);
        s64Var.a(tmh.class, kzg.a);
        s64Var.a(jlb.class, xtg.a);
        s64Var.a(rgh.class, jug.a);
        s64Var.a(lgh.class, rtg.a);
        s64Var.a(umh.class, szg.a);
        s64Var.a(gth.class, g6h.a);
        s64Var.a(hth.class, l6h.a);
        s64Var.a(bth.class, z5h.a);
        s64Var.a(slh.class, qyg.a);
        s64Var.a(wxh.class, bog.a);
        s64Var.a(amh.class, vyg.a);
        s64Var.a(cnh.class, xzg.a);
        s64Var.a(qnh.class, i0h.a);
        s64Var.a(inh.class, g0h.a);
        s64Var.a(hnh.class, yzg.a);
        s64Var.a(nqh.class, z1h.a);
        s64Var.a(oqh.class, e2h.a);
        s64Var.a(crh.class, q2h.a);
        s64Var.a(xqh.class, k2h.a);
        s64Var.a(rlh.class, myg.a);
        s64Var.a(drh.class, v2h.a);
        s64Var.a(pr6.class, c4h.a);
        s64Var.a(rrh.class, h4h.a);
        s64Var.a(srh.class, r4h.a);
        s64Var.a(ssh.class, n5h.a);
        s64Var.a(rsh.class, t5h.a);
        s64Var.a(iqh.class, o0h.a);
        s64Var.a(nih.class, ewg.a);
        s64Var.a(iph.class, k1h.a);
        s64Var.a(foh.class, d1h.a);
        s64Var.a(yph.class, q1h.a);
        s64Var.a(oth.class, q6h.a);
        s64Var.a(ovh.class, aah.a);
        s64Var.a(bch.class, zog.a);
        s64Var.a(nn2.class, pog.a);
        s64Var.a(jbh.class, mog.a);
        s64Var.a(tbh.class, vog.a);
        s64Var.a(mch.class, cqg.a);
        s64Var.a(gch.class, wpg.a);
        s64Var.a(sch.class, gqg.a);
        s64Var.a(ddh.class, oqg.a);
        s64Var.a(idh.class, tqg.a);
        s64Var.a(mdh.class, xqg.a);
        s64Var.a(wdh.class, drg.a);
        s64Var.a(pgg.class, jng.a);
        s64Var.a(bhg.class, rng.a);
        s64Var.a(ugg.class, png.a);
        s64Var.a(uhh.class, svg.a);
        s64Var.a(sfh.class, tsg.a);
        s64Var.a(ncg.class, lhg.a);
        s64Var.a(fcg.class, qhg.a);
        s64Var.a(zfh.class, etg.a);
        s64Var.a(ycg.class, vhg.a);
        s64Var.a(tcg.class, aig.a);
        s64Var.a(oeg.class, ekg.a);
        s64Var.a(ieg.class, kkg.a);
        s64Var.a(hdg.class, eig.a);
        s64Var.a(cdg.class, kig.a);
        s64Var.a(xeg.class, okg.a);
        s64Var.a(reg.class, tkg.a);
        s64Var.a(efg.class, clg.a);
        s64Var.a(cfg.class, glg.a);
        s64Var.a(mgg.class, xmg.a);
        s64Var.a(jgg.class, dng.a);
        s64Var.a(pfg.class, mlg.a);
        s64Var.a(jfg.class, ulg.a);
        s64Var.a(wfg.class, cmg.a);
        s64Var.a(tfg.class, img.a);
        s64Var.a(bxh.class, o7h.a);
        s64Var.a(wvh.class, xsg.a);
        s64Var.a(nwh.class, hyg.a);
        s64Var.a(jwh.class, cyg.a);
        s64Var.a(awh.class, cug.a);
        s64Var.a(wwh.class, g7h.a);
        s64Var.a(owh.class, a7h.a);
        s64Var.a(cxh.class, t7h.a);
        s64Var.a(bwh.class, tug.a);
        s64Var.a(nxh.class, jah.a);
        s64Var.a(mxh.class, pah.a);
        s64Var.a(ixh.class, iah.a);
        s64Var.a(uth.class, l8h.a);
        s64Var.a(phh.class, avg.a);
        s64Var.a(vih.class, lwg.a);
        s64Var.a(ebh.class, gog.a);
        s64Var.a(wgh.class, oug.a);
        s64Var.a(zhh.class, yvg.a);
        s64Var.a(fgh.class, ktg.a);
        s64Var.a(llh.class, xxg.a);
        s64Var.a(clh.class, txg.a);
        s64Var.a(zbg.class, ihg.a);
        s64Var.a(dvh.class, k9h.a);
        s64Var.a(nvh.class, w9h.a);
        s64Var.a(kvh.class, p9h.a);
        s64Var.a(yah.class, vng.a);
        s64Var.a(veh.class, prg.a);
        s64Var.a(oeh.class, jrg.a);
        s64Var.a(xdh.class, irg.a);
        s64Var.a(fmh.class, zyg.a);
        s64Var.a(omh.class, gzg.a);
        s64Var.a(gmh.class, fzg.a);
        s64Var.a(eeg.class, rjg.a);
        s64Var.a(zdg.class, xjg.a);
        s64Var.a(bsh.class, s4h.a);
        s64Var.a(msh.class, h5h.a);
        s64Var.a(fsh.class, w4h.a);
        s64Var.a(gsh.class, g5h.a);
        s64Var.a(fgg.class, omg.a);
        s64Var.a(agg.class, umg.a);
        s64Var.a(puh.class, y8h.a);
        s64Var.a(luh.class, s8h.a);
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final Object zza() {
        el6 el6Var = mji.n;
        el6 el6Var2 = ye1.l;
        dvh.e("Must be called from the main thread.");
        ye1 ye1Var = ye1.n;
        dvh.h(ye1Var);
        dvh.e("Must be called from the main thread.");
        return ye1Var.e.a;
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
    public final void E0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void N0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void W() {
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
    public final void l1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void u1() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void z0() {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void F0(CharSequence charSequence) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void I(m55 m55Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O0(int i) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void R0(boolean z) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void a0(int i) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void i(float f2) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void y(boolean z) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void i1(m55 m55Var, long j) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void v(float f2, int i) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    @Override
    public final void D0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void b2(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void p0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f2, float f3) {
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void h1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
