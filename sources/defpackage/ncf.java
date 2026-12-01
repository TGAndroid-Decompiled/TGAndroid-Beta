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
public final class ncf implements wr2, OnFailureListener, y7c, c67, k21, b2a, s30, m94, lp6, sc2, b9d, j19, n28, rk2 {
    public static ncf b;
    public final byte a;
    public static final ncf c = new ncf((byte) 1);
    public static final ncf d = new ncf((byte) 2);
    public static final ncf e = new ncf((byte) 3);
    public static final ncf f = new ncf((byte) 4);
    public static final ncf h = new ncf((byte) 5);
    public static final ncf n = new ncf((byte) 6);
    public static final ncf r = new ncf((byte) 7);
    public static final ncf s = new ncf((byte) 8);
    public static final ncf w = new ncf((byte) 9);
    public static final ncf x = new ncf((byte) 10);
    public static final ncf y = new ncf((byte) 11);
    public static final ncf E = new ncf((byte) 12);

    public ncf(Context context) {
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
                e7b e7bVar = null;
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
                                    throw m28.c("The HOST string is present but empty");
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
                        e7bVar = new e7b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (e7bVar != null) {
                            lr5Var.c(new d7b(str, str2, e7bVar));
                            z = true;
                        } else {
                            throw m28.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw m28.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw m28.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw m28.c("The PATHWAY-CLONES array is present but empty");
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
                    throw m28.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw m28.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (ncf.class) {
            if (b == null) {
                b = new ncf((byte) 0);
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
                u1f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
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
            if (!(th instanceof m28) && !(th instanceof FileNotFoundException) && !(th instanceof kl5) && !(th instanceof vd6)) {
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
    public final oi8 M1() {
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
    public final void P1(yc2 yc2Var, x78 x78Var) {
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
                Object f2 = dn2Var.f(new x49(o66.class, Executor.class));
                f2.getClass();
                return new v64((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(dn2Var.H(aed.class));
                t1f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, rx6.e);
                return new kge((Context) dn2Var.a(Context.class), (aed) arrayList.get(0));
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
        qua quaVar = new qua((Object) l21Var, l21.IN_OUT_OFFSET_Y, 0.0f);
        quaVar.m.a(0.8f);
        quaVar.m.b(400.0f);
        quaVar.a(new j21(l21Var, gs0Var, (byte) 0));
        quaVar.b(new i21(w52Var, l21Var, (byte) 1));
        quaVar.h();
        v11Var.run();
    }

    @Override
    public final x6c c0(int i, int i2) {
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
    public final void f0(q3a q3aVar) {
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
            hashMap.put(dr8.a, new wa0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(dr8.c, new wa0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(uy9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(dr8.b, new wa0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= dr8.values().length) {
                            return new va0(obj, hashMap);
                        }
                        nmb.g("Not all priorities have been configured");
                        return null;
                    }
                    p5d.j("Null flags");
                    return null;
                }
                p5d.j("Null flags");
                return null;
            }
            p5d.j("Null flags");
            return null;
        }
        p5d.j("Null flags");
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
        u44Var.a(lwe.class, p6e.a);
        u44Var.a(u6f.class, xke.a);
        u44Var.a(twe.class, t6e.a);
        u44Var.a(xxe.class, c7e.a);
        u44Var.a(ixe.class, y6e.a);
        u44Var.a(qxe.class, j7e.a);
        u44Var.a(lre.class, n1e.a);
        u44Var.a(hre.class, h1e.a);
        u44Var.a(mue.class, i5e.a);
        u44Var.a(r5f.class, cje.a);
        u44Var.a(bre.class, a1e.a);
        u44Var.a(vqe.class, w0e.a);
        u44Var.a(mze.class, cae.a);
        u44Var.a(k9f.class, b4e.a);
        u44Var.a(yte.class, t4e.a);
        u44Var.a(hte.class, v3e.a);
        u44Var.a(sze.class, hae.a);
        u44Var.a(g5f.class, nie.a);
        u44Var.a(j5f.class, tie.a);
        u44Var.a(a5f.class, iie.a);
        u44Var.a(oye.class, l8e.a);
        u44Var.a(g9f.class, wwd.a);
        u44Var.a(tye.class, r8e.a);
        u44Var.a(c1f.class, zce.a);
        u44Var.a(q1f.class, qde.a);
        u44Var.a(n1f.class, kde.a);
        u44Var.a(h1f.class, dde.a);
        u44Var.a(m3f.class, rfe.a);
        u44Var.a(q3f.class, wfe.a);
        u44Var.a(x3f.class, wge.a);
        u44Var.a(u3f.class, pge.a);
        u44Var.a(iye.class, e8e.a);
        u44Var.a(c4f.class, che.a);
        u44Var.a(g4f.class, ihe.a);
        u44Var.a(k4f.class, ohe.a);
        u44Var.a(o4f.class, the.a);
        u44Var.a(x4f.class, aie.a);
        u44Var.a(t4f.class, eie.a);
        u44Var.a(j3f.class, tee.a);
        u44Var.a(sve.class, f6e.a);
        u44Var.a(c3f.class, dfe.a);
        u44Var.a(w2f.class, yee.a);
        u44Var.a(d3f.class, jfe.a);
        u44Var.a(m5f.class, xie.a);
        u44Var.a(o7f.class, tme.a);
        u44Var.a(woe.class, ryd.a);
        u44Var.a(koe.class, fyd.a);
        u44Var.a(eoe.class, zxd.a);
        u44Var.a(qoe.class, jyd.a);
        u44Var.a(fpe.class, azd.a);
        u44Var.a(bpe.class, wyd.a);
        u44Var.a(jpe.class, dzd.a);
        u44Var.a(ppe.class, gzd.a);
        u44Var.a(upe.class, mzd.a);
        u44Var.a(zpe.class, szd.a);
        u44Var.a(eqe.class, zzd.a);
        u44Var.a(sod.class, dwd.a);
        u44Var.a(epd.class, mwd.a);
        u44Var.a(xod.class, gwd.a);
        u44Var.a(ive.class, w5e.a);
        u44Var.a(pre.class, u1e.a);
        u44Var.a(hjd.class, npd.a);
        u44Var.a(ejd.class, spd.a);
        u44Var.a(yse.class, v2e.a);
        u44Var.a(zjd.class, wpd.a);
        u44Var.a(pjd.class, bqd.a);
        u44Var.a(hld.class, fsd.a);
        u44Var.a(cld.class, msd.a);
        u44Var.a(nkd.class, fqd.a);
        u44Var.a(fkd.class, lqd.a);
        u44Var.a(bnd.class, otd.a);
        u44Var.a(umd.class, wtd.a);
        u44Var.a(tnd.class, qud.a);
        u44Var.a(nnd.class, wud.a);
        u44Var.a(pod.class, tvd.a);
        u44Var.a(mod.class, xvd.a);
        u44Var.a(aod.class, zud.a);
        u44Var.a(xnd.class, fvd.a);
        u44Var.a(iod.class, lvd.a);
        u44Var.a(dod.class, ovd.a);
        u44Var.a(p8f.class, tje.a);
        u44Var.a(r7f.class, a2e.a);
        u44Var.a(f8f.class, b8e.a);
        u44Var.a(b8f.class, v7e.a);
        u44Var.a(v7f.class, h4e.a);
        u44Var.a(l8f.class, nje.a);
        u44Var.a(i8f.class, ije.a);
        u44Var.a(s8f.class, yje.a);
        u44Var.a(z7f.class, n5e.a);
        u44Var.a(d9f.class, gne.a);
        u44Var.a(b9f.class, kne.a);
        u44Var.a(v8f.class, ane.a);
        u44Var.a(v5f.class, gke.a);
        u44Var.a(dve.class, r5e.a);
        u44Var.a(wve.class, k6e.a);
        u44Var.a(xne.class, bxd.a);
        u44Var.a(cue.class, x4e.a);
        u44Var.a(ove.class, a6e.a);
        u44Var.a(cte.class, c3e.a);
        u44Var.a(hse.class, i2e.a);
        u44Var.a(ose.class, l2e.a);
        u44Var.a(ese.class, f2e.a);
        u44Var.a(use.class, r2e.a);
        u44Var.a(eye.class, q7e.a);
        u44Var.a(yxe.class, n7e.a);
        u44Var.a(bjd.class, kpd.a);
        u44Var.a(f7f.class, rle.a);
        u44Var.a(l7f.class, cme.a);
        u44Var.a(i7f.class, wle.a);
        u44Var.a(sne.class, qwd.a);
        u44Var.a(sqe.class, p0e.a);
        u44Var.a(nqe.class, l0e.a);
        u44Var.a(jqe.class, f0e.a);
        u44Var.a(wye.class, g9e.a);
        u44Var.a(ize.class, t9e.a);
        u44Var.a(cze.class, n9e.a);
        u44Var.a(ykd.class, srd.a);
        u44Var.a(tkd.class, yrd.a);
        u44Var.a(yze.class, nae.a);
        u44Var.a(m0f.class, fce.a);
        u44Var.a(c0f.class, tae.a);
        u44Var.a(h0f.class, yae.a);
        u44Var.a(fmd.class, qsd.a);
        u44Var.a(amd.class, vsd.a);
        u44Var.a(f6f.class, rke.a);
        u44Var.a(a6f.class, lke.a);
        u44Var.a(a7f.class, dle.a);
        u44Var.a(d7f.class, nle.a);
        u44Var.a(u1f.class, wde.a);
        u44Var.a(r2f.class, oee.a);
        u44Var.a(a2f.class, cee.a);
        u44Var.a(n2f.class, jee.a);
        u44Var.a(ind.class, eud.a);
        u44Var.a(gnd.class, kud.a);
        u44Var.a(gue.class, c5e.a);
        u44Var.a(mte.class, o4e.a);
        u44Var.a(o0f.class, kce.a);
        u44Var.a(y0f.class, vce.a);
        u44Var.a(s0f.class, oce.a);
        u44Var.a(rmd.class, etd.a);
        u44Var.a(jmd.class, itd.a);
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
        d23 d23Var = zj7.e;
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
                nmb.c();
                return null;
            }
            te6.h(lf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        te6.j("Found empty contents");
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
    public final crb p2() {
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
        qua quaVar = new qua(l21Var, l21.IN_OUT_OFFSET_Y, l21Var.getHeight());
        quaVar.m.a(0.8f);
        quaVar.m.b(400.0f);
        quaVar.a(new tw0(w11Var, (byte) 2));
        quaVar.b(new i21(fwVar, l21Var, (byte) 0));
        quaVar.h();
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
                zd9 f2 = gr5Var.f();
                if (!f2.isEmpty()) {
                    f7b f7bVar = new f7b(i, j, uri2, f2, gr5Var2.f());
                    jsonReader.close();
                    return f7bVar;
                }
                throw m28.c("PATHWAY-PRIORITY field is missing");
            }
            throw m28.c("Steering manifest JSON should be an object at root");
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

    public ncf(byte b2) {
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

    private final void h3(yc2 yc2Var, x78 x78Var) {
    }

    private final void i3(yc2 yc2Var, x78 x78Var) {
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
