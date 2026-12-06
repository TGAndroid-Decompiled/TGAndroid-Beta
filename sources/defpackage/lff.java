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
public final class lff implements os2, OnFailureListener, qac, n77, c31, m4a, l40, ka4, xq6, kd2, ybd, u39, v48, jl2 {
    public static lff b;
    public final byte a;
    public static final lff c = new lff((byte) 1);
    public static final lff d = new lff((byte) 2);
    public static final lff e = new lff((byte) 3);
    public static final lff f = new lff((byte) 4);
    public static final lff h = new lff((byte) 5);
    public static final lff n = new lff((byte) 6);
    public static final lff r = new lff((byte) 7);
    public static final lff s = new lff((byte) 8);
    public static final lff w = new lff((byte) 9);
    public static final lff x = new lff((byte) 10);
    public static final lff y = new lff((byte) 11);
    public static final lff E = new lff((byte) 12);

    public lff(Context context) {
        this.a = (byte) 29;
    }

    public static void F3(JsonReader jsonReader, vs5 vs5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                x9b x9bVar = null;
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
                                    throw u48.c("The HOST string is present but empty");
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
                        x9bVar = new x9b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (x9bVar != null) {
                            vs5Var.c(new w9b(str, str2, x9bVar));
                            z = true;
                        } else {
                            throw u48.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw u48.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw u48.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw u48.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void G3(JsonReader jsonReader, vs5 vs5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    vs5Var.c(nextString);
                } else {
                    throw u48.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw u48.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void L3() {
        synchronized (lff.class) {
            if (b == null) {
                b = new lff((byte) 0);
            }
        }
    }

    public static byte[] k3(ys5 ys5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ys5Var.size());
        Iterator<E> it = ys5Var.iterator();
        while (it.hasNext()) {
            p63 p63Var = (p63) it.next();
            Bundle a = p63Var.a();
            Bitmap bitmap = p63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                u4f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(p63.x, byteArrayOutputStream.toByteArray());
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

    public static xe6 t3(we6 we6Var, rd rdVar) {
        IOException iOException = (IOException) rdVar.c;
        if (iOException instanceof wm5) {
            int i = ((wm5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!we6Var.e) {
                    if (we6Var.a(1)) {
                        return new xe6(1, 300000L);
                    }
                    if (we6Var.a(2)) {
                        return new xe6(2, 60000L);
                    }
                    return null;
                } else if (we6Var.a(2)) {
                    return new xe6(2, 60000L);
                } else {
                    if (we6Var.a(1)) {
                        return new xe6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long v3(rd rdVar) {
        for (Throwable th = (IOException) rdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof u48) && !(th instanceof FileNotFoundException) && !(th instanceof tm5) && !(th instanceof gf6)) {
                if ((th instanceof o93) && ((o93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((rdVar.b - 1) * 1000, 5000);
    }

    public static short w3(short s2, short s3) {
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
    public final void A(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void B0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean C1(um umVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(qd2 qd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void H1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I0(u67 u67Var) {
        return false;
    }

    @Override
    public final xk8 I1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
        byte b2 = this.a;
    }

    @Override
    public final int M() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void M0(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String N0(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void O0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void P(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final pw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final p9c a0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void a1(qd2 qd2Var) {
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c(d31 d31Var, n21 n21Var, ys0 ys0Var, o62 o62Var) {
        d31Var.setInOutOffset(d31Var.getMeasuredHeight());
        o62Var.accept(Float.valueOf(d31Var.getTranslationY()));
        jxa jxaVar = new jxa((Object) d31Var, d31.IN_OUT_OFFSET_Y, 0.0f);
        jxaVar.m.a(0.8f);
        jxaVar.m.b(400.0f);
        jxaVar.a(new b31(d31Var, ys0Var, (byte) 0));
        jxaVar.b(new a31(o62Var, d31Var, (byte) 1));
        jxaVar.h();
        n21Var.run();
    }

    @Override
    public final void c0(k97 k97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c2() {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                Object j = vn2Var.j(new l79(y76.class, Executor.class));
                j.getClass();
                return new u74((Executor) j);
            default:
                ArrayList arrayList = new ArrayList(vn2Var.G(ygd.class));
                r4f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, bz6.e);
                return new gje((Context) vn2Var.b(Context.class), (ygd) arrayList.get(0));
        }
    }

    @Override
    public final void d2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo0get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(mt8.a, new pb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(mt8.c, new pb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(g1a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(mt8.b, new pb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= mt8.values().length) {
                            return new ob0(obj, hashMap);
                        }
                        fpb.c("Not all priorities have been configured");
                        return null;
                    }
                    i8d.i("Null flags");
                    return null;
                }
                i8d.i("Null flags");
                return null;
            }
            i8d.i("Null flags");
            return null;
        }
        i8d.i("Null flags");
        return null;
    }

    @Override
    public final long h() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean h2(int i) {
        byte b2 = this.a;
        return false;
    }

    public final void i(u54 u54Var) {
        u54Var.a(hze.class, m9e.a);
        u54Var.a(r9f.class, une.a);
        u54Var.a(pze.class, q9e.a);
        u54Var.a(t0f.class, z9e.a);
        u54Var.a(e0f.class, v9e.a);
        u54Var.a(m0f.class, gae.a);
        u54Var.a(iue.class, l4e.a);
        u54Var.a(eue.class, f4e.a);
        u54Var.a(ixe.class, f8e.a);
        u54Var.a(o8f.class, zle.a);
        u54Var.a(yte.class, y3e.a);
        u54Var.a(ste.class, u3e.a);
        u54Var.a(i2f.class, zce.a);
        u54Var.a(icf.class, y6e.a);
        u54Var.a(uwe.class, q7e.a);
        u54Var.a(ewe.class, s6e.a);
        u54Var.a(o2f.class, ede.a);
        u54Var.a(d8f.class, kle.a);
        u54Var.a(g8f.class, qle.a);
        u54Var.a(y7f.class, fle.a);
        u54Var.a(k1f.class, ibe.a);
        u54Var.a(ecf.class, tzd.a);
        u54Var.a(p1f.class, obe.a);
        u54Var.a(y3f.class, wfe.a);
        u54Var.a(m4f.class, nge.a);
        u54Var.a(j4f.class, hge.a);
        u54Var.a(d4f.class, age.a);
        u54Var.a(i6f.class, oie.a);
        u54Var.a(m6f.class, tie.a);
        u54Var.a(t6f.class, tje.a);
        u54Var.a(q6f.class, mje.a);
        u54Var.a(e1f.class, bbe.a);
        u54Var.a(y6f.class, zje.a);
        u54Var.a(d7f.class, fke.a);
        u54Var.a(g7f.class, lke.a);
        u54Var.a(k7f.class, qke.a);
        u54Var.a(u7f.class, xke.a);
        u54Var.a(q7f.class, ble.a);
        u54Var.a(f6f.class, qhe.a);
        u54Var.a(oye.class, c9e.a);
        u54Var.a(y5f.class, aie.a);
        u54Var.a(s5f.class, vhe.a);
        u54Var.a(z5f.class, gie.a);
        u54Var.a(k8f.class, ule.a);
        u54Var.a(maf.class, qpe.a);
        u54Var.a(tre.class, p1e.a);
        u54Var.a(hre.class, c1e.a);
        u54Var.a(bre.class, w0e.a);
        u54Var.a(nre.class, h1e.a);
        u54Var.a(cse.class, y1e.a);
        u54Var.a(yre.class, u1e.a);
        u54Var.a(gse.class, b2e.a);
        u54Var.a(mse.class, e2e.a);
        u54Var.a(rse.class, k2e.a);
        u54Var.a(wse.class, q2e.a);
        u54Var.a(bte.class, x2e.a);
        u54Var.a(qrd.class, azd.a);
        u54Var.a(csd.class, jzd.a);
        u54Var.a(vrd.class, dzd.a);
        u54Var.a(eye.class, t8e.a);
        u54Var.a(mue.class, s4e.a);
        u54Var.a(fmd.class, lsd.a);
        u54Var.a(cmd.class, qsd.a);
        u54Var.a(vve.class, t5e.a);
        u54Var.a(xmd.class, usd.a);
        u54Var.a(nmd.class, zsd.a);
        u54Var.a(fod.class, dvd.a);
        u54Var.a(aod.class, jvd.a);
        u54Var.a(lnd.class, dtd.a);
        u54Var.a(dnd.class, jtd.a);
        u54Var.a(ypd.class, lwd.a);
        u54Var.a(spd.class, twd.a);
        u54Var.a(qqd.class, nxd.a);
        u54Var.a(kqd.class, txd.a);
        u54Var.a(nrd.class, qyd.a);
        u54Var.a(krd.class, uyd.a);
        u54Var.a(xqd.class, wxd.a);
        u54Var.a(uqd.class, cyd.a);
        u54Var.a(grd.class, iyd.a);
        u54Var.a(ard.class, lyd.a);
        u54Var.a(nbf.class, qme.a);
        u54Var.a(paf.class, y4e.a);
        u54Var.a(dbf.class, yae.a);
        u54Var.a(abf.class, sae.a);
        u54Var.a(taf.class, e7e.a);
        u54Var.a(jbf.class, kme.a);
        u54Var.a(gbf.class, fme.a);
        u54Var.a(qbf.class, vme.a);
        u54Var.a(xaf.class, k8e.a);
        u54Var.a(bcf.class, dqe.a);
        u54Var.a(zbf.class, hqe.a);
        u54Var.a(tbf.class, xpe.a);
        u54Var.a(s8f.class, dne.a);
        u54Var.a(zxe.class, o8e.a);
        u54Var.a(sye.class, h9e.a);
        u54Var.a(uqe.class, yzd.a);
        u54Var.a(ywe.class, u7e.a);
        u54Var.a(kye.class, x8e.a);
        u54Var.a(zve.class, a6e.a);
        u54Var.a(eve.class, g5e.a);
        u54Var.a(lve.class, j5e.a);
        u54Var.a(bve.class, d5e.a);
        u54Var.a(rve.class, p5e.a);
        u54Var.a(a1f.class, nae.a);
        u54Var.a(u0f.class, kae.a);
        u54Var.a(yld.class, isd.a);
        u54Var.a(caf.class, ooe.a);
        u54Var.a(jaf.class, zoe.a);
        u54Var.a(faf.class, toe.a);
        u54Var.a(pqe.class, nzd.a);
        u54Var.a(pte.class, n3e.a);
        u54Var.a(kte.class, j3e.a);
        u54Var.a(gte.class, d3e.a);
        u54Var.a(s1f.class, dce.a);
        u54Var.a(e2f.class, qce.a);
        u54Var.a(y1f.class, kce.a);
        u54Var.a(wnd.class, qud.a);
        u54Var.a(rnd.class, wud.a);
        u54Var.a(u2f.class, kde.a);
        u54Var.a(i3f.class, cfe.a);
        u54Var.a(y2f.class, qde.a);
        u54Var.a(d3f.class, vde.a);
        u54Var.a(dpd.class, nvd.a);
        u54Var.a(yod.class, svd.a);
        u54Var.a(c9f.class, one.a);
        u54Var.a(x8f.class, ine.a);
        u54Var.a(x9f.class, aoe.a);
        u54Var.a(aaf.class, koe.a);
        u54Var.a(q4f.class, tge.a);
        u54Var.a(n5f.class, lhe.a);
        u54Var.a(w4f.class, zge.a);
        u54Var.a(j5f.class, ghe.a);
        u54Var.a(fqd.class, bxd.a);
        u54Var.a(dqd.class, hxd.a);
        u54Var.a(cxe.class, z7e.a);
        u54Var.a(jwe.class, l7e.a);
        u54Var.a(k3f.class, hfe.a);
        u54Var.a(u3f.class, sfe.a);
        u54Var.a(o3f.class, lfe.a);
        u54Var.a(ppd.class, bwd.a);
        u54Var.a(hpd.class, fwd.a);
    }

    @Override
    public final void i0(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void i1(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j2() {
        byte b2 = this.a;
    }

    @Override
    public final void k(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final utb k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void l0(c6a c6aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(k97 k97Var) {
        byte b2 = this.a;
        return iq1.a(k97Var);
    }

    @Override
    public final vk0 n(String str, eg0 eg0Var, EnumMap enumMap) {
        x64 x64Var;
        int i;
        if (!str.isEmpty()) {
            if (eg0Var == eg0.d) {
                q54 q54Var = q54.a;
                if (enumMap.containsKey(q54Var)) {
                    x64Var = x64.valueOf(enumMap.get(q54Var).toString());
                } else {
                    x64Var = x64.L;
                }
                q54 q54Var2 = q54.c;
                if (enumMap.containsKey(q54Var2)) {
                    i = Integer.parseInt(enumMap.get(q54Var2).toString());
                } else {
                    i = 4;
                }
                wk0 wk0Var = (wk0) s54.b(str, x64Var, enumMap).f;
                if (wk0Var != null) {
                    int i2 = wk0Var.b;
                    int i3 = wk0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    vk0 vk0Var = new vk0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (wk0Var.e(i11, i9) == 1) {
                                vk0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return vk0Var;
                }
                fpb.b();
                return null;
            }
            eg6.h(eg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        eg6.i("Found empty contents");
        return null;
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        b33 b33Var = ll7.e;
        if (Log.isLoggable(b33Var.a, 6)) {
            String str = b33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p0(qd2 qd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void p1(h97 h97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(qd2 qd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int u3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void v(d31 d31Var, n21 n21Var, o21 o21Var, yw ywVar) {
        jxa jxaVar = new jxa(d31Var, d31.IN_OUT_OFFSET_Y, d31Var.getHeight());
        jxaVar.m.a(0.8f);
        jxaVar.m.b(400.0f);
        jxaVar.a(new lx0(o21Var, (byte) 2));
        jxaVar.b(new a31(ywVar, d31Var, (byte) 0));
        jxaVar.h();
        n21Var.run();
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(w3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        q11.u(qd2Var.getContext(), str);
    }

    @Override
    public final Object x(Uri uri, p93 p93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(p93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? qs5Var = new qs5(4);
                ?? qs5Var2 = new qs5(4);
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
                        G3(jsonReader, qs5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        F3(jsonReader, qs5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                ig9 f2 = qs5Var.f();
                if (!f2.isEmpty()) {
                    y9b y9bVar = new y9b(i, j, uri2, f2, qs5Var2.f());
                    jsonReader.close();
                    return y9bVar;
                }
                throw u48.c("PATHWAY-PRIORITY field is missing");
            }
            throw u48.c("Steering manifest JSON should be an object at root");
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
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(qd2 qd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int z1(int i, int i2, int i3) {
        return i / 2;
    }

    public lff(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void D3() {
    }

    private final void E3() {
    }

    private final void I2() {
    }

    private final void J2() {
    }

    private final void J3() {
    }

    private final void K3() {
    }

    private final void U() {
    }

    private final void W() {
    }

    private final void a2() {
    }

    private final void b2() {
    }

    private final void s() {
    }

    private final void y() {
    }

    private final void z3() {
    }

    @Override
    public final void finish() {
    }

    private final void A2(qd2 qd2Var) {
    }

    private final void B2(qd2 qd2Var) {
    }

    private final void B3(int i) {
    }

    private final void C(qd2 qd2Var) {
    }

    private final void C2(qd2 qd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D(qd2 qd2Var) {
    }

    private final void D2(qd2 qd2Var) {
    }

    private final void G0(qd2 qd2Var) {
    }

    private final void G1(qd2 qd2Var) {
    }

    private final void G2(qd2 qd2Var) {
    }

    private final void H2(qd2 qd2Var) {
    }

    private final void H3(k97 k97Var) {
    }

    private final void I(qd2 qd2Var) {
    }

    private final void I3(k97 k97Var) {
    }

    private final void K0(qd2 qd2Var) {
    }

    private final void L0(h97 h97Var) {
    }

    private final void N1(qd2 qd2Var) {
    }

    private final void O1(qd2 qd2Var) {
    }

    private final void P0(h97 h97Var) {
    }

    private final void P1(qd2 qd2Var) {
    }

    private final void Q(qd2 qd2Var) {
    }

    private final void Q0(qd2 qd2Var) {
    }

    private final void Q2(String str) {
    }

    private final void R2(String str) {
    }

    private final void T0(qd2 qd2Var) {
    }

    private final void W2(qd2 qd2Var) {
    }

    private final void X2(qd2 qd2Var) {
    }

    private final void Y0(qd2 qd2Var) {
    }

    private final void Z0(qd2 qd2Var) {
    }

    private final void a3(qd2 qd2Var) {
    }

    private final void b3(qd2 qd2Var) {
    }

    private final void c3(k97 k97Var) {
    }

    private final void d3(k97 k97Var) {
    }

    private final void e0(qd2 qd2Var) {
    }

    private final void e3(qd2 qd2Var) {
    }

    private final void f1(qd2 qd2Var) {
    }

    private final void f3(qd2 qd2Var) {
    }

    private final void g1(qd2 qd2Var) {
    }

    private final void h0(qd2 qd2Var) {
    }

    private final void i3(qd2 qd2Var) {
    }

    private final void j3(qd2 qd2Var) {
    }

    private final void s2(qd2 qd2Var) {
    }

    private final void t2(qd2 qd2Var) {
    }

    private final void u0(qd2 qd2Var) {
    }

    private final void y0(qd2 qd2Var) {
    }

    private final void y2(qd2 qd2Var) {
    }

    private final void z2(qd2 qd2Var) {
    }

    @Override
    public final void o(float f2) {
    }

    @Override
    public final void w(sh3 sh3Var) {
    }

    private final void D1(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void S2(qd2 qd2Var, long j) {
    }

    private final void T2(qd2 qd2Var, long j) {
    }

    private final void U0(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void V0(qd2 qd2Var, lr0 lr0Var) {
    }

    private final void X1(qd2 qd2Var, int i) {
    }

    private final void Y1(qd2 qd2Var, int i) {
    }

    private final void b1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void d1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g3(qd2 qd2Var, ga8 ga8Var) {
    }

    private final void h3(qd2 qd2Var, ga8 ga8Var) {
    }

    private final void l3(qd2 qd2Var, boolean z) {
    }

    private final void n3(qd2 qd2Var, boolean z) {
    }

    private final void o0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p3(qd2 qd2Var, boolean z) {
    }

    private final void q1(qd2 qd2Var, int i) {
    }

    private final void r(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r1(qd2 qd2Var, int i) {
    }

    private final void r3(qd2 qd2Var, boolean z) {
    }

    private final void s0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s1(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void u2(String str, String str2) {
    }

    private final void v2(String str, String str2) {
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
    }

    private final void D0(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void E0(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    private final void E2(qd2 qd2Var, float f2, float f3) {
    }

    private final void F2(qd2 qd2Var, float f2, float f3) {
    }

    private final void K2(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void L2(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y2(qd2 qd2Var, float f2, float f3) {
    }

    private final void Z2(qd2 qd2Var, float f2, float f3) {
    }

    private final void e2(qd2 qd2Var, float f2, float f3) {
    }

    private final void f2(qd2 qd2Var, float f2, float f3) {
    }

    private final void h1(qd2 qd2Var, int i, int i2) {
    }

    private final void j(qd2 qd2Var, float f2, float f3) {
    }

    private final void k1(qd2 qd2Var, int i, int i2) {
    }

    private final void l(qd2 qd2Var, float f2, float f3) {
    }

    private final void m3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void o3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void q3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void s3(qd2 qd2Var, boolean z, boolean z2) {
    }

    private final void w2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void x2(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M2(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void N2(qd2 qd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void P2(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void R1(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void W1(qd2 qd2Var, float f2, float f3, boolean z) {
    }

    private final void m2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void n2(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void U2(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V2(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void o2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void p2(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void r2(qd2 qd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void A0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void C0(qd2 qd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void x3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void y3(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
