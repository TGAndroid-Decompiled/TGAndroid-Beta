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
public final class fff implements ks2, OnFailureListener, kac, h77, x21, c4a, g40, ga4, rq6, fd2, sbd, l39, p48, el2 {
    public static fff b;
    public final byte a;
    public static final fff c = new fff((byte) 1);
    public static final fff d = new fff((byte) 2);
    public static final fff e = new fff((byte) 3);
    public static final fff f = new fff((byte) 4);
    public static final fff h = new fff((byte) 5);
    public static final fff n = new fff((byte) 6);
    public static final fff r = new fff((byte) 7);
    public static final fff s = new fff((byte) 8);
    public static final fff w = new fff((byte) 9);
    public static final fff x = new fff((byte) 10);
    public static final fff y = new fff((byte) 11);
    public static final fff E = new fff((byte) 12);

    public fff(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, os5 os5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                o9b o9bVar = null;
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
                                    throw o48.c("The HOST string is present but empty");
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
                        o9bVar = new o9b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (o9bVar != null) {
                            os5Var.c(new n9b(str, str2, o9bVar));
                            z = true;
                        } else {
                            throw o48.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw o48.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw o48.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw o48.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, os5 os5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    os5Var.c(nextString);
                } else {
                    throw o48.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw o48.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (fff.class) {
            if (b == null) {
                b = new fff((byte) 0);
            }
        }
    }

    public static byte[] l3(rs5 rs5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(rs5Var.size());
        Iterator<E> it = rs5Var.iterator();
        while (it.hasNext()) {
            l63 l63Var = (l63) it.next();
            Bundle a = l63Var.a();
            Bitmap bitmap = l63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                q4f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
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

    public static se6 u3(re6 re6Var, md mdVar) {
        IOException iOException = (IOException) mdVar.c;
        if (iOException instanceof qm5) {
            int i = ((qm5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!re6Var.e) {
                    if (re6Var.a(1)) {
                        return new se6(1, 300000L);
                    }
                    if (re6Var.a(2)) {
                        return new se6(2, 60000L);
                    }
                    return null;
                } else if (re6Var.a(2)) {
                    return new se6(2, 60000L);
                } else {
                    if (re6Var.a(1)) {
                        return new se6(1, 300000L);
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
            if (!(th instanceof o48) && !(th instanceof FileNotFoundException) && !(th instanceof nm5) && !(th instanceof bf6)) {
                if ((th instanceof j93) && ((j93) th).a == 2008) {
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
    public final void A(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A1() {
        byte b2 = this.a;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void B0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(pm pmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void D(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        axa axaVar = new axa(y21Var, y21.IN_OUT_OFFSET_Y, y21Var.getHeight());
        axaVar.m.a(0.8f);
        axaVar.m.b(400.0f);
        axaVar.a(new gx0(j21Var, (byte) 2));
        axaVar.b(new v21(twVar, y21Var, (byte) 0));
        axaVar.h();
        i21Var.run();
    }

    @Override
    public final void D0(ld2 ld2Var) {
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
    public final void G(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final qk8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean L(o67 o67Var) {
        return false;
    }

    @Override
    public final void L0(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String N0(ld2 ld2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void N1(ld2 ld2Var, z98 z98Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void O0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void P(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Q(ld2 ld2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R0() {
        byte b2 = this.a;
    }

    @Override
    public final kw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean S1(e97 e97Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void T(e97 e97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(ld2 ld2Var) {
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
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = rn2Var.f(new c79(t76.class, Executor.class));
                f2.getClass();
                return new q74((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(rn2Var.G(sgd.class));
                n4f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, wy6.e);
                return new bje((Context) rn2Var.a(Context.class), (sgd) arrayList.get(0));
        }
    }

    @Override
    public final void X0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X1(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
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
    public final void b2(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, j62 j62Var) {
        y21Var.setInOutOffset(y21Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(y21Var.getTranslationY()));
        axa axaVar = new axa((Object) y21Var, y21.IN_OUT_OFFSET_Y, 0.0f);
        axaVar.m.a(0.8f);
        axaVar.m.b(400.0f);
        axaVar.a(new w21(y21Var, ts0Var, (byte) 0));
        axaVar.b(new v21(j62Var, y21Var, (byte) 1));
        axaVar.h();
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
    public final void d0(e97 e97Var) {
        byte b2 = this.a;
    }

    @Override
    public final long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final j9c e0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e2() {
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
    public final void g1(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void g2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo4get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(gt8.a, new kb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(gt8.c, new kb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(v0a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(gt8.b, new kb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= gt8.values().length) {
                            return new jb0(obj, hashMap);
                        }
                        xob.c("Not all priorities have been configured");
                        return null;
                    }
                    b8d.i("Null flags");
                    return null;
                }
                b8d.i("Null flags");
                return null;
            }
            b8d.i("Null flags");
            return null;
        }
        b8d.i("Null flags");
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
    public final void i1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    public final void j(q54 q54Var) {
        q54Var.a(dze.class, h9e.a);
        q54Var.a(m9f.class, one.a);
        q54Var.a(lze.class, l9e.a);
        q54Var.a(p0f.class, u9e.a);
        q54Var.a(a0f.class, q9e.a);
        q54Var.a(i0f.class, bae.a);
        q54Var.a(due.class, g4e.a);
        q54Var.a(zte.class, a4e.a);
        q54Var.a(exe.class, a8e.a);
        q54Var.a(j8f.class, tle.a);
        q54Var.a(tte.class, t3e.a);
        q54Var.a(nte.class, p3e.a);
        q54Var.a(e2f.class, uce.a);
        q54Var.a(ccf.class, t6e.a);
        q54Var.a(qwe.class, l7e.a);
        q54Var.a(zve.class, n6e.a);
        q54Var.a(k2f.class, zce.a);
        q54Var.a(y7f.class, ele.a);
        q54Var.a(b8f.class, kle.a);
        q54Var.a(t7f.class, zke.a);
        q54Var.a(g1f.class, dbe.a);
        q54Var.a(ybf.class, pzd.a);
        q54Var.a(l1f.class, jbe.a);
        q54Var.a(u3f.class, rfe.a);
        q54Var.a(i4f.class, ige.a);
        q54Var.a(f4f.class, cge.a);
        q54Var.a(z3f.class, vfe.a);
        q54Var.a(e6f.class, jie.a);
        q54Var.a(i6f.class, oie.a);
        q54Var.a(p6f.class, nje.a);
        q54Var.a(m6f.class, gje.a);
        q54Var.a(a1f.class, wae.a);
        q54Var.a(u6f.class, tje.a);
        q54Var.a(z6f.class, zje.a);
        q54Var.a(c7f.class, fke.a);
        q54Var.a(g7f.class, kke.a);
        q54Var.a(p7f.class, rke.a);
        q54Var.a(l7f.class, vke.a);
        q54Var.a(b6f.class, lhe.a);
        q54Var.a(kye.class, x8e.a);
        q54Var.a(u5f.class, vhe.a);
        q54Var.a(o5f.class, qhe.a);
        q54Var.a(v5f.class, bie.a);
        q54Var.a(f8f.class, ole.a);
        q54Var.a(gaf.class, lpe.a);
        q54Var.a(ore.class, k1e.a);
        q54Var.a(cre.class, y0e.a);
        q54Var.a(wqe.class, s0e.a);
        q54Var.a(ire.class, c1e.a);
        q54Var.a(xre.class, t1e.a);
        q54Var.a(tre.class, p1e.a);
        q54Var.a(bse.class, w1e.a);
        q54Var.a(hse.class, z1e.a);
        q54Var.a(mse.class, f2e.a);
        q54Var.a(rse.class, l2e.a);
        q54Var.a(wse.class, s2e.a);
        q54Var.a(lrd.class, vyd.a);
        q54Var.a(xrd.class, fzd.a);
        q54Var.a(qrd.class, zyd.a);
        q54Var.a(aye.class, o8e.a);
        q54Var.a(hue.class, n4e.a);
        q54Var.a(amd.class, gsd.a);
        q54Var.a(xld.class, lsd.a);
        q54Var.a(qve.class, o5e.a);
        q54Var.a(smd.class, psd.a);
        q54Var.a(imd.class, usd.a);
        q54Var.a(aod.class, yud.a);
        q54Var.a(vnd.class, evd.a);
        q54Var.a(gnd.class, ysd.a);
        q54Var.a(ymd.class, etd.a);
        q54Var.a(upd.class, gwd.a);
        q54Var.a(npd.class, owd.a);
        q54Var.a(mqd.class, ixd.a);
        q54Var.a(gqd.class, oxd.a);
        q54Var.a(ird.class, lyd.a);
        q54Var.a(frd.class, pyd.a);
        q54Var.a(tqd.class, rxd.a);
        q54Var.a(qqd.class, xxd.a);
        q54Var.a(brd.class, dyd.a);
        q54Var.a(wqd.class, gyd.a);
        q54Var.a(hbf.class, kme.a);
        q54Var.a(jaf.class, t4e.a);
        q54Var.a(xaf.class, tae.a);
        q54Var.a(uaf.class, nae.a);
        q54Var.a(naf.class, z6e.a);
        q54Var.a(dbf.class, eme.a);
        q54Var.a(abf.class, zle.a);
        q54Var.a(kbf.class, pme.a);
        q54Var.a(raf.class, f8e.a);
        q54Var.a(vbf.class, ype.a);
        q54Var.a(tbf.class, cqe.a);
        q54Var.a(nbf.class, spe.a);
        q54Var.a(n8f.class, xme.a);
        q54Var.a(vxe.class, j8e.a);
        q54Var.a(oye.class, c9e.a);
        q54Var.a(pqe.class, uzd.a);
        q54Var.a(uwe.class, p7e.a);
        q54Var.a(gye.class, s8e.a);
        q54Var.a(uve.class, v5e.a);
        q54Var.a(zue.class, b5e.a);
        q54Var.a(gve.class, e5e.a);
        q54Var.a(wue.class, y4e.a);
        q54Var.a(mve.class, k5e.a);
        q54Var.a(w0f.class, iae.a);
        q54Var.a(q0f.class, fae.a);
        q54Var.a(tld.class, dsd.a);
        q54Var.a(x9f.class, ioe.a);
        q54Var.a(daf.class, toe.a);
        q54Var.a(aaf.class, noe.a);
        q54Var.a(kqe.class, jzd.a);
        q54Var.a(kte.class, i3e.a);
        q54Var.a(fte.class, e3e.a);
        q54Var.a(bte.class, y2e.a);
        q54Var.a(o1f.class, ybe.a);
        q54Var.a(a2f.class, lce.a);
        q54Var.a(u1f.class, fce.a);
        q54Var.a(rnd.class, lud.a);
        q54Var.a(mnd.class, rud.a);
        q54Var.a(q2f.class, fde.a);
        q54Var.a(e3f.class, xee.a);
        q54Var.a(u2f.class, lde.a);
        q54Var.a(z2f.class, qde.a);
        q54Var.a(yod.class, ivd.a);
        q54Var.a(tod.class, nvd.a);
        q54Var.a(x8f.class, ine.a);
        q54Var.a(s8f.class, cne.a);
        q54Var.a(s9f.class, une.a);
        q54Var.a(v9f.class, eoe.a);
        q54Var.a(m4f.class, oge.a);
        q54Var.a(j5f.class, ghe.a);
        q54Var.a(s4f.class, uge.a);
        q54Var.a(f5f.class, bhe.a);
        q54Var.a(bqd.class, wwd.a);
        q54Var.a(zpd.class, cxd.a);
        q54Var.a(ywe.class, u7e.a);
        q54Var.a(ewe.class, g7e.a);
        q54Var.a(g3f.class, cfe.a);
        q54Var.a(q3f.class, nfe.a);
        q54Var.a(k3f.class, gfe.a);
        q54Var.a(kpd.class, wvd.a);
        q54Var.a(cpd.class, awd.a);
    }

    @Override
    public final void j0(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(e97 e97Var) {
        byte b2 = this.a;
        return cq1.a(e97Var);
    }

    @Override
    public final boolean k2(int i) {
        byte b2 = this.a;
        return false;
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
    public final boolean l1(ld2 ld2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void m0(s5a s5aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m1(ld2 ld2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void m2() {
        byte b2 = this.a;
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final ntb n2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final qk0 o(String str, zf0 zf0Var, EnumMap enumMap) {
        t64 t64Var;
        int i;
        if (!str.isEmpty()) {
            if (zf0Var == zf0.d) {
                m54 m54Var = m54.a;
                if (enumMap.containsKey(m54Var)) {
                    t64Var = t64.valueOf(enumMap.get(m54Var).toString());
                } else {
                    t64Var = t64.L;
                }
                m54 m54Var2 = m54.c;
                if (enumMap.containsKey(m54Var2)) {
                    i = Integer.parseInt(enumMap.get(m54Var2).toString());
                } else {
                    i = 4;
                }
                rk0 rk0Var = (rk0) o54.b(str, t64Var, enumMap).f;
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
                xob.b();
                return null;
            }
            zf6.h(zf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        zf6.i("Found empty contents");
        return null;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void o1(b97 b97Var) {
        byte b2 = this.a;
    }

    @Override
    public final void o2(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        w23 w23Var = fl7.e;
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
    public final int p1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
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
    public final void r1(ld2 ld2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(ld2 ld2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u(ld2 ld2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean v0(ld2 ld2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l11.u(ld2Var.getContext(), str);
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void w1(ld2 ld2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object y(Uri uri, k93 k93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(k93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? js5Var = new js5(4);
                ?? js5Var2 = new js5(4);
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
                        J3(jsonReader, js5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, js5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                yf9 f2 = js5Var.f();
                if (!f2.isEmpty()) {
                    p9b p9bVar = new p9b(i, j, uri2, f2, js5Var2.f());
                    jsonReader.close();
                    return p9bVar;
                }
                throw o48.c("PATHWAY-PRIORITY field is missing");
            }
            throw o48.c("Steering manifest JSON should be an object at root");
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
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
        byte b2 = this.a;
    }

    public fff(byte b2) {
        this.a = b2;
    }

    private final void C3() {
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

    private final void a2() {
    }

    private final void b0() {
    }

    private final void c2() {
    }

    private final void f0() {
    }

    private final void s() {
    }

    private final void w() {
    }

    private final void x3() {
    }

    private final void y3() {
    }

    @Override
    public final void finish() {
    }

    private final void A0(ld2 ld2Var) {
    }

    private final void A2(ld2 ld2Var) {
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

    private final void F1(ld2 ld2Var) {
    }

    private final void F3(int i) {
    }

    private final void H2(ld2 ld2Var) {
    }

    private final void I(ld2 ld2Var) {
    }

    private final void I0(ld2 ld2Var) {
    }

    private final void I1(ld2 ld2Var) {
    }

    private final void I2(ld2 ld2Var) {
    }

    private final void J(ld2 ld2Var) {
    }

    private final void K3(e97 e97Var) {
    }

    private final void L3(e97 e97Var) {
    }

    private final void M0(ld2 ld2Var) {
    }

    private final void P0(b97 b97Var) {
    }

    private final void P1(ld2 ld2Var) {
    }

    private final void Q1(ld2 ld2Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(b97 b97Var) {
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

    private final void d3(e97 e97Var) {
    }

    private final void e3(e97 e97Var) {
    }

    private final void f3(ld2 ld2Var) {
    }

    private final void g3(ld2 ld2Var) {
    }

    private final void h1(ld2 ld2Var) {
    }

    private final void j3(ld2 ld2Var) {
    }

    private final void k3(ld2 ld2Var) {
    }

    private final void n1(ld2 ld2Var) {
    }

    private final void p0(ld2 ld2Var) {
    }

    private final void t2(ld2 ld2Var) {
    }

    private final void u0(ld2 ld2Var) {
    }

    private final void u2(ld2 ld2Var) {
    }

    private final void x(ld2 ld2Var) {
    }

    private final void z0(ld2 ld2Var) {
    }

    private final void z2(ld2 ld2Var) {
    }

    @Override
    public final void C(mh3 mh3Var) {
    }

    @Override
    public final void v(float f2) {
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

    private final void Y0(ld2 ld2Var, gr0 gr0Var) {
    }

    private final void Y1(ld2 ld2Var, int i) {
    }

    private final void Z1(ld2 ld2Var, int i) {
    }

    private final void a1(ld2 ld2Var, gr0 gr0Var) {
    }

    private final void e1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void f1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(ld2 ld2Var, z98 z98Var) {
    }

    private final void i3(ld2 ld2Var, z98 z98Var) {
    }

    private final void m3(ld2 ld2Var, boolean z) {
    }

    private final void n(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o3(ld2 ld2Var, boolean z) {
    }

    private final void q(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void q3(ld2 ld2Var, boolean z) {
    }

    private final void s3(ld2 ld2Var, boolean z) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void w2(String str, String str2) {
    }

    private final void x0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void y1(ld2 ld2Var, int i) {
    }

    @Override
    public final void f(o67 o67Var, boolean z) {
    }

    private final void F0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(ld2 ld2Var, float f2, float f3) {
    }

    private final void G0(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    private final void G2(ld2 ld2Var, float f2, float f3) {
    }

    private final void L2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(ld2 ld2Var, float f2, float f3) {
    }

    private final void a3(ld2 ld2Var, float f2, float f3) {
    }

    private final void d2(ld2 ld2Var, float f2, float f3) {
    }

    private final void f2(ld2 ld2Var, float f2, float f3) {
    }

    private final void k(ld2 ld2Var, float f2, float f3) {
    }

    private final void m(ld2 ld2Var, float f2, float f3) {
    }

    private final void n3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void p3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void q1(ld2 ld2Var, int i, int i2) {
    }

    private final void r3(ld2 ld2Var, boolean z, boolean z2) {
    }

    private final void t1(ld2 ld2Var, int i, int i2) {
    }

    private final void t3(ld2 ld2Var, boolean z, boolean z2) {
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

    private final void R1(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void T1(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    private final void h2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void i2(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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

    private final void C0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
