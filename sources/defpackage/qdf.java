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
public final class qdf implements js2, OnFailureListener, v8c, v67, w21, u2a, f40, ga4, eq6, fd2, dad, d29, g38, el2 {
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

    public static void I3(JsonReader jsonReader, fs5 fs5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                a8b a8bVar = null;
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
                                    throw f38.c("The HOST string is present but empty");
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
                        a8bVar = new a8b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (a8bVar != null) {
                            fs5Var.c(new z7b(str, str2, a8bVar));
                            z = true;
                        } else {
                            throw f38.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw f38.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw f38.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw f38.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, fs5 fs5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    fs5Var.c(nextString);
                } else {
                    throw f38.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw f38.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (qdf.class) {
            if (b == null) {
                b = new qdf((byte) 0);
            }
        }
    }

    public static byte[] l3(is5 is5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(is5Var.size());
        Iterator<E> it = is5Var.iterator();
        while (it.hasNext()) {
            l63 l63Var = (l63) it.next();
            Bundle a = l63Var.a();
            Bitmap bitmap = l63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                v2f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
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

    public static ge6 u3(fe6 fe6Var, ld ldVar) {
        IOException iOException = (IOException) ldVar.c;
        if (iOException instanceof hm5) {
            int i = ((hm5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!fe6Var.e) {
                    if (fe6Var.a(1)) {
                        return new ge6(1, 300000L);
                    }
                    if (fe6Var.a(2)) {
                        return new ge6(2, 60000L);
                    }
                    return null;
                } else if (fe6Var.a(2)) {
                    return new ge6(2, 60000L);
                } else {
                    if (fe6Var.a(1)) {
                        return new ge6(1, 300000L);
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
            if (!(th instanceof f38) && !(th instanceof FileNotFoundException) && !(th instanceof em5) && !(th instanceof pe6)) {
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
    public final boolean C(c67 c67Var) {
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
    public final hj8 J1() {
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
    public final void M1(ld2 ld2Var, q88 q88Var) {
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
    public final boolean R1(s87 s87Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(s87 s87Var) {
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
                Object j = rn2Var.j(new s59(i76.class, Executor.class));
                j.getClass();
                return new q74((Executor) j);
            default:
                ArrayList arrayList = new ArrayList(rn2Var.H(dfd.class));
                u2f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, jy6.e);
                return new lhe((Context) rn2Var.b(Context.class), (dfd) arrayList.get(0));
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
        mva mvaVar = new mva((Object) x21Var, x21.IN_OUT_OFFSET_Y, 0.0f);
        mvaVar.m.a(0.8f);
        mvaVar.m.b(400.0f);
        mvaVar.a(new v21(x21Var, ss0Var, (byte) 0));
        mvaVar.b(new u21(j62Var, x21Var, (byte) 1));
        mvaVar.h();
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
    public final void d0(s87 s87Var) {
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
    public final u7c e0(int i, int i2) {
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
            hashMap.put(vr8.a, new jb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(vr8.c, new jb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(nz9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(vr8.b, new jb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= vr8.values().length) {
                            return new ib0(obj, hashMap);
                        }
                        jnb.g("Not all priorities have been configured");
                        return null;
                    }
                    g7d.j("Null flags");
                    return null;
                }
                g7d.j("Null flags");
                return null;
            }
            g7d.j("Null flags");
            return null;
        }
        g7d.j("Null flags");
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
    public final boolean j1(s87 s87Var) {
        byte b2 = this.a;
        return cq1.a(s87Var);
    }

    @Override
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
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
    public final zrb l2() {
        byte b2 = this.a;
        return null;
    }

    public final void m(p54 p54Var) {
        p54Var.a(mxe.class, r7e.a);
        p54Var.a(w7f.class, zle.a);
        p54Var.a(uxe.class, v7e.a);
        p54Var.a(yye.class, e8e.a);
        p54Var.a(jye.class, a8e.a);
        p54Var.a(rye.class, l8e.a);
        p54Var.a(nse.class, q2e.a);
        p54Var.a(jse.class, k2e.a);
        p54Var.a(nve.class, k6e.a);
        p54Var.a(t6f.class, eke.a);
        p54Var.a(dse.class, d2e.a);
        p54Var.a(xre.class, z1e.a);
        p54Var.a(n0f.class, ebe.a);
        p54Var.a(naf.class, d5e.a);
        p54Var.a(zue.class, v5e.a);
        p54Var.a(jue.class, x4e.a);
        p54Var.a(t0f.class, jbe.a);
        p54Var.a(i6f.class, pje.a);
        p54Var.a(l6f.class, vje.a);
        p54Var.a(c6f.class, kje.a);
        p54Var.a(pze.class, n9e.a);
        p54Var.a(jaf.class, zxd.a);
        p54Var.a(uze.class, t9e.a);
        p54Var.a(d2f.class, bee.a);
        p54Var.a(r2f.class, see.a);
        p54Var.a(o2f.class, mee.a);
        p54Var.a(i2f.class, fee.a);
        p54Var.a(n4f.class, tge.a);
        p54Var.a(r4f.class, yge.a);
        p54Var.a(y4f.class, yhe.a);
        p54Var.a(v4f.class, rhe.a);
        p54Var.a(jze.class, g9e.a);
        p54Var.a(d5f.class, eie.a);
        p54Var.a(h5f.class, kie.a);
        p54Var.a(l5f.class, qie.a);
        p54Var.a(p5f.class, vie.a);
        p54Var.a(z5f.class, cje.a);
        p54Var.a(v5f.class, gje.a);
        p54Var.a(k4f.class, vfe.a);
        p54Var.a(twe.class, h7e.a);
        p54Var.a(d4f.class, fge.a);
        p54Var.a(x3f.class, age.a);
        p54Var.a(e4f.class, lge.a);
        p54Var.a(o6f.class, zje.a);
        p54Var.a(r8f.class, vne.a);
        p54Var.a(ype.class, uzd.a);
        p54Var.a(mpe.class, izd.a);
        p54Var.a(gpe.class, czd.a);
        p54Var.a(spe.class, mzd.a);
        p54Var.a(hqe.class, d0e.a);
        p54Var.a(dqe.class, zzd.a);
        p54Var.a(lqe.class, g0e.a);
        p54Var.a(rqe.class, j0e.a);
        p54Var.a(wqe.class, p0e.a);
        p54Var.a(bre.class, v0e.a);
        p54Var.a(gre.class, c1e.a);
        p54Var.a(vpd.class, fxd.a);
        p54Var.a(hqd.class, pxd.a);
        p54Var.a(aqd.class, jxd.a);
        p54Var.a(jwe.class, y6e.a);
        p54Var.a(rse.class, x2e.a);
        p54Var.a(kkd.class, qqd.a);
        p54Var.a(hkd.class, vqd.a);
        p54Var.a(aue.class, y3e.a);
        p54Var.a(cld.class, zqd.a);
        p54Var.a(skd.class, erd.a);
        p54Var.a(kmd.class, itd.a);
        p54Var.a(fmd.class, otd.a);
        p54Var.a(qld.class, ird.a);
        p54Var.a(ild.class, ord.a);
        p54Var.a(eod.class, qud.a);
        p54Var.a(xnd.class, yud.a);
        p54Var.a(wod.class, svd.a);
        p54Var.a(qod.class, yvd.a);
        p54Var.a(spd.class, vwd.a);
        p54Var.a(ppd.class, zwd.a);
        p54Var.a(dpd.class, bwd.a);
        p54Var.a(apd.class, hwd.a);
        p54Var.a(lpd.class, nwd.a);
        p54Var.a(gpd.class, qwd.a);
        p54Var.a(s9f.class, vke.a);
        p54Var.a(u8f.class, d3e.a);
        p54Var.a(i9f.class, d9e.a);
        p54Var.a(e9f.class, x8e.a);
        p54Var.a(y8f.class, j5e.a);
        p54Var.a(o9f.class, pke.a);
        p54Var.a(l9f.class, kke.a);
        p54Var.a(v9f.class, ale.a);
        p54Var.a(c9f.class, p6e.a);
        p54Var.a(gaf.class, ioe.a);
        p54Var.a(eaf.class, moe.a);
        p54Var.a(y9f.class, coe.a);
        p54Var.a(x6f.class, ile.a);
        p54Var.a(ewe.class, t6e.a);
        p54Var.a(xwe.class, m7e.a);
        p54Var.a(zoe.class, eyd.a);
        p54Var.a(dve.class, z5e.a);
        p54Var.a(pwe.class, c7e.a);
        p54Var.a(eue.class, f4e.a);
        p54Var.a(jte.class, l3e.a);
        p54Var.a(qte.class, o3e.a);
        p54Var.a(gte.class, i3e.a);
        p54Var.a(wte.class, u3e.a);
        p54Var.a(fze.class, s8e.a);
        p54Var.a(zye.class, p8e.a);
        p54Var.a(dkd.class, nqd.a);
        p54Var.a(h8f.class, tme.a);
        p54Var.a(o8f.class, ene.a);
        p54Var.a(k8f.class, yme.a);
        p54Var.a(uoe.class, txd.a);
        p54Var.a(ure.class, s1e.a);
        p54Var.a(pre.class, o1e.a);
        p54Var.a(lre.class, i1e.a);
        p54Var.a(xze.class, iae.a);
        p54Var.a(j0f.class, vae.a);
        p54Var.a(d0f.class, pae.a);
        p54Var.a(bmd.class, vsd.a);
        p54Var.a(wld.class, btd.a);
        p54Var.a(z0f.class, pbe.a);
        p54Var.a(n1f.class, hde.a);
        p54Var.a(d1f.class, vbe.a);
        p54Var.a(i1f.class, ace.a);
        p54Var.a(ind.class, std.a);
        p54Var.a(dnd.class, xtd.a);
        p54Var.a(h7f.class, tle.a);
        p54Var.a(c7f.class, nle.a);
        p54Var.a(c8f.class, fme.a);
        p54Var.a(f8f.class, pme.a);
        p54Var.a(v2f.class, yee.a);
        p54Var.a(s3f.class, qfe.a);
        p54Var.a(b3f.class, efe.a);
        p54Var.a(o3f.class, lfe.a);
        p54Var.a(lod.class, gvd.a);
        p54Var.a(jod.class, mvd.a);
        p54Var.a(hve.class, e6e.a);
        p54Var.a(oue.class, q5e.a);
        p54Var.a(p1f.class, mde.a);
        p54Var.a(z1f.class, xde.a);
        p54Var.a(t1f.class, qde.a);
        p54Var.a(und.class, gud.a);
        p54Var.a(mnd.class, kud.a);
    }

    @Override
    public final void m0(j4a j4aVar) {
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
                jnb.c();
                return null;
            }
            nf6.h(yf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        nf6.i("Found empty contents");
        return null;
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(p87 p87Var) {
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
        w23 w23Var = tk7.e;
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
        mva mvaVar = new mva(x21Var, x21.IN_OUT_OFFSET_Y, x21Var.getHeight());
        mvaVar.m.a(0.8f);
        mvaVar.m.b(400.0f);
        mvaVar.a(new fx0(i21Var, (byte) 2));
        mvaVar.b(new u21(swVar, x21Var, (byte) 0));
        mvaVar.h();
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
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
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
                ?? as5Var = new as5(4);
                ?? as5Var2 = new as5(4);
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
                        J3(jsonReader, as5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, as5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                se9 f2 = as5Var.f();
                if (!f2.isEmpty()) {
                    b8b b8bVar = new b8b(i, j, uri2, f2, as5Var2.f());
                    jsonReader.close();
                    return b8bVar;
                }
                throw f38.c("PATHWAY-PRIORITY field is missing");
            }
            throw f38.c("Steering manifest JSON should be an object at root");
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

    private final void K3(s87 s87Var) {
    }

    private final void L0(ld2 ld2Var) {
    }

    private final void L3(s87 s87Var) {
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

    private final void R0(p87 p87Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(p87 p87Var) {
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

    private final void d3(s87 s87Var) {
    }

    private final void e3(s87 s87Var) {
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

    private final void h3(ld2 ld2Var, q88 q88Var) {
    }

    private final void i3(ld2 ld2Var, q88 q88Var) {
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
    public final void f(c67 c67Var, boolean z) {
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

    private final void A3(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
