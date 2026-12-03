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
public final class qdf implements ks2, OnFailureListener, w8c, x67, x21, v2a, g40, ha4, gq6, gd2, dad, e29, h38, fl2 {
    public static qdf b;
    public final byte a;
    public static final qdf c = new qdf((byte) 1);
    public static final qdf d = new qdf((byte) 2);
    public static final qdf e = new qdf((byte) 3);
    public static final qdf f = new qdf((byte) 4);
    public static final qdf h = new qdf((byte) 5);
    public static final qdf n = new qdf((byte) 6);
    public static final qdf r = new qdf((byte) 7);
    public static final qdf s = new qdf((byte) 8);
    public static final qdf w = new qdf((byte) 9);
    public static final qdf x = new qdf((byte) 10);
    public static final qdf y = new qdf((byte) 11);
    public static final qdf E = new qdf((byte) 12);

    public qdf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, hs5 hs5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                b8b b8bVar = null;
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
                                    throw g38.c("The HOST string is present but empty");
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
                        b8bVar = new b8b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (b8bVar != null) {
                            hs5Var.c(new a8b(str, str2, b8bVar));
                            z = true;
                        } else {
                            throw g38.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw g38.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw g38.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw g38.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, hs5 hs5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    hs5Var.c(nextString);
                } else {
                    throw g38.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw g38.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (qdf.class) {
            if (b == null) {
                b = new qdf((byte) 0);
            }
        }
    }

    public static byte[] l3(ks5 ks5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ks5Var.size());
        Iterator<E> it = ks5Var.iterator();
        while (it.hasNext()) {
            m63 m63Var = (m63) it.next();
            Bundle a = m63Var.a();
            Bitmap bitmap = m63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                v2f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(m63.x, byteArrayOutputStream.toByteArray());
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

    public static ie6 u3(he6 he6Var, md mdVar) {
        IOException iOException = (IOException) mdVar.c;
        if (iOException instanceof jm5) {
            int i = ((jm5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!he6Var.e) {
                    if (he6Var.a(1)) {
                        return new ie6(1, 300000L);
                    }
                    if (he6Var.a(2)) {
                        return new ie6(2, 60000L);
                    }
                    return null;
                } else if (he6Var.a(2)) {
                    return new ie6(2, 60000L);
                } else {
                    if (he6Var.a(1)) {
                        return new ie6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(md mdVar) {
        for (Throwable th = (IOException) mdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof g38) && !(th instanceof FileNotFoundException) && !(th instanceof gm5) && !(th instanceof re6)) {
                if ((th instanceof k93) && ((k93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((mdVar.b - 1) * 1000, 5000);
    }

    public static short z3(short s2, short s3) {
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
    public final void A(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(pm pmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean C(e67 e67Var) {
        return false;
    }

    @Override
    public final void C0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E(md2 md2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(md2 md2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(md2 md2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ij8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(md2 md2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String M0(md2 md2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(md2 md2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(u87 u87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(u87 u87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(md2 md2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(md2 md2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object X(sn2 sn2Var) {
        switch (this.a) {
            case 1:
                Object j = sn2Var.j(new t59(k76.class, Executor.class));
                j.getClass();
                return new r74((Executor) j);
            default:
                ArrayList arrayList = new ArrayList(sn2Var.H(dfd.class));
                u2f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, ly6.e);
                return new lhe((Context) sn2Var.b(Context.class), (dfd) arrayList.get(0));
        }
    }

    @Override
    public final void X0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(md2 md2Var, float f2, float f3) {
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
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, k62 k62Var) {
        y21Var.setInOutOffset(y21Var.getMeasuredHeight());
        k62Var.accept(Float.valueOf(y21Var.getTranslationY()));
        nva nvaVar = new nva((Object) y21Var, y21.IN_OUT_OFFSET_Y, 0.0f);
        nvaVar.m.a(0.8f);
        nvaVar.m.b(400.0f);
        nvaVar.a(new w21(y21Var, ts0Var, (byte) 0));
        nvaVar.b(new v21(k62Var, y21Var, (byte) 1));
        nvaVar.h();
        i21Var.run();
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(u87 u87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final v7c e0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e2(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(md2 md2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo11get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(wr8.a, new kb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(wr8.c, new kb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(oz9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(wr8.b, new kb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= wr8.values().length) {
                            return new jb0(obj, hashMap);
                        }
                        knb.g("Not all priorities have been configured");
                        return null;
                    }
                    h7d.j("Null flags");
                    return null;
                }
                h7d.j("Null flags");
                return null;
            }
            h7d.j("Null flags");
            return null;
        }
        h7d.j("Null flags");
        return null;
    }

    @Override
    public final void h() {
        byte b2 = this.a;
    }

    @Override
    public final void h0(md2 md2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(z3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final boolean i1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j0(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(u87 u87Var) {
        byte b2 = this.a;
        return dq1.a(u87Var);
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0(md2 md2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final asb l2() {
        byte b2 = this.a;
        return null;
    }

    public final void m(q54 q54Var) {
        q54Var.a(mxe.class, r7e.a);
        q54Var.a(w7f.class, zle.a);
        q54Var.a(uxe.class, v7e.a);
        q54Var.a(yye.class, e8e.a);
        q54Var.a(jye.class, a8e.a);
        q54Var.a(rye.class, l8e.a);
        q54Var.a(nse.class, q2e.a);
        q54Var.a(jse.class, k2e.a);
        q54Var.a(nve.class, k6e.a);
        q54Var.a(t6f.class, eke.a);
        q54Var.a(dse.class, d2e.a);
        q54Var.a(xre.class, z1e.a);
        q54Var.a(n0f.class, ebe.a);
        q54Var.a(naf.class, d5e.a);
        q54Var.a(zue.class, v5e.a);
        q54Var.a(jue.class, x4e.a);
        q54Var.a(t0f.class, jbe.a);
        q54Var.a(i6f.class, pje.a);
        q54Var.a(l6f.class, vje.a);
        q54Var.a(c6f.class, kje.a);
        q54Var.a(pze.class, n9e.a);
        q54Var.a(jaf.class, zxd.a);
        q54Var.a(uze.class, t9e.a);
        q54Var.a(d2f.class, bee.a);
        q54Var.a(r2f.class, see.a);
        q54Var.a(o2f.class, mee.a);
        q54Var.a(i2f.class, fee.a);
        q54Var.a(n4f.class, tge.a);
        q54Var.a(r4f.class, yge.a);
        q54Var.a(y4f.class, yhe.a);
        q54Var.a(v4f.class, rhe.a);
        q54Var.a(jze.class, g9e.a);
        q54Var.a(d5f.class, eie.a);
        q54Var.a(h5f.class, kie.a);
        q54Var.a(l5f.class, qie.a);
        q54Var.a(p5f.class, vie.a);
        q54Var.a(z5f.class, cje.a);
        q54Var.a(v5f.class, gje.a);
        q54Var.a(k4f.class, vfe.a);
        q54Var.a(twe.class, h7e.a);
        q54Var.a(d4f.class, fge.a);
        q54Var.a(x3f.class, age.a);
        q54Var.a(e4f.class, lge.a);
        q54Var.a(o6f.class, zje.a);
        q54Var.a(r8f.class, vne.a);
        q54Var.a(ype.class, uzd.a);
        q54Var.a(mpe.class, izd.a);
        q54Var.a(gpe.class, czd.a);
        q54Var.a(spe.class, mzd.a);
        q54Var.a(hqe.class, d0e.a);
        q54Var.a(dqe.class, zzd.a);
        q54Var.a(lqe.class, g0e.a);
        q54Var.a(rqe.class, j0e.a);
        q54Var.a(wqe.class, p0e.a);
        q54Var.a(bre.class, v0e.a);
        q54Var.a(gre.class, c1e.a);
        q54Var.a(vpd.class, fxd.a);
        q54Var.a(hqd.class, pxd.a);
        q54Var.a(aqd.class, jxd.a);
        q54Var.a(jwe.class, y6e.a);
        q54Var.a(rse.class, x2e.a);
        q54Var.a(kkd.class, qqd.a);
        q54Var.a(hkd.class, vqd.a);
        q54Var.a(aue.class, y3e.a);
        q54Var.a(cld.class, zqd.a);
        q54Var.a(skd.class, erd.a);
        q54Var.a(kmd.class, itd.a);
        q54Var.a(fmd.class, otd.a);
        q54Var.a(qld.class, ird.a);
        q54Var.a(ild.class, ord.a);
        q54Var.a(eod.class, qud.a);
        q54Var.a(xnd.class, yud.a);
        q54Var.a(wod.class, svd.a);
        q54Var.a(qod.class, yvd.a);
        q54Var.a(spd.class, vwd.a);
        q54Var.a(ppd.class, zwd.a);
        q54Var.a(dpd.class, bwd.a);
        q54Var.a(apd.class, hwd.a);
        q54Var.a(lpd.class, nwd.a);
        q54Var.a(gpd.class, qwd.a);
        q54Var.a(s9f.class, vke.a);
        q54Var.a(u8f.class, d3e.a);
        q54Var.a(i9f.class, d9e.a);
        q54Var.a(e9f.class, x8e.a);
        q54Var.a(y8f.class, j5e.a);
        q54Var.a(o9f.class, pke.a);
        q54Var.a(l9f.class, kke.a);
        q54Var.a(v9f.class, ale.a);
        q54Var.a(c9f.class, p6e.a);
        q54Var.a(gaf.class, ioe.a);
        q54Var.a(eaf.class, moe.a);
        q54Var.a(y9f.class, coe.a);
        q54Var.a(x6f.class, ile.a);
        q54Var.a(ewe.class, t6e.a);
        q54Var.a(xwe.class, m7e.a);
        q54Var.a(zoe.class, eyd.a);
        q54Var.a(dve.class, z5e.a);
        q54Var.a(pwe.class, c7e.a);
        q54Var.a(eue.class, f4e.a);
        q54Var.a(jte.class, l3e.a);
        q54Var.a(qte.class, o3e.a);
        q54Var.a(gte.class, i3e.a);
        q54Var.a(wte.class, u3e.a);
        q54Var.a(fze.class, s8e.a);
        q54Var.a(zye.class, p8e.a);
        q54Var.a(dkd.class, nqd.a);
        q54Var.a(h8f.class, tme.a);
        q54Var.a(o8f.class, ene.a);
        q54Var.a(k8f.class, yme.a);
        q54Var.a(uoe.class, txd.a);
        q54Var.a(ure.class, s1e.a);
        q54Var.a(pre.class, o1e.a);
        q54Var.a(lre.class, i1e.a);
        q54Var.a(xze.class, iae.a);
        q54Var.a(j0f.class, vae.a);
        q54Var.a(d0f.class, pae.a);
        q54Var.a(bmd.class, vsd.a);
        q54Var.a(wld.class, btd.a);
        q54Var.a(z0f.class, pbe.a);
        q54Var.a(n1f.class, hde.a);
        q54Var.a(d1f.class, vbe.a);
        q54Var.a(i1f.class, ace.a);
        q54Var.a(ind.class, std.a);
        q54Var.a(dnd.class, xtd.a);
        q54Var.a(h7f.class, tle.a);
        q54Var.a(c7f.class, nle.a);
        q54Var.a(c8f.class, fme.a);
        q54Var.a(f8f.class, pme.a);
        q54Var.a(v2f.class, yee.a);
        q54Var.a(s3f.class, qfe.a);
        q54Var.a(b3f.class, efe.a);
        q54Var.a(o3f.class, lfe.a);
        q54Var.a(lod.class, gvd.a);
        q54Var.a(jod.class, mvd.a);
        q54Var.a(hve.class, e6e.a);
        q54Var.a(oue.class, q5e.a);
        q54Var.a(p1f.class, mde.a);
        q54Var.a(z1f.class, xde.a);
        q54Var.a(t1f.class, qde.a);
        q54Var.a(und.class, gud.a);
        q54Var.a(mnd.class, kud.a);
    }

    @Override
    public final void m0(k4a k4aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m2(md2 md2Var) {
        byte b2 = this.a;
    }

    @Override
    public final qk0 n(String str, zf0 zf0Var, EnumMap enumMap) {
        u64 u64Var;
        int i;
        if (!str.isEmpty()) {
            if (zf0Var == zf0.d) {
                m54 m54Var = m54.a;
                if (enumMap.containsKey(m54Var)) {
                    u64Var = u64.valueOf(enumMap.get(m54Var).toString());
                } else {
                    u64Var = u64.L;
                }
                m54 m54Var2 = m54.c;
                if (enumMap.containsKey(m54Var2)) {
                    i = Integer.parseInt(enumMap.get(m54Var2).toString());
                } else {
                    i = 4;
                }
                rk0 rk0Var = (rk0) o54.b(str, u64Var, enumMap).f;
                if (rk0Var != null) {
                    int i2 = rk0Var.b;
                    int i3 = rk0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    qk0 qk0Var = new qk0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (rk0Var.e(i11, i9) == 1) {
                                qk0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return qk0Var;
                }
                knb.c();
                return null;
            }
            pf6.h(zf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        pf6.i("Found empty contents");
        return null;
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(r87 r87Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        x23 x23Var = uk7.e;
        if (Log.isLoggable(x23Var.b, 6)) {
            String str = x23Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void q(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        nva nvaVar = new nva(y21Var, y21.IN_OUT_OFFSET_Y, y21Var.getHeight());
        nvaVar.m.a(0.8f);
        nvaVar.m.b(400.0f);
        nvaVar.a(new gx0(j21Var, (byte) 2));
        nvaVar.b(new v21(twVar, y21Var, (byte) 0));
        nvaVar.h();
        i21Var.run();
    }

    @Override
    public final void q0(md2 md2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(md2 md2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(md2 md2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(md2 md2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l11.u(md2Var.getContext(), str);
    }

    @Override
    public final void v(md2 md2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void v1(md2 md2Var) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final boolean w0(md2 md2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object y(Uri uri, l93 l93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(l93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? cs5Var = new cs5(4);
                ?? cs5Var2 = new cs5(4);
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
                        J3(jsonReader, cs5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, cs5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                te9 f2 = cs5Var.f();
                if (!f2.isEmpty()) {
                    c8b c8bVar = new c8b(i, j, uri2, f2, cs5Var2.f());
                    jsonReader.close();
                    return c8bVar;
                }
                throw g38.c("PATHWAY-PRIORITY field is missing");
            }
            throw g38.c("Steering manifest JSON should be an object at root");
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
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    public qdf(byte b2) {
        this.a = b2;
    }

    private final void C3() {
    }

    private final void D() {
    }

    private final void D3() {
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void M3() {
    }

    private final void N3() {
    }

    private final void b0() {
    }

    private final void b2() {
    }

    private final void c2() {
    }

    private final void f0() {
    }

    private final void x() {
    }

    private final void x3() {
    }

    private final void y3() {
    }

    @Override
    public final void finish() {
    }

    private final void A2(md2 md2Var) {
    }

    private final void B0(md2 md2Var) {
    }

    private final void B2(md2 md2Var) {
    }

    private final void C2(md2 md2Var) {
    }

    private final void D2(md2 md2Var) {
    }

    private final void E2(md2 md2Var) {
    }

    private final void E3(int i) {
    }

    private final void F3(int i) {
    }

    private final void H1(md2 md2Var) {
    }

    private final void H2(md2 md2Var) {
    }

    private final void I(md2 md2Var) {
    }

    private final void I2(md2 md2Var) {
    }

    private final void J(md2 md2Var) {
    }

    private final void K3(u87 u87Var) {
    }

    private final void L0(md2 md2Var) {
    }

    private final void L3(u87 u87Var) {
    }

    private final void O0(md2 md2Var) {
    }

    private final void O1(md2 md2Var) {
    }

    private final void P1(md2 md2Var) {
    }

    private final void Q1(md2 md2Var) {
    }

    private final void R(md2 md2Var) {
    }

    private final void R0(r87 r87Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(r87 r87Var) {
    }

    private final void S2(String str) {
    }

    private final void V(md2 md2Var) {
    }

    private final void V0(md2 md2Var) {
    }

    private final void W0(md2 md2Var) {
    }

    private final void X2(md2 md2Var) {
    }

    private final void Y2(md2 md2Var) {
    }

    private final void b3(md2 md2Var) {
    }

    private final void c1(md2 md2Var) {
    }

    private final void c3(md2 md2Var) {
    }

    private final void d1(md2 md2Var) {
    }

    private final void d3(u87 u87Var) {
    }

    private final void e3(u87 u87Var) {
    }

    private final void f3(md2 md2Var) {
    }

    private final void g3(md2 md2Var) {
    }

    private final void j3(md2 md2Var) {
    }

    private final void k3(md2 md2Var) {
    }

    private final void m1(md2 md2Var) {
    }

    private final void o1(md2 md2Var) {
    }

    private final void p0(md2 md2Var) {
    }

    private final void t0(md2 md2Var) {
    }

    private final void t2(md2 md2Var) {
    }

    private final void u2(md2 md2Var) {
    }

    private final void z0(md2 md2Var) {
    }

    private final void z2(md2 md2Var) {
    }

    @Override
    public final void j(float f2) {
    }

    @Override
    public final void k(nh3 nh3Var) {
    }

    private final void B1(md2 md2Var, int i) {
    }

    private final void C1(md2 md2Var, int i) {
    }

    private final void D1(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(md2 md2Var, long j) {
    }

    private final void U2(md2 md2Var, long j) {
    }

    private final void Y0(md2 md2Var, gr0 gr0Var) {
    }

    private final void Y1(md2 md2Var, int i) {
    }

    private final void Z1(md2 md2Var, int i) {
    }

    private final void a1(md2 md2Var, gr0 gr0Var) {
    }

    private final void e1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(md2 md2Var, r88 r88Var) {
    }

    private final void i3(md2 md2Var, r88 r88Var) {
    }

    private final void m3(md2 md2Var, boolean z) {
    }

    private final void o3(md2 md2Var, boolean z) {
    }

    private final void q3(md2 md2Var, boolean z) {
    }

    private final void s3(md2 md2Var, boolean z) {
    }

    private final void t(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void w2(String str, String str2) {
    }

    private final void x0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
    }

    private final void F0(md2 md2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(md2 md2Var, float f2, float f3) {
    }

    private final void G2(md2 md2Var, float f2, float f3) {
    }

    private final void H0(md2 md2Var, TLObject tLObject, boolean z) {
    }

    private final void L2(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(md2 md2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(md2 md2Var, float f2, float f3) {
    }

    private final void a3(md2 md2Var, float f2, float f3) {
    }

    private final void f2(md2 md2Var, float f2, float f3) {
    }

    private final void g2(md2 md2Var, float f2, float f3) {
    }

    private final void n3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void o(md2 md2Var, float f2, float f3) {
    }

    private final void p1(md2 md2Var, int i, int i2) {
    }

    private final void p3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void r3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void s(md2 md2Var, float f2, float f3) {
    }

    private final void t3(md2 md2Var, boolean z, boolean z2) {
    }

    private final void x1(md2 md2Var, int i, int i2) {
    }

    private final void x2(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(md2 md2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(md2 md2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(md2 md2Var, float f2, float f3, boolean z) {
    }

    private final void X1(md2 md2Var, float f2, float f3, boolean z) {
    }

    private final void n2(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(md2 md2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D0(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(md2 md2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
