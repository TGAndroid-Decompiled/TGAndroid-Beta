package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class aif implements et2, OnFailureListener, gdc, e97, h31, g6a, r40, eb4, zs6, sd2, ned, a69, x68, zl2 {
    public static aif b;
    public final byte a;
    public static final aif c = new aif((byte) 1);
    public static final aif d = new aif((byte) 2);
    public static final aif e = new aif((byte) 3);
    public static final aif f = new aif((byte) 4);
    public static final aif h = new aif((byte) 5);
    public static final aif n = new aif((byte) 6);
    public static final aif r = new aif((byte) 7);
    public static final aif s = new aif((byte) 8);
    public static final aif w = new aif((byte) 9);
    public static final aif x = new aif((byte) 10);
    public static final aif y = new aif((byte) 11);
    public static final aif E = new aif((byte) 12);

    public aif(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, wu5 wu5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                ecb ecbVar = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw w68.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        ecbVar = new ecb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (ecbVar != null) {
                            wu5Var.c(new dcb(str, str2, ecbVar));
                            z = true;
                        } else {
                            throw w68.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw w68.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw w68.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw w68.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void H3(JsonReader jsonReader, wu5 wu5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    wu5Var.c(nextString);
                } else {
                    throw w68.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw w68.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void M3() {
        synchronized (aif.class) {
            if (b == null) {
                b = new aif((byte) 0);
            }
        }
    }

    public static byte[] l3(zu5 zu5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zu5Var.size());
        Iterator<E> it = zu5Var.iterator();
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            Bundle a = h73Var.a();
            Bitmap bitmap = h73Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                m7f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(h73.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static ah6 u3(zg6 zg6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (iOException instanceof xo5) {
            int i = ((xo5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!zg6Var.e) {
                    if (zg6Var.a(1)) {
                        return new ah6(1, 300000L);
                    }
                    if (zg6Var.a(2)) {
                        return new ah6(2, 60000L);
                    }
                    return null;
                } else if (zg6Var.a(2)) {
                    return new ah6(2, 60000L);
                } else {
                    if (zg6Var.a(1)) {
                        return new ah6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(qd qdVar) {
        for (Throwable th = (IOException) qdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof w68) && !(th instanceof FileNotFoundException) && !(th instanceof uo5) && !(th instanceof jh6)) {
                if ((th instanceof fa3) && ((fa3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((qdVar.b - 1) * 1000, 5000);
    }

    public static short x3(short s2, short s3) {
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
    public final boolean A1(bb7 bb7Var) {
        byte b2 = this.a;
        return ds1.a(bb7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final iwb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void C() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void D0() {
        byte b2 = this.a;
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(ya7 ya7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new n99(ca6.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            default:
                ArrayList arrayList = new ArrayList(mo2Var.H(ojd.class));
                l7f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, t07.e);
                return new xle((Context) mo2Var.a(Context.class), (ojd) arrayList.get(0));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I(l87 l87Var) {
        return false;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(x3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final ym8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b0(bb7 bb7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void c2(yd2 yd2Var, ic8 ic8Var) {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        throw new NoSuchElementException();
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    public final void f(n64 n64Var) {
        n64Var.a(x1f.class, cce.a);
        n64Var.a(hcf.class, kqe.a);
        n64Var.a(f2f.class, gce.a);
        n64Var.a(j3f.class, pce.a);
        n64Var.a(u2f.class, lce.a);
        n64Var.a(c3f.class, wce.a);
        n64Var.a(ywe.class, b7e.a);
        n64Var.a(uwe.class, v6e.a);
        n64Var.a(yze.class, vae.a);
        n64Var.a(ebf.class, poe.a);
        n64Var.a(owe.class, o6e.a);
        n64Var.a(iwe.class, k6e.a);
        n64Var.a(y4f.class, pfe.a);
        n64Var.a(xef.class, o9e.a);
        n64Var.a(kze.class, gae.a);
        n64Var.a(uye.class, i9e.a);
        n64Var.a(e5f.class, ufe.a);
        n64Var.a(taf.class, aoe.a);
        n64Var.a(waf.class, goe.a);
        n64Var.a(oaf.class, vne.a);
        n64Var.a(a4f.class, yde.a);
        n64Var.a(tef.class, k2e.a);
        n64Var.a(g4f.class, eee.a);
        n64Var.a(o6f.class, mie.a);
        n64Var.a(c7f.class, dje.a);
        n64Var.a(z6f.class, xie.a);
        n64Var.a(t6f.class, qie.a);
        n64Var.a(y8f.class, ele.a);
        n64Var.a(c9f.class, jle.a);
        n64Var.a(j9f.class, jme.a);
        n64Var.a(g9f.class, cme.a);
        n64Var.a(u3f.class, rde.a);
        n64Var.a(o9f.class, pme.a);
        n64Var.a(t9f.class, vme.a);
        n64Var.a(x9f.class, bne.a);
        n64Var.a(aaf.class, gne.a);
        n64Var.a(kaf.class, nne.a);
        n64Var.a(gaf.class, rne.a);
        n64Var.a(v8f.class, gke.a);
        n64Var.a(e1f.class, sbe.a);
        n64Var.a(o8f.class, qke.a);
        n64Var.a(i8f.class, lke.a);
        n64Var.a(p8f.class, wke.a);
        n64Var.a(abf.class, koe.a);
        n64Var.a(bdf.class, gse.a);
        n64Var.a(jue.class, f4e.a);
        n64Var.a(xte.class, s3e.a);
        n64Var.a(rte.class, m3e.a);
        n64Var.a(due.class, x3e.a);
        n64Var.a(sue.class, o4e.a);
        n64Var.a(oue.class, k4e.a);
        n64Var.a(wue.class, r4e.a);
        n64Var.a(cve.class, u4e.a);
        n64Var.a(hve.class, a5e.a);
        n64Var.a(mve.class, g5e.a);
        n64Var.a(rve.class, n5e.a);
        n64Var.a(fud.class, r1e.a);
        n64Var.a(rud.class, a2e.a);
        n64Var.a(kud.class, u1e.a);
        n64Var.a(u0f.class, jbe.a);
        n64Var.a(cxe.class, i7e.a);
        n64Var.a(vod.class, avd.a);
        n64Var.a(sod.class, fvd.a);
        n64Var.a(lye.class, j8e.a);
        n64Var.a(npd.class, jvd.a);
        n64Var.a(dpd.class, ovd.a);
        n64Var.a(vqd.class, sxd.a);
        n64Var.a(qqd.class, yxd.a);
        n64Var.a(bqd.class, svd.a);
        n64Var.a(tpd.class, yvd.a);
        n64Var.a(osd.class, bzd.a);
        n64Var.a(isd.class, jzd.a);
        n64Var.a(gtd.class, d0e.a);
        n64Var.a(atd.class, j0e.a);
        n64Var.a(cud.class, g1e.a);
        n64Var.a(ztd.class, k1e.a);
        n64Var.a(ntd.class, m0e.a);
        n64Var.a(ktd.class, s0e.a);
        n64Var.a(vtd.class, y0e.a);
        n64Var.a(qtd.class, b1e.a);
        n64Var.a(cef.class, gpe.a);
        n64Var.a(edf.class, o7e.a);
        n64Var.a(tdf.class, ode.a);
        n64Var.a(pdf.class, ide.a);
        n64Var.a(idf.class, u9e.a);
        n64Var.a(ydf.class, ape.a);
        n64Var.a(vdf.class, voe.a);
        n64Var.a(fef.class, lpe.a);
        n64Var.a(mdf.class, abe.a);
        n64Var.a(qef.class, tse.a);
        n64Var.a(oef.class, xse.a);
        n64Var.a(ief.class, nse.a);
        n64Var.a(ibf.class, tpe.a);
        n64Var.a(p0f.class, ebe.a);
        n64Var.a(i1f.class, xbe.a);
        n64Var.a(kte.class, p2e.a);
        n64Var.a(oze.class, kae.a);
        n64Var.a(a1f.class, nbe.a);
        n64Var.a(pye.class, q8e.a);
        n64Var.a(uxe.class, w7e.a);
        n64Var.a(bye.class, a8e.a);
        n64Var.a(rxe.class, t7e.a);
        n64Var.a(hye.class, f8e.a);
        n64Var.a(q3f.class, dde.a);
        n64Var.a(k3f.class, ade.a);
        n64Var.a(ood.class, xud.a);
        n64Var.a(scf.class, ere.a);
        n64Var.a(ycf.class, pre.a);
        n64Var.a(vcf.class, jre.a);
        n64Var.a(fte.class, e2e.a);
        n64Var.a(fwe.class, d6e.a);
        n64Var.a(awe.class, z5e.a);
        n64Var.a(wve.class, t5e.a);
        n64Var.a(i4f.class, tee.a);
        n64Var.a(u4f.class, gfe.a);
        n64Var.a(o4f.class, afe.a);
        n64Var.a(mqd.class, fxd.a);
        n64Var.a(hqd.class, lxd.a);
        n64Var.a(k5f.class, age.a);
        n64Var.a(y5f.class, she.a);
        n64Var.a(o5f.class, gge.a);
        n64Var.a(t5f.class, lge.a);
        n64Var.a(trd.class, dyd.a);
        n64Var.a(ord.class, iyd.a);
        n64Var.a(sbf.class, eqe.a);
        n64Var.a(nbf.class, ype.a);
        n64Var.a(ncf.class, qqe.a);
        n64Var.a(qcf.class, are.a);
        n64Var.a(g7f.class, jje.a);
        n64Var.a(d8f.class, bke.a);
        n64Var.a(m7f.class, pje.a);
        n64Var.a(z7f.class, wje.a);
        n64Var.a(vsd.class, rzd.a);
        n64Var.a(tsd.class, xzd.a);
        n64Var.a(sze.class, pae.a);
        n64Var.a(zye.class, bae.a);
        n64Var.a(a6f.class, xhe.a);
        n64Var.a(k6f.class, iie.a);
        n64Var.a(e6f.class, bie.a);
        n64Var.a(fsd.class, ryd.a);
        n64Var.a(xrd.class, vyd.a);
    }

    @Override
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f2(bb7 bb7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final Object mo22get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(nv8.a, new vb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(nv8.c, new vb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(c3a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(nv8.b, new vb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= nv8.values().length) {
                            return new ub0(obj, hashMap);
                        }
                        trb.b("Not all priorities have been configured");
                        return null;
                    }
                    zad.f("Null flags");
                    return null;
                }
                zad.f("Null flags");
                return null;
            }
            zad.f("Null flags");
            return null;
        }
        zad.f("Null flags");
        return null;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        r74 r74Var;
        int i;
        if (!str.isEmpty()) {
            if (kg0Var == kg0.d) {
                j64 j64Var = j64.a;
                if (enumMap.containsKey(j64Var)) {
                    r74Var = r74.valueOf(enumMap.get(j64Var).toString());
                } else {
                    r74Var = r74.L;
                }
                j64 j64Var2 = j64.c;
                if (enumMap.containsKey(j64Var2)) {
                    i = Integer.parseInt(enumMap.get(j64Var2).toString());
                } else {
                    i = 4;
                }
                cl0 cl0Var = (cl0) l64.b(str, r74Var, enumMap).f;
                if (cl0Var != null) {
                    int i2 = cl0Var.b;
                    int i3 = cl0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    bl0 bl0Var = new bl0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (cl0Var.e(i11, i9) == 1) {
                                bl0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return bl0Var;
                }
                trb.a();
                return null;
            }
            hi6.i(kg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        hi6.j("Found empty contents");
        return null;
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        nza nzaVar = new nza((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        nzaVar.m.a(0.8f);
        nzaVar.m.b(400.0f);
        nzaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        nzaVar.b(new f31(p62Var, i31Var, (byte) 1));
        nzaVar.h();
        s21Var.run();
    }

    @Override
    public final void l0(bb7 bb7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final fcc m0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        nza nzaVar = new nza(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        nzaVar.m.a(0.8f);
        nzaVar.m.b(400.0f);
        nzaVar.a(new qx0(t21Var, (byte) 2));
        nzaVar.b(new f31(dxVar, i31Var, (byte) 0));
        nzaVar.h();
        s21Var.run();
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        s33 s33Var = fn7.e;
        if (Log.isLoggable(s33Var.a, 6)) {
            String str = s33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(ga3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? ru5Var = new ru5(4);
                ?? ru5Var2 = new ru5(4);
                jsonReader.beginObject();
                Uri uri2 = null;
                int i = 1;
                long j = -9223372036854775807L;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                        i = jsonReader.nextInt();
                    } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                        j = jsonReader.nextInt() * 1000;
                    } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                        uri2 = Uri.parse(jsonReader.nextString());
                    } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        H3(jsonReader, ru5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        G3(jsonReader, ru5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                ji9 f2 = ru5Var.f();
                if (!f2.isEmpty()) {
                    fcb fcbVar = new fcb(i, j, uri2, f2, ru5Var2.f());
                    jsonReader.close();
                    return fcbVar;
                }
                throw w68.c("PATHWAY-PRIORITY field is missing");
            }
            throw w68.c("Steering manifest JSON should be an object at root");
        } catch (Throwable th) {
            try {
                jsonReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void s2() {
        byte b2 = this.a;
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u() {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void w0(y7a y7aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y2(yd2 yd2Var, bb7 bb7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z2() {
        byte b2 = this.a;
    }

    public aif(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void B3() {
    }

    private final void C1() {
    }

    private final void E3() {
    }

    private final void F1() {
    }

    private final void F3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void K3() {
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M() {
    }

    private final void p() {
    }

    private final void v() {
    }

    @Override
    public final void finish() {
    }

    private final void A(yd2 yd2Var) {
    }

    private final void A0(ya7 ya7Var) {
    }

    private final void A2(yd2 yd2Var) {
    }

    private final void B0(ya7 ya7Var) {
    }

    private final void C2(yd2 yd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D2(yd2 yd2Var) {
    }

    private final void D3(int i) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void F(yd2 yd2Var) {
    }

    private final void H2(yd2 yd2Var) {
    }

    private final void I2(yd2 yd2Var) {
    }

    private final void I3(bb7 bb7Var) {
    }

    private final void J0(yd2 yd2Var) {
    }

    private final void J3(bb7 bb7Var) {
    }

    private final void M0(yd2 yd2Var) {
    }

    private final void O(yd2 yd2Var) {
    }

    private final void O0(yd2 yd2Var) {
    }

    private final void R2(String str) {
    }

    private final void S(yd2 yd2Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void b3(yd2 yd2Var) {
    }

    private final void c3(yd2 yd2Var) {
    }

    private final void d3(bb7 bb7Var) {
    }

    private final void e3(bb7 bb7Var) {
    }

    private final void f3(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void g3(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void i0(yd2 yd2Var) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void k3(yd2 yd2Var) {
    }

    private final void l1(yd2 yd2Var) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m1(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r2(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v2(yd2 yd2Var) {
    }

    private final void x2(yd2 yd2Var) {
    }

    private final void y(yd2 yd2Var) {
    }

    private final void z(yd2 yd2Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void w(ki3 ki3Var) {
    }

    private final void K0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void L0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void P0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void T(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T2(yd2 yd2Var, long j) {
    }

    private final void U2(yd2 yd2Var, long j) {
    }

    private final void V(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Y0(yd2 yd2Var, int i) {
    }

    private final void c1(yd2 yd2Var, int i) {
    }

    private final void g1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h3(yd2 yd2Var, ic8 ic8Var) {
    }

    private final void i3(yd2 yd2Var, ic8 ic8Var) {
    }

    private final void k(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m2(String str, String str2) {
    }

    private final void m3(yd2 yd2Var, boolean z) {
    }

    private final void n(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void n2(String str, String str2) {
    }

    private final void o3(yd2 yd2Var, boolean z) {
    }

    private final void q3(yd2 yd2Var, boolean z) {
    }

    private final void s3(yd2 yd2Var, boolean z) {
    }

    private final void v1(yd2 yd2Var, int i) {
    }

    private final void x1(yd2 yd2Var, int i) {
    }

    @Override
    public final void e(l87 l87Var, boolean z) {
    }

    private final void F2(yd2 yd2Var, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, float f2, float f3) {
    }

    private final void K1(yd2 yd2Var, float f2, float f3) {
    }

    private final void L2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void O1(yd2 yd2Var, float f2, float f3) {
    }

    private final void V0(yd2 yd2Var, int i, int i2) {
    }

    private final void W0(yd2 yd2Var, int i, int i2) {
    }

    private final void Z2(yd2 yd2Var, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, float f2, float f3) {
    }

    private final void g(yd2 yd2Var, float f2, float f3) {
    }

    private final void j(yd2 yd2Var, float f2, float f3) {
    }

    private final void n3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void o2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void q0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void t3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void R1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void r1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void u1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void T1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Z1(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void e2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void p0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y3(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(bb7 bb7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
