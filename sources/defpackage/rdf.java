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
public final class rdf implements js2, OnFailureListener, w8c, w67, w21, v2a, f40, ha4, fq6, fd2, ead, e29, h38, el2 {
    public static rdf b;
    public final byte a;
    public static final rdf c = new rdf((byte) 1);
    public static final rdf d = new rdf((byte) 2);
    public static final rdf e = new rdf((byte) 3);
    public static final rdf f = new rdf((byte) 4);
    public static final rdf h = new rdf((byte) 5);
    public static final rdf n = new rdf((byte) 6);
    public static final rdf r = new rdf((byte) 7);
    public static final rdf s = new rdf((byte) 8);
    public static final rdf w = new rdf((byte) 9);
    public static final rdf x = new rdf((byte) 10);
    public static final rdf y = new rdf((byte) 11);
    public static final rdf E = new rdf((byte) 12);

    public rdf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, gs5 gs5Var) {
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
                            gs5Var.c(new a8b(str, str2, b8bVar));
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

    public static void J3(JsonReader jsonReader, gs5 gs5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    gs5Var.c(nextString);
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
        synchronized (rdf.class) {
            if (b == null) {
                b = new rdf((byte) 0);
            }
        }
    }

    public static byte[] l3(js5 js5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(js5Var.size());
        Iterator<E> it = js5Var.iterator();
        while (it.hasNext()) {
            l63 l63Var = (l63) it.next();
            Bundle a = l63Var.a();
            Bitmap bitmap = l63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                w2f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(l63.x, byteArrayOutputStream.toByteArray());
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

    public static he6 u3(ge6 ge6Var, ld ldVar) {
        IOException iOException = (IOException) ldVar.c;
        if (iOException instanceof im5) {
            int i = ((im5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!ge6Var.e) {
                    if (ge6Var.a(1)) {
                        return new he6(1, 300000L);
                    }
                    if (ge6Var.a(2)) {
                        return new he6(2, 60000L);
                    }
                    return null;
                } else if (ge6Var.a(2)) {
                    return new he6(2, 60000L);
                } else {
                    if (ge6Var.a(1)) {
                        return new he6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(ld ldVar) {
        for (Throwable th = (IOException) ldVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof g38) && !(th instanceof FileNotFoundException) && !(th instanceof fm5) && !(th instanceof qe6)) {
                if ((th instanceof j93) && ((j93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((ldVar.b - 1) * 1000, 5000);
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
    public final void A(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(om omVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean C(d67 d67Var) {
        return false;
    }

    @Override
    public final void C0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(ld2 ld2Var) {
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
    public final void K0(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(ld2 ld2Var, r88 r88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(ld2 ld2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(t87 t87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(t87 t87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(ld2 ld2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object j = rn2Var.j(new t59(j76.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            default:
                ArrayList arrayList = new ArrayList(rn2Var.H(efd.class));
                v2f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, ky6.e);
                return new mhe((Context) rn2Var.b(Context.class), (efd) arrayList.get(0));
        }
    }

    @Override
    public final void X0(ld2 ld2Var) {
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
    public final void Z0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(ld2 ld2Var, float f2, float f3) {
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
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        x21Var.setInOutOffset(x21Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(x21Var.getTranslationY()));
        nva nvaVar = new nva((Object) x21Var, x21.IN_OUT_OFFSET_Y, 0.0f);
        nvaVar.m.a(0.8f);
        nvaVar.m.b(400.0f);
        nvaVar.a(new v21(x21Var, ss0Var, (byte) 0));
        nvaVar.b(new u21(j62Var, x21Var, (byte) 1));
        nvaVar.h();
        h21Var.run();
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
    public final void d0(t87 t87Var) {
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
    public final void e2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(ld2 ld2Var, float f2, float f3) {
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
            hashMap.put(wr8.a, new jb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(wr8.c, new jb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(oz9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(wr8.b, new jb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= wr8.values().length) {
                            return new ib0(obj, hashMap);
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
    public final void h0(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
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
    public final void j0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(t87 t87Var) {
        byte b2 = this.a;
        return cq1.a(t87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, t87 t87Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final asb l2() {
        byte b2 = this.a;
        return null;
    }

    public final void m(p54 p54Var) {
        p54Var.a(nxe.class, s7e.a);
        p54Var.a(x7f.class, ame.a);
        p54Var.a(vxe.class, w7e.a);
        p54Var.a(zye.class, f8e.a);
        p54Var.a(kye.class, b8e.a);
        p54Var.a(sye.class, m8e.a);
        p54Var.a(ose.class, r2e.a);
        p54Var.a(kse.class, l2e.a);
        p54Var.a(ove.class, l6e.a);
        p54Var.a(u6f.class, fke.a);
        p54Var.a(ese.class, e2e.a);
        p54Var.a(yre.class, a2e.a);
        p54Var.a(o0f.class, fbe.a);
        p54Var.a(oaf.class, e5e.a);
        p54Var.a(ave.class, w5e.a);
        p54Var.a(kue.class, y4e.a);
        p54Var.a(u0f.class, kbe.a);
        p54Var.a(j6f.class, qje.a);
        p54Var.a(m6f.class, wje.a);
        p54Var.a(d6f.class, lje.a);
        p54Var.a(qze.class, o9e.a);
        p54Var.a(kaf.class, ayd.a);
        p54Var.a(vze.class, u9e.a);
        p54Var.a(e2f.class, cee.a);
        p54Var.a(s2f.class, tee.a);
        p54Var.a(p2f.class, nee.a);
        p54Var.a(j2f.class, gee.a);
        p54Var.a(o4f.class, uge.a);
        p54Var.a(s4f.class, zge.a);
        p54Var.a(z4f.class, zhe.a);
        p54Var.a(w4f.class, she.a);
        p54Var.a(kze.class, h9e.a);
        p54Var.a(e5f.class, fie.a);
        p54Var.a(i5f.class, lie.a);
        p54Var.a(m5f.class, rie.a);
        p54Var.a(q5f.class, wie.a);
        p54Var.a(a6f.class, dje.a);
        p54Var.a(w5f.class, hje.a);
        p54Var.a(l4f.class, wfe.a);
        p54Var.a(uwe.class, i7e.a);
        p54Var.a(e4f.class, gge.a);
        p54Var.a(y3f.class, bge.a);
        p54Var.a(f4f.class, mge.a);
        p54Var.a(p6f.class, ake.a);
        p54Var.a(s8f.class, wne.a);
        p54Var.a(zpe.class, vzd.a);
        p54Var.a(npe.class, jzd.a);
        p54Var.a(hpe.class, dzd.a);
        p54Var.a(tpe.class, nzd.a);
        p54Var.a(iqe.class, e0e.a);
        p54Var.a(eqe.class, a0e.a);
        p54Var.a(mqe.class, h0e.a);
        p54Var.a(sqe.class, k0e.a);
        p54Var.a(xqe.class, q0e.a);
        p54Var.a(cre.class, w0e.a);
        p54Var.a(hre.class, d1e.a);
        p54Var.a(wpd.class, gxd.a);
        p54Var.a(iqd.class, qxd.a);
        p54Var.a(bqd.class, kxd.a);
        p54Var.a(kwe.class, z6e.a);
        p54Var.a(sse.class, y2e.a);
        p54Var.a(lkd.class, rqd.a);
        p54Var.a(ikd.class, wqd.a);
        p54Var.a(bue.class, z3e.a);
        p54Var.a(dld.class, ard.a);
        p54Var.a(tkd.class, frd.a);
        p54Var.a(lmd.class, jtd.a);
        p54Var.a(gmd.class, ptd.a);
        p54Var.a(rld.class, jrd.a);
        p54Var.a(jld.class, prd.a);
        p54Var.a(fod.class, rud.a);
        p54Var.a(ynd.class, zud.a);
        p54Var.a(xod.class, tvd.a);
        p54Var.a(rod.class, zvd.a);
        p54Var.a(tpd.class, wwd.a);
        p54Var.a(qpd.class, axd.a);
        p54Var.a(epd.class, cwd.a);
        p54Var.a(bpd.class, iwd.a);
        p54Var.a(mpd.class, owd.a);
        p54Var.a(hpd.class, rwd.a);
        p54Var.a(t9f.class, wke.a);
        p54Var.a(v8f.class, e3e.a);
        p54Var.a(j9f.class, e9e.a);
        p54Var.a(f9f.class, y8e.a);
        p54Var.a(z8f.class, k5e.a);
        p54Var.a(p9f.class, qke.a);
        p54Var.a(m9f.class, lke.a);
        p54Var.a(w9f.class, ble.a);
        p54Var.a(d9f.class, q6e.a);
        p54Var.a(haf.class, joe.a);
        p54Var.a(faf.class, noe.a);
        p54Var.a(z9f.class, doe.a);
        p54Var.a(y6f.class, jle.a);
        p54Var.a(fwe.class, u6e.a);
        p54Var.a(ywe.class, n7e.a);
        p54Var.a(ape.class, fyd.a);
        p54Var.a(eve.class, a6e.a);
        p54Var.a(qwe.class, d7e.a);
        p54Var.a(fue.class, g4e.a);
        p54Var.a(kte.class, m3e.a);
        p54Var.a(rte.class, p3e.a);
        p54Var.a(hte.class, j3e.a);
        p54Var.a(xte.class, v3e.a);
        p54Var.a(gze.class, t8e.a);
        p54Var.a(aze.class, q8e.a);
        p54Var.a(ekd.class, oqd.a);
        p54Var.a(i8f.class, ume.a);
        p54Var.a(p8f.class, fne.a);
        p54Var.a(l8f.class, zme.a);
        p54Var.a(voe.class, uxd.a);
        p54Var.a(vre.class, t1e.a);
        p54Var.a(qre.class, p1e.a);
        p54Var.a(mre.class, j1e.a);
        p54Var.a(yze.class, jae.a);
        p54Var.a(k0f.class, wae.a);
        p54Var.a(e0f.class, qae.a);
        p54Var.a(cmd.class, wsd.a);
        p54Var.a(xld.class, ctd.a);
        p54Var.a(a1f.class, qbe.a);
        p54Var.a(o1f.class, ide.a);
        p54Var.a(e1f.class, wbe.a);
        p54Var.a(j1f.class, bce.a);
        p54Var.a(jnd.class, ttd.a);
        p54Var.a(end.class, ytd.a);
        p54Var.a(i7f.class, ule.a);
        p54Var.a(d7f.class, ole.a);
        p54Var.a(d8f.class, gme.a);
        p54Var.a(g8f.class, qme.a);
        p54Var.a(w2f.class, zee.a);
        p54Var.a(t3f.class, rfe.a);
        p54Var.a(c3f.class, ffe.a);
        p54Var.a(p3f.class, mfe.a);
        p54Var.a(mod.class, hvd.a);
        p54Var.a(kod.class, nvd.a);
        p54Var.a(ive.class, f6e.a);
        p54Var.a(pue.class, r5e.a);
        p54Var.a(q1f.class, nde.a);
        p54Var.a(a2f.class, yde.a);
        p54Var.a(u1f.class, rde.a);
        p54Var.a(vnd.class, hud.a);
        p54Var.a(nnd.class, lud.a);
    }

    @Override
    public final void m0(k4a k4aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final pk0 n(String str, yf0 yf0Var, EnumMap enumMap) {
        t64 t64Var;
        int i;
        if (!str.isEmpty()) {
            if (yf0Var == yf0.d) {
                l54 l54Var = l54.a;
                if (enumMap.containsKey(l54Var)) {
                    t64Var = t64.valueOf(enumMap.get(l54Var).toString());
                } else {
                    t64Var = t64.L;
                }
                l54 l54Var2 = l54.c;
                if (enumMap.containsKey(l54Var2)) {
                    i = Integer.parseInt(enumMap.get(l54Var2).toString());
                } else {
                    i = 4;
                }
                qk0 qk0Var = (qk0) n54.b(str, t64Var, enumMap).f;
                if (qk0Var != null) {
                    int i2 = qk0Var.b;
                    int i3 = qk0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    pk0 pk0Var = new pk0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (qk0Var.e(i11, i9) == 1) {
                                pk0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return pk0Var;
                }
                knb.c();
                return null;
            }
            of6.h(yf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        of6.i("Found empty contents");
        return null;
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(q87 q87Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        w23 w23Var = uk7.e;
        if (Log.isLoggable(w23Var.b, 6)) {
            String str = w23Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        nva nvaVar = new nva(x21Var, x21.IN_OUT_OFFSET_Y, x21Var.getHeight());
        nvaVar.m.a(0.8f);
        nvaVar.m.b(400.0f);
        nvaVar.a(new fx0(i21Var, (byte) 2));
        nvaVar.b(new u21(swVar, x21Var, (byte) 0));
        nvaVar.h();
        h21Var.run();
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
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
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void t1(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k11.u(ld2Var.getContext(), str);
    }

    @Override
    public final void v(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void v1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object y(Uri uri, k93 k93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(k93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? bs5Var = new bs5(4);
                ?? bs5Var2 = new bs5(4);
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
                        J3(jsonReader, bs5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, bs5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                te9 f2 = bs5Var.f();
                if (!f2.isEmpty()) {
                    c8b c8bVar = new c8b(i, j, uri2, f2, bs5Var2.f());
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
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    public rdf(byte b2) {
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

    private final void A2(ld2 ld2Var) {
    }

    private final void B0(ld2 ld2Var) {
    }

    private final void B2(ld2 ld2Var) {
    }

    private final void C2(ld2 ld2Var) {
    }

    private final void D2(ld2 ld2Var) {
    }

    private final void E2(ld2 ld2Var) {
    }

    private final void E3(int i) {
    }

    private final void F3(int i) {
    }

    private final void H1(ld2 ld2Var) {
    }

    private final void H2(ld2 ld2Var) {
    }

    private final void I(ld2 ld2Var) {
    }

    private final void I2(ld2 ld2Var) {
    }

    private final void J(ld2 ld2Var) {
    }

    private final void K3(t87 t87Var) {
    }

    private final void L0(ld2 ld2Var) {
    }

    private final void L3(t87 t87Var) {
    }

    private final void O0(ld2 ld2Var) {
    }

    private final void O1(ld2 ld2Var) {
    }

    private final void P1(ld2 ld2Var) {
    }

    private final void Q1(ld2 ld2Var) {
    }

    private final void R(ld2 ld2Var) {
    }

    private final void R0(q87 q87Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(q87 q87Var) {
    }

    private final void S2(String str) {
    }

    private final void V(ld2 ld2Var) {
    }

    private final void V0(ld2 ld2Var) {
    }

    private final void W0(ld2 ld2Var) {
    }

    private final void X2(ld2 ld2Var) {
    }

    private final void Y2(ld2 ld2Var) {
    }

    private final void b3(ld2 ld2Var) {
    }

    private final void c1(ld2 ld2Var) {
    }

    private final void c3(ld2 ld2Var) {
    }

    private final void d1(ld2 ld2Var) {
    }

    private final void d3(t87 t87Var) {
    }

    private final void e3(t87 t87Var) {
    }

    private final void f3(ld2 ld2Var) {
    }

    private final void g3(ld2 ld2Var) {
    }

    private final void j3(ld2 ld2Var) {
    }

    private final void k3(ld2 ld2Var) {
    }

    private final void m1(ld2 ld2Var) {
    }

    private final void o1(ld2 ld2Var) {
    }

    private final void p0(ld2 ld2Var) {
    }

    private final void t0(ld2 ld2Var) {
    }

    private final void t2(ld2 ld2Var) {
    }

    private final void u2(ld2 ld2Var) {
    }

    private final void z0(ld2 ld2Var) {
    }

    private final void z2(ld2 ld2Var) {
    }

    @Override
    public final void j(float f2) {
    }

    @Override
    public final void k(mh3 mh3Var) {
    }

    private final void B1(ld2 ld2Var, int i) {
    }

    private final void C1(ld2 ld2Var, int i) {
    }

    private final void D1(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(ld2 ld2Var, long j) {
    }

    private final void U2(ld2 ld2Var, long j) {
    }

    private final void Y0(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void Y1(ld2 ld2Var, int i) {
    }

    private final void Z1(ld2 ld2Var, int i) {
    }

    private final void a1(ld2 ld2Var, fr0 fr0Var) {
    }

    private final void e1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(ld2 ld2Var, r88 r88Var) {
    }

    private final void i3(ld2 ld2Var, r88 r88Var) {
    }

    private final void m3(ld2 ld2Var, boolean z) {
    }

    private final void o3(ld2 ld2Var, boolean z) {
    }

    private final void q3(ld2 ld2Var, boolean z) {
    }

    private final void s3(ld2 ld2Var, boolean z) {
    }

    private final void t(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void w2(String str, String str2) {
    }

    private final void x0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
    }

    private final void F0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(ld2 ld2Var, float f2, float f3) {
    }

    private final void G2(ld2 ld2Var, float f2, float f3) {
    }

    private final void H0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void L2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(ld2 ld2Var, float f2, float f3) {
    }

    private final void a3(ld2 ld2Var, float f2, float f3) {
    }

    private final void f2(ld2 ld2Var, float f2, float f3) {
    }

    private final void g2(ld2 ld2Var, float f2, float f3) {
    }

    private final void n3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void o(ld2 ld2Var, float f2, float f3) {
    }

    private final void p1(ld2 ld2Var, int i, int i2) {
    }

    private final void p3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void r3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void s(ld2 ld2Var, float f2, float f3) {
    }

    private final void t3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void x1(ld2 ld2Var, int i, int i2) {
    }

    private final void x2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void X1(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void n2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(t87 t87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
