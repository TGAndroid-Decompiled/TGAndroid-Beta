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
public final class cif implements et2, OnFailureListener, idc, g97, h31, i6a, r40, eb4, bt6, sd2, ped, c69, z68, zl2 {
    public static cif b;
    public final byte a;
    public static final cif c = new cif((byte) 1);
    public static final cif d = new cif((byte) 2);
    public static final cif e = new cif((byte) 3);
    public static final cif f = new cif((byte) 4);
    public static final cif h = new cif((byte) 5);
    public static final cif n = new cif((byte) 6);
    public static final cif r = new cif((byte) 7);
    public static final cif s = new cif((byte) 8);
    public static final cif w = new cif((byte) 9);
    public static final cif x = new cif((byte) 10);
    public static final cif y = new cif((byte) 11);
    public static final cif E = new cif((byte) 12);

    public cif(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, yu5 yu5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                gcb gcbVar = null;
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
                                    throw y68.c("The HOST string is present but empty");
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
                        gcbVar = new gcb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (gcbVar != null) {
                            yu5Var.c(new fcb(str, str2, gcbVar));
                            z = true;
                        } else {
                            throw y68.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw y68.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw y68.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw y68.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void H3(JsonReader jsonReader, yu5 yu5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    yu5Var.c(nextString);
                } else {
                    throw y68.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw y68.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void M3() {
        synchronized (cif.class) {
            if (b == null) {
                b = new cif((byte) 0);
            }
        }
    }

    public static byte[] l3(bv5 bv5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bv5Var.size());
        Iterator<E> it = bv5Var.iterator();
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            Bundle a = h73Var.a();
            Bitmap bitmap = h73Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                o7f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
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

    public static ch6 u3(bh6 bh6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (iOException instanceof zo5) {
            int i = ((zo5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!bh6Var.e) {
                    if (bh6Var.a(1)) {
                        return new ch6(1, 300000L);
                    }
                    if (bh6Var.a(2)) {
                        return new ch6(2, 60000L);
                    }
                    return null;
                } else if (bh6Var.a(2)) {
                    return new ch6(2, 60000L);
                } else {
                    if (bh6Var.a(1)) {
                        return new ch6(1, 300000L);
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
            if (!(th instanceof y68) && !(th instanceof FileNotFoundException) && !(th instanceof wo5) && !(th instanceof lh6)) {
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
    public final boolean A1(db7 db7Var) {
        byte b2 = this.a;
        return ds1.a(db7Var);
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
    public final kwb B2() {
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
    public final void E1(ab7 ab7Var) {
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
                Object l = mo2Var.l(new p99(ea6.class, Executor.class));
                l.getClass();
                return new o84((Executor) l);
            default:
                ArrayList arrayList = new ArrayList(mo2Var.H(qjd.class));
                n7f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, v07.e);
                return new zle((Context) mo2Var.a(Context.class), (qjd) arrayList.get(0));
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
    public final boolean I(n87 n87Var) {
        return false;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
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
    public final an8 Y1() {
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
    public final void b0(db7 db7Var) {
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
    public final void c2(yd2 yd2Var, kc8 kc8Var) {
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
        n64Var.a(z1f.class, ece.a);
        n64Var.a(jcf.class, mqe.a);
        n64Var.a(h2f.class, ice.a);
        n64Var.a(l3f.class, rce.a);
        n64Var.a(w2f.class, nce.a);
        n64Var.a(e3f.class, yce.a);
        n64Var.a(axe.class, d7e.a);
        n64Var.a(wwe.class, x6e.a);
        n64Var.a(a0f.class, xae.a);
        n64Var.a(gbf.class, roe.a);
        n64Var.a(qwe.class, q6e.a);
        n64Var.a(kwe.class, m6e.a);
        n64Var.a(a5f.class, rfe.a);
        n64Var.a(zef.class, q9e.a);
        n64Var.a(mze.class, iae.a);
        n64Var.a(wye.class, k9e.a);
        n64Var.a(g5f.class, wfe.a);
        n64Var.a(vaf.class, coe.a);
        n64Var.a(yaf.class, ioe.a);
        n64Var.a(qaf.class, xne.a);
        n64Var.a(c4f.class, aee.a);
        n64Var.a(vef.class, m2e.a);
        n64Var.a(i4f.class, gee.a);
        n64Var.a(q6f.class, oie.a);
        n64Var.a(e7f.class, fje.a);
        n64Var.a(b7f.class, zie.a);
        n64Var.a(v6f.class, sie.a);
        n64Var.a(a9f.class, gle.a);
        n64Var.a(e9f.class, lle.a);
        n64Var.a(l9f.class, lme.a);
        n64Var.a(i9f.class, eme.a);
        n64Var.a(w3f.class, tde.a);
        n64Var.a(q9f.class, rme.a);
        n64Var.a(v9f.class, xme.a);
        n64Var.a(z9f.class, dne.a);
        n64Var.a(caf.class, ine.a);
        n64Var.a(maf.class, pne.a);
        n64Var.a(iaf.class, tne.a);
        n64Var.a(x8f.class, ike.a);
        n64Var.a(g1f.class, ube.a);
        n64Var.a(q8f.class, ske.a);
        n64Var.a(k8f.class, nke.a);
        n64Var.a(r8f.class, yke.a);
        n64Var.a(cbf.class, moe.a);
        n64Var.a(ddf.class, ise.a);
        n64Var.a(lue.class, h4e.a);
        n64Var.a(zte.class, u3e.a);
        n64Var.a(tte.class, o3e.a);
        n64Var.a(fue.class, z3e.a);
        n64Var.a(uue.class, q4e.a);
        n64Var.a(que.class, m4e.a);
        n64Var.a(yue.class, t4e.a);
        n64Var.a(eve.class, w4e.a);
        n64Var.a(jve.class, c5e.a);
        n64Var.a(ove.class, i5e.a);
        n64Var.a(tve.class, p5e.a);
        n64Var.a(hud.class, t1e.a);
        n64Var.a(tud.class, c2e.a);
        n64Var.a(mud.class, w1e.a);
        n64Var.a(w0f.class, lbe.a);
        n64Var.a(exe.class, k7e.a);
        n64Var.a(xod.class, cvd.a);
        n64Var.a(uod.class, hvd.a);
        n64Var.a(nye.class, l8e.a);
        n64Var.a(ppd.class, lvd.a);
        n64Var.a(fpd.class, qvd.a);
        n64Var.a(xqd.class, uxd.a);
        n64Var.a(sqd.class, ayd.a);
        n64Var.a(dqd.class, uvd.a);
        n64Var.a(vpd.class, awd.a);
        n64Var.a(qsd.class, dzd.a);
        n64Var.a(ksd.class, lzd.a);
        n64Var.a(itd.class, f0e.a);
        n64Var.a(ctd.class, l0e.a);
        n64Var.a(eud.class, i1e.a);
        n64Var.a(bud.class, m1e.a);
        n64Var.a(ptd.class, o0e.a);
        n64Var.a(mtd.class, u0e.a);
        n64Var.a(xtd.class, a1e.a);
        n64Var.a(std.class, d1e.a);
        n64Var.a(eef.class, ipe.a);
        n64Var.a(gdf.class, q7e.a);
        n64Var.a(vdf.class, qde.a);
        n64Var.a(rdf.class, kde.a);
        n64Var.a(kdf.class, w9e.a);
        n64Var.a(aef.class, cpe.a);
        n64Var.a(xdf.class, xoe.a);
        n64Var.a(hef.class, npe.a);
        n64Var.a(odf.class, cbe.a);
        n64Var.a(sef.class, vse.a);
        n64Var.a(qef.class, zse.a);
        n64Var.a(kef.class, pse.a);
        n64Var.a(kbf.class, vpe.a);
        n64Var.a(r0f.class, gbe.a);
        n64Var.a(k1f.class, zbe.a);
        n64Var.a(mte.class, r2e.a);
        n64Var.a(qze.class, mae.a);
        n64Var.a(c1f.class, pbe.a);
        n64Var.a(rye.class, s8e.a);
        n64Var.a(wxe.class, y7e.a);
        n64Var.a(dye.class, c8e.a);
        n64Var.a(txe.class, v7e.a);
        n64Var.a(jye.class, h8e.a);
        n64Var.a(s3f.class, fde.a);
        n64Var.a(m3f.class, cde.a);
        n64Var.a(qod.class, zud.a);
        n64Var.a(ucf.class, gre.a);
        n64Var.a(adf.class, rre.a);
        n64Var.a(xcf.class, lre.a);
        n64Var.a(hte.class, g2e.a);
        n64Var.a(hwe.class, f6e.a);
        n64Var.a(cwe.class, b6e.a);
        n64Var.a(yve.class, v5e.a);
        n64Var.a(k4f.class, vee.a);
        n64Var.a(w4f.class, ife.a);
        n64Var.a(q4f.class, cfe.a);
        n64Var.a(oqd.class, hxd.a);
        n64Var.a(jqd.class, nxd.a);
        n64Var.a(m5f.class, cge.a);
        n64Var.a(a6f.class, uhe.a);
        n64Var.a(q5f.class, ige.a);
        n64Var.a(v5f.class, nge.a);
        n64Var.a(vrd.class, fyd.a);
        n64Var.a(qrd.class, kyd.a);
        n64Var.a(ubf.class, gqe.a);
        n64Var.a(pbf.class, aqe.a);
        n64Var.a(pcf.class, sqe.a);
        n64Var.a(scf.class, cre.a);
        n64Var.a(i7f.class, lje.a);
        n64Var.a(f8f.class, dke.a);
        n64Var.a(o7f.class, rje.a);
        n64Var.a(b8f.class, yje.a);
        n64Var.a(xsd.class, tzd.a);
        n64Var.a(vsd.class, zzd.a);
        n64Var.a(uze.class, rae.a);
        n64Var.a(bze.class, dae.a);
        n64Var.a(c6f.class, zhe.a);
        n64Var.a(m6f.class, kie.a);
        n64Var.a(g6f.class, die.a);
        n64Var.a(hsd.class, tyd.a);
        n64Var.a(zrd.class, xyd.a);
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
    public final boolean f2(db7 db7Var) {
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
            hashMap.put(pv8.a, new vb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(pv8.c, new vb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(e3a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(pv8.b, new vb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= pv8.values().length) {
                            return new ub0(obj, hashMap);
                        }
                        vrb.b("Not all priorities have been configured");
                        return null;
                    }
                    bbd.f("Null flags");
                    return null;
                }
                bbd.f("Null flags");
                return null;
            }
            bbd.f("Null flags");
            return null;
        }
        bbd.f("Null flags");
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
                vrb.a();
                return null;
            }
            ji6.i(kg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ji6.j("Found empty contents");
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
        pza pzaVar = new pza((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        pzaVar.m.a(0.8f);
        pzaVar.m.b(400.0f);
        pzaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        pzaVar.b(new f31(p62Var, i31Var, (byte) 1));
        pzaVar.h();
        s21Var.run();
    }

    @Override
    public final void l0(db7 db7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final hcc m0(int i, int i2) {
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
        pza pzaVar = new pza(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        pzaVar.m.a(0.8f);
        pzaVar.m.b(400.0f);
        pzaVar.a(new qx0(t21Var, (byte) 2));
        pzaVar.b(new f31(dxVar, i31Var, (byte) 0));
        pzaVar.h();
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
        s33 s33Var = hn7.e;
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
                ?? tu5Var = new tu5(4);
                ?? tu5Var2 = new tu5(4);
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
                        H3(jsonReader, tu5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        G3(jsonReader, tu5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                li9 f2 = tu5Var.f();
                if (!f2.isEmpty()) {
                    hcb hcbVar = new hcb(i, j, uri2, f2, tu5Var2.f());
                    jsonReader.close();
                    return hcbVar;
                }
                throw y68.c("PATHWAY-PRIORITY field is missing");
            }
            throw y68.c("Steering manifest JSON should be an object at root");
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
    public final void w0(a8a a8aVar) {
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
    public final boolean y2(yd2 yd2Var, db7 db7Var) {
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

    public cif(byte b2) {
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

    private final void A0(ab7 ab7Var) {
    }

    private final void A2(yd2 yd2Var) {
    }

    private final void B0(ab7 ab7Var) {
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

    private final void I3(db7 db7Var) {
    }

    private final void J0(yd2 yd2Var) {
    }

    private final void J3(db7 db7Var) {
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

    private final void d3(db7 db7Var) {
    }

    private final void e3(db7 db7Var) {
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

    private final void h3(yd2 yd2Var, kc8 kc8Var) {
    }

    private final void i3(yd2 yd2Var, kc8 kc8Var) {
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
    public final void e(n87 n87Var, boolean z) {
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

    private final void y3(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(db7 db7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
