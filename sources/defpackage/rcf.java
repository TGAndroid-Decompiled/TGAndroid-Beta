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
public final class rcf implements wr2, OnFailureListener, d8c, c67, k21, f2a, s30, m94, lp6, sc2, f9d, n19, r28, rk2 {
    public static rcf b;
    public final byte a;
    public static final rcf c = new rcf((byte) 1);
    public static final rcf d = new rcf((byte) 2);
    public static final rcf e = new rcf((byte) 3);
    public static final rcf f = new rcf((byte) 4);
    public static final rcf h = new rcf((byte) 5);
    public static final rcf n = new rcf((byte) 6);
    public static final rcf r = new rcf((byte) 7);
    public static final rcf s = new rcf((byte) 8);
    public static final rcf w = new rcf((byte) 9);
    public static final rcf x = new rcf((byte) 10);
    public static final rcf y = new rcf((byte) 11);
    public static final rcf E = new rcf((byte) 12);

    public rcf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, lr5 lr5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                i7b i7bVar = null;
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
                                    throw q28.c("The HOST string is present but empty");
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
                        i7bVar = new i7b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (i7bVar != null) {
                            lr5Var.c(new h7b(str, str2, i7bVar));
                            z = true;
                        } else {
                            throw q28.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw q28.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw q28.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw q28.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, lr5 lr5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    lr5Var.c(nextString);
                } else {
                    throw q28.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw q28.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (rcf.class) {
            if (b == null) {
                b = new rcf((byte) 0);
            }
        }
    }

    public static byte[] l3(or5 or5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(or5Var.size());
        Iterator<E> it = or5Var.iterator();
        while (it.hasNext()) {
            s53 s53Var = (s53) it.next();
            Bundle a = s53Var.a();
            Bitmap bitmap = s53Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                y1f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(s53.x, byteArrayOutputStream.toByteArray());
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

    public static md6 u3(ld6 ld6Var, dd ddVar) {
        IOException iOException = (IOException) ddVar.c;
        if (iOException instanceof nl5) {
            int i = ((nl5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!ld6Var.e) {
                    if (ld6Var.a(1)) {
                        return new md6(1, 300000L);
                    }
                    if (ld6Var.a(2)) {
                        return new md6(2, 60000L);
                    }
                    return null;
                } else if (ld6Var.a(2)) {
                    return new md6(2, 60000L);
                } else {
                    if (ld6Var.a(1)) {
                        return new md6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(dd ddVar) {
        for (Throwable th = (IOException) ddVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof q28) && !(th instanceof FileNotFoundException) && !(th instanceof kl5) && !(th instanceof vd6)) {
                if ((th instanceof q83) && ((q83) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((ddVar.b - 1) * 1000, 5000);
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
    public final void A(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1() {
        byte b2 = this.a;
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean D1(gm gmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean L(j57 j57Var) {
        return false;
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final si8 M1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N0(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void P(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(yc2 yc2Var, b88 b88Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final xv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0() {
        byte b2 = this.a;
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(z77 z77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final Object X(dn2 dn2Var) {
        switch (this.a) {
            case 1:
                Object f2 = dn2Var.f(new c59(o66.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(dn2Var.H(eed.class));
                x1f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, rx6.e);
                return new oge((Context) dn2Var.a(Context.class), (eed) arrayList.get(0));
        }
    }

    @Override
    public final void X0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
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
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        l21Var.setInOutOffset(l21Var.getMeasuredHeight());
        w52Var.accept(Float.valueOf(l21Var.getTranslationY()));
        uua uuaVar = new uua((Object) l21Var, l21.IN_OUT_OFFSET_Y, 0.0f);
        uuaVar.m.a(0.8f);
        uuaVar.m.b(400.0f);
        uuaVar.a(new j21(l21Var, gs0Var, (byte) 0));
        uuaVar.b(new i21(w52Var, l21Var, (byte) 1));
        uuaVar.h();
        v11Var.run();
    }

    @Override
    public final c7c c0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d2(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long e() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void e0(z77 z77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f0(u3a u3aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void g2() {
        byte b2 = this.a;
    }

    @Override
    public final Object mo14get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(hr8.a, new wa0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(hr8.c, new wa0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(yy9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(hr8.b, new wa0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= hr8.values().length) {
                            return new va0(obj, hashMap);
                        }
                        rmb.g("Not all priorities have been configured");
                        return null;
                    }
                    u5d.j("Null flags");
                    return null;
                }
                u5d.j("Null flags");
                return null;
            }
            u5d.j("Null flags");
            return null;
        }
        u5d.j("Null flags");
        return null;
    }

    @Override
    public final void h() {
        byte b2 = this.a;
    }

    @Override
    public final void h0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void i1(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void i2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    public final void j(u44 u44Var) {
        u44Var.a(pwe.class, t6e.a);
        u44Var.a(y6f.class, ble.a);
        u44Var.a(xwe.class, x6e.a);
        u44Var.a(bye.class, g7e.a);
        u44Var.a(mxe.class, c7e.a);
        u44Var.a(uxe.class, n7e.a);
        u44Var.a(pre.class, r1e.a);
        u44Var.a(lre.class, l1e.a);
        u44Var.a(que.class, m5e.a);
        u44Var.a(v5f.class, gje.a);
        u44Var.a(fre.class, e1e.a);
        u44Var.a(zqe.class, a1e.a);
        u44Var.a(qze.class, gae.a);
        u44Var.a(o9f.class, f4e.a);
        u44Var.a(cue.class, x4e.a);
        u44Var.a(lte.class, z3e.a);
        u44Var.a(wze.class, lae.a);
        u44Var.a(k5f.class, rie.a);
        u44Var.a(n5f.class, xie.a);
        u44Var.a(e5f.class, mie.a);
        u44Var.a(sye.class, p8e.a);
        u44Var.a(k9f.class, axd.a);
        u44Var.a(xye.class, v8e.a);
        u44Var.a(g1f.class, dde.a);
        u44Var.a(u1f.class, ude.a);
        u44Var.a(r1f.class, ode.a);
        u44Var.a(l1f.class, hde.a);
        u44Var.a(q3f.class, vfe.a);
        u44Var.a(u3f.class, age.a);
        u44Var.a(b4f.class, ahe.a);
        u44Var.a(y3f.class, tge.a);
        u44Var.a(mye.class, i8e.a);
        u44Var.a(g4f.class, ghe.a);
        u44Var.a(k4f.class, mhe.a);
        u44Var.a(o4f.class, she.a);
        u44Var.a(s4f.class, xhe.a);
        u44Var.a(b5f.class, eie.a);
        u44Var.a(x4f.class, iie.a);
        u44Var.a(n3f.class, xee.a);
        u44Var.a(wve.class, j6e.a);
        u44Var.a(g3f.class, hfe.a);
        u44Var.a(a3f.class, cfe.a);
        u44Var.a(h3f.class, nfe.a);
        u44Var.a(q5f.class, bje.a);
        u44Var.a(s7f.class, xme.a);
        u44Var.a(ape.class, vyd.a);
        u44Var.a(ooe.class, jyd.a);
        u44Var.a(ioe.class, dyd.a);
        u44Var.a(uoe.class, nyd.a);
        u44Var.a(jpe.class, ezd.a);
        u44Var.a(fpe.class, azd.a);
        u44Var.a(npe.class, hzd.a);
        u44Var.a(tpe.class, kzd.a);
        u44Var.a(ype.class, qzd.a);
        u44Var.a(dqe.class, wzd.a);
        u44Var.a(iqe.class, d0e.a);
        u44Var.a(wod.class, hwd.a);
        u44Var.a(ipd.class, qwd.a);
        u44Var.a(bpd.class, kwd.a);
        u44Var.a(mve.class, a6e.a);
        u44Var.a(tre.class, y1e.a);
        u44Var.a(ljd.class, rpd.a);
        u44Var.a(ijd.class, wpd.a);
        u44Var.a(cte.class, z2e.a);
        u44Var.a(dkd.class, aqd.a);
        u44Var.a(tjd.class, fqd.a);
        u44Var.a(lld.class, jsd.a);
        u44Var.a(gld.class, qsd.a);
        u44Var.a(rkd.class, jqd.a);
        u44Var.a(jkd.class, pqd.a);
        u44Var.a(fnd.class, std.a);
        u44Var.a(ymd.class, aud.a);
        u44Var.a(xnd.class, uud.a);
        u44Var.a(rnd.class, avd.a);
        u44Var.a(tod.class, xvd.a);
        u44Var.a(qod.class, bwd.a);
        u44Var.a(eod.class, dvd.a);
        u44Var.a(bod.class, jvd.a);
        u44Var.a(mod.class, pvd.a);
        u44Var.a(hod.class, svd.a);
        u44Var.a(t8f.class, xje.a);
        u44Var.a(v7f.class, e2e.a);
        u44Var.a(j8f.class, f8e.a);
        u44Var.a(f8f.class, z7e.a);
        u44Var.a(z7f.class, l4e.a);
        u44Var.a(p8f.class, rje.a);
        u44Var.a(m8f.class, mje.a);
        u44Var.a(w8f.class, cke.a);
        u44Var.a(d8f.class, r5e.a);
        u44Var.a(h9f.class, kne.a);
        u44Var.a(f9f.class, one.a);
        u44Var.a(z8f.class, ene.a);
        u44Var.a(z5f.class, kke.a);
        u44Var.a(hve.class, v5e.a);
        u44Var.a(awe.class, o6e.a);
        u44Var.a(boe.class, fxd.a);
        u44Var.a(gue.class, b5e.a);
        u44Var.a(sve.class, e6e.a);
        u44Var.a(gte.class, g3e.a);
        u44Var.a(lse.class, m2e.a);
        u44Var.a(sse.class, p2e.a);
        u44Var.a(ise.class, j2e.a);
        u44Var.a(yse.class, v2e.a);
        u44Var.a(iye.class, u7e.a);
        u44Var.a(cye.class, r7e.a);
        u44Var.a(fjd.class, opd.a);
        u44Var.a(j7f.class, vle.a);
        u44Var.a(p7f.class, gme.a);
        u44Var.a(m7f.class, ame.a);
        u44Var.a(wne.class, uwd.a);
        u44Var.a(wqe.class, t0e.a);
        u44Var.a(rqe.class, p0e.a);
        u44Var.a(nqe.class, j0e.a);
        u44Var.a(aze.class, k9e.a);
        u44Var.a(mze.class, x9e.a);
        u44Var.a(gze.class, r9e.a);
        u44Var.a(cld.class, wrd.a);
        u44Var.a(xkd.class, csd.a);
        u44Var.a(c0f.class, rae.a);
        u44Var.a(q0f.class, jce.a);
        u44Var.a(g0f.class, xae.a);
        u44Var.a(l0f.class, cbe.a);
        u44Var.a(jmd.class, usd.a);
        u44Var.a(emd.class, zsd.a);
        u44Var.a(j6f.class, vke.a);
        u44Var.a(e6f.class, pke.a);
        u44Var.a(e7f.class, hle.a);
        u44Var.a(h7f.class, rle.a);
        u44Var.a(y1f.class, aee.a);
        u44Var.a(v2f.class, see.a);
        u44Var.a(e2f.class, gee.a);
        u44Var.a(r2f.class, nee.a);
        u44Var.a(mnd.class, iud.a);
        u44Var.a(knd.class, oud.a);
        u44Var.a(kue.class, g5e.a);
        u44Var.a(qte.class, s4e.a);
        u44Var.a(s0f.class, oce.a);
        u44Var.a(c1f.class, zce.a);
        u44Var.a(w0f.class, sce.a);
        u44Var.a(vmd.class, itd.a);
        u44Var.a(nmd.class, mtd.a);
    }

    @Override
    public final void j0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(z3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void k0(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void l(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(z77 z77Var) {
        byte b2 = this.a;
        return pp1.a(z77Var);
    }

    @Override
    public final boolean m2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void o2() {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        d23 d23Var = ak7.e;
        if (Log.isLoggable(d23Var.b, 6)) {
            String str = d23Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final ck0 p(String str, lf0 lf0Var, EnumMap enumMap) {
        y54 y54Var;
        int i;
        if (!str.isEmpty()) {
            if (lf0Var == lf0.d) {
                q44 q44Var = q44.a;
                if (enumMap.containsKey(q44Var)) {
                    y54Var = y54.valueOf(enumMap.get(q44Var).toString());
                } else {
                    y54Var = y54.L;
                }
                q44 q44Var2 = q44.c;
                if (enumMap.containsKey(q44Var2)) {
                    i = Integer.parseInt(enumMap.get(q44Var2).toString());
                } else {
                    i = 4;
                }
                dk0 dk0Var = (dk0) s44.b(str, y54Var, enumMap).f;
                if (dk0Var != null) {
                    int i2 = dk0Var.b;
                    int i3 = dk0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    ck0 ck0Var = new ck0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (dk0Var.e(i11, i9) == 1) {
                                ck0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return ck0Var;
                }
                rmb.c();
                return null;
            }
            te6.h(lf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        te6.i("Found empty contents");
        return null;
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int p1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final hrb p2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q1(w77 w77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void r0(yc2 yc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void s0() {
        byte b2 = this.a;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(yc2 yc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        uua uuaVar = new uua(l21Var, l21.IN_OUT_OFFSET_Y, l21Var.getHeight());
        uuaVar.m.a(0.8f);
        uuaVar.m.b(400.0f);
        uuaVar.a(new tw0(w11Var, (byte) 2));
        uuaVar.b(new i21(fwVar, l21Var, (byte) 0));
        uuaVar.h();
        v11Var.run();
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final Object y(Uri uri, r83 r83Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(r83Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? gr5Var = new gr5(4);
                ?? gr5Var2 = new gr5(4);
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
                        J3(jsonReader, gr5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, gr5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                de9 f2 = gr5Var.f();
                if (!f2.isEmpty()) {
                    j7b j7bVar = new j7b(i, j, uri2, f2, gr5Var2.f());
                    jsonReader.close();
                    return j7bVar;
                }
                throw q28.c("PATHWAY-PRIORITY field is missing");
            }
            throw q28.c("Steering manifest JSON should be an object at root");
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
    public final void y1(yc2 yc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    public rcf(byte b2) {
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

    private final void b2() {
    }

    private final void g0() {
    }

    private final void w() {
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

    private final void A2(yc2 yc2Var) {
    }

    private final void B2(yc2 yc2Var) {
    }

    private final void C2(yc2 yc2Var) {
    }

    private final void D(yc2 yc2Var) {
    }

    private final void D2(yc2 yc2Var) {
    }

    private final void E2(yc2 yc2Var) {
    }

    private final void E3(int i) {
    }

    private final void F1(yc2 yc2Var) {
    }

    private final void F3(int i) {
    }

    private final void G1(yc2 yc2Var) {
    }

    private final void H0(yc2 yc2Var) {
    }

    private final void H1(yc2 yc2Var) {
    }

    private final void H2(yc2 yc2Var) {
    }

    private final void I(yc2 yc2Var) {
    }

    private final void I0(yc2 yc2Var) {
    }

    private final void I2(yc2 yc2Var) {
    }

    private final void J(yc2 yc2Var) {
    }

    private final void K0(w77 w77Var) {
    }

    private final void K1(yc2 yc2Var) {
    }

    private final void K3(z77 z77Var) {
    }

    private final void L3(z77 z77Var) {
    }

    private final void O0(w77 w77Var) {
    }

    private final void R0(yc2 yc2Var) {
    }

    private final void R2(String str) {
    }

    private final void S2(String str) {
    }

    private final void V(yc2 yc2Var) {
    }

    private final void W0(yc2 yc2Var) {
    }

    private final void X2(yc2 yc2Var) {
    }

    private final void Y2(yc2 yc2Var) {
    }

    private final void b3(yc2 yc2Var) {
    }

    private final void c1(yc2 yc2Var) {
    }

    private final void c3(yc2 yc2Var) {
    }

    private final void d1(yc2 yc2Var) {
    }

    private final void d3(z77 z77Var) {
    }

    private final void e3(z77 z77Var) {
    }

    private final void f3(yc2 yc2Var) {
    }

    private final void g1(yc2 yc2Var) {
    }

    private final void g3(yc2 yc2Var) {
    }

    private final void h1(yc2 yc2Var) {
    }

    private final void j3(yc2 yc2Var) {
    }

    private final void k3(yc2 yc2Var) {
    }

    private final void n0(yc2 yc2Var) {
    }

    private final void q0(yc2 yc2Var) {
    }

    private final void t2(yc2 yc2Var) {
    }

    private final void u2(yc2 yc2Var) {
    }

    private final void y0(yc2 yc2Var) {
    }

    private final void z0(yc2 yc2Var) {
    }

    private final void z2(yc2 yc2Var) {
    }

    @Override
    public final void C(tg3 tg3Var) {
    }

    @Override
    public final void k(float f2) {
    }

    private final void A1(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T1(yc2 yc2Var, int i) {
    }

    private final void T2(yc2 yc2Var, long j) {
    }

    private final void U2(yc2 yc2Var, long j) {
    }

    private final void V1(yc2 yc2Var, int i) {
    }

    private final void Y0(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void a1(yc2 yc2Var, tq0 tq0Var) {
    }

    private final void e1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void f1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(yc2 yc2Var, b88 b88Var) {
    }

    private final void i3(yc2 yc2Var, b88 b88Var) {
    }

    private final void m3(yc2 yc2Var, boolean z) {
    }

    private final void o3(yc2 yc2Var, boolean z) {
    }

    private final void q3(yc2 yc2Var, boolean z) {
    }

    private final void r(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s1(yc2 yc2Var, int i) {
    }

    private final void s3(yc2 yc2Var, boolean z) {
    }

    private final void u0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v1(yc2 yc2Var, int i) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void w2(String str, String str2) {
    }

    @Override
    public final void f(j57 j57Var, boolean z) {
    }

    private final void E0(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(yc2 yc2Var, float f2, float f3) {
    }

    private final void G0(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    private final void G2(yc2 yc2Var, float f2, float f3) {
    }

    private final void L2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(yc2 yc2Var, float f2, float f3) {
    }

    private final void a3(yc2 yc2Var, float f2, float f3) {
    }

    private final void c2(yc2 yc2Var, float f2, float f3) {
    }

    private final void e2(yc2 yc2Var, float f2, float f3) {
    }

    private final void j1(yc2 yc2Var, int i, int i2) {
    }

    private final void n(yc2 yc2Var, float f2, float f3) {
    }

    private final void n3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void o(yc2 yc2Var, float f2, float f3) {
    }

    private final void p3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void r1(yc2 yc2Var, int i, int i2) {
    }

    private final void r3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void t3(yc2 yc2Var, boolean z, boolean z2) {
    }

    private final void x2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(yc2 yc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void R1(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void S1(yc2 yc2Var, float f2, float f3, boolean z) {
    }

    private final void f2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void h2(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void j2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void k2(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(yc2 yc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void B0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void C0(yc2 yc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
