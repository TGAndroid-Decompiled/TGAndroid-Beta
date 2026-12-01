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
public final class qcf implements wr2, OnFailureListener, b8c, d67, k21, e2a, s30, n94, mp6, sc2, e9d, m19, q28, rk2 {
    public static qcf b;
    public final byte a;
    public static final qcf c = new qcf((byte) 1);
    public static final qcf d = new qcf((byte) 2);
    public static final qcf e = new qcf((byte) 3);
    public static final qcf f = new qcf((byte) 4);
    public static final qcf h = new qcf((byte) 5);
    public static final qcf n = new qcf((byte) 6);
    public static final qcf r = new qcf((byte) 7);
    public static final qcf s = new qcf((byte) 8);
    public static final qcf w = new qcf((byte) 9);
    public static final qcf x = new qcf((byte) 10);
    public static final qcf y = new qcf((byte) 11);
    public static final qcf E = new qcf((byte) 12);

    public qcf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, mr5 mr5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                h7b h7bVar = null;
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
                                    throw p28.c("The HOST string is present but empty");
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
                        h7bVar = new h7b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (h7bVar != null) {
                            mr5Var.c(new g7b(str, str2, h7bVar));
                            z = true;
                        } else {
                            throw p28.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw p28.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw p28.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw p28.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, mr5 mr5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    mr5Var.c(nextString);
                } else {
                    throw p28.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw p28.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (qcf.class) {
            if (b == null) {
                b = new qcf((byte) 0);
            }
        }
    }

    public static byte[] l3(pr5 pr5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(pr5Var.size());
        Iterator<E> it = pr5Var.iterator();
        while (it.hasNext()) {
            s53 s53Var = (s53) it.next();
            Bundle a = s53Var.a();
            Bitmap bitmap = s53Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                x1f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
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

    public static nd6 u3(md6 md6Var, dd ddVar) {
        IOException iOException = (IOException) ddVar.c;
        if (iOException instanceof ol5) {
            int i = ((ol5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!md6Var.e) {
                    if (md6Var.a(1)) {
                        return new nd6(1, 300000L);
                    }
                    if (md6Var.a(2)) {
                        return new nd6(2, 60000L);
                    }
                    return null;
                } else if (md6Var.a(2)) {
                    return new nd6(2, 60000L);
                } else {
                    if (md6Var.a(1)) {
                        return new nd6(1, 300000L);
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
            if (!(th instanceof p28) && !(th instanceof FileNotFoundException) && !(th instanceof ll5) && !(th instanceof wd6)) {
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
    public final boolean L(k57 k57Var) {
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
    public final ri8 M1() {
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
    public final void P1(yc2 yc2Var, a88 a88Var) {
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
    public final void T(a87 a87Var) {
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
    public final boolean U1(a87 a87Var) {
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
                Object f2 = dn2Var.f(new a59(p66.class, Executor.class));
                f2.getClass();
                return new w64((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(dn2Var.H(ded.class));
                w1f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, sx6.e);
                return new nge((Context) dn2Var.a(Context.class), (ded) arrayList.get(0));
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
        tua tuaVar = new tua((Object) l21Var, l21.IN_OUT_OFFSET_Y, 0.0f);
        tuaVar.m.a(0.8f);
        tuaVar.m.b(400.0f);
        tuaVar.a(new j21(l21Var, gs0Var, (byte) 0));
        tuaVar.b(new i21(w52Var, l21Var, (byte) 1));
        tuaVar.h();
        v11Var.run();
    }

    @Override
    public final a7c c0(int i, int i2) {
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
    public final void e0(a87 a87Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f0(t3a t3aVar) {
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
    public final Object mo15get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(gr8.a, new wa0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(gr8.c, new wa0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(xy9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(gr8.b, new wa0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= gr8.values().length) {
                            return new va0(obj, hashMap);
                        }
                        qmb.g("Not all priorities have been configured");
                        return null;
                    }
                    s5d.j("Null flags");
                    return null;
                }
                s5d.j("Null flags");
                return null;
            }
            s5d.j("Null flags");
            return null;
        }
        s5d.j("Null flags");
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

    public final void j(v44 v44Var) {
        v44Var.a(owe.class, s6e.a);
        v44Var.a(x6f.class, ale.a);
        v44Var.a(wwe.class, w6e.a);
        v44Var.a(aye.class, f7e.a);
        v44Var.a(lxe.class, b7e.a);
        v44Var.a(txe.class, m7e.a);
        v44Var.a(ore.class, q1e.a);
        v44Var.a(kre.class, k1e.a);
        v44Var.a(pue.class, l5e.a);
        v44Var.a(u5f.class, fje.a);
        v44Var.a(ere.class, d1e.a);
        v44Var.a(yqe.class, z0e.a);
        v44Var.a(pze.class, fae.a);
        v44Var.a(n9f.class, e4e.a);
        v44Var.a(bue.class, w4e.a);
        v44Var.a(kte.class, y3e.a);
        v44Var.a(vze.class, kae.a);
        v44Var.a(j5f.class, qie.a);
        v44Var.a(m5f.class, wie.a);
        v44Var.a(d5f.class, lie.a);
        v44Var.a(rye.class, o8e.a);
        v44Var.a(j9f.class, zwd.a);
        v44Var.a(wye.class, u8e.a);
        v44Var.a(f1f.class, cde.a);
        v44Var.a(t1f.class, tde.a);
        v44Var.a(q1f.class, nde.a);
        v44Var.a(k1f.class, gde.a);
        v44Var.a(p3f.class, ufe.a);
        v44Var.a(t3f.class, zfe.a);
        v44Var.a(a4f.class, zge.a);
        v44Var.a(x3f.class, sge.a);
        v44Var.a(lye.class, h8e.a);
        v44Var.a(f4f.class, fhe.a);
        v44Var.a(j4f.class, lhe.a);
        v44Var.a(n4f.class, rhe.a);
        v44Var.a(r4f.class, whe.a);
        v44Var.a(a5f.class, die.a);
        v44Var.a(w4f.class, hie.a);
        v44Var.a(m3f.class, wee.a);
        v44Var.a(vve.class, i6e.a);
        v44Var.a(f3f.class, gfe.a);
        v44Var.a(z2f.class, bfe.a);
        v44Var.a(g3f.class, mfe.a);
        v44Var.a(p5f.class, aje.a);
        v44Var.a(r7f.class, wme.a);
        v44Var.a(zoe.class, uyd.a);
        v44Var.a(noe.class, iyd.a);
        v44Var.a(hoe.class, cyd.a);
        v44Var.a(toe.class, myd.a);
        v44Var.a(ipe.class, dzd.a);
        v44Var.a(epe.class, zyd.a);
        v44Var.a(mpe.class, gzd.a);
        v44Var.a(spe.class, jzd.a);
        v44Var.a(xpe.class, pzd.a);
        v44Var.a(cqe.class, vzd.a);
        v44Var.a(hqe.class, c0e.a);
        v44Var.a(vod.class, gwd.a);
        v44Var.a(hpd.class, pwd.a);
        v44Var.a(apd.class, jwd.a);
        v44Var.a(lve.class, z5e.a);
        v44Var.a(sre.class, x1e.a);
        v44Var.a(kjd.class, qpd.a);
        v44Var.a(hjd.class, vpd.a);
        v44Var.a(bte.class, y2e.a);
        v44Var.a(ckd.class, zpd.a);
        v44Var.a(sjd.class, eqd.a);
        v44Var.a(kld.class, isd.a);
        v44Var.a(fld.class, psd.a);
        v44Var.a(qkd.class, iqd.a);
        v44Var.a(ikd.class, oqd.a);
        v44Var.a(end.class, rtd.a);
        v44Var.a(xmd.class, ztd.a);
        v44Var.a(wnd.class, tud.a);
        v44Var.a(qnd.class, zud.a);
        v44Var.a(sod.class, wvd.a);
        v44Var.a(pod.class, awd.a);
        v44Var.a(dod.class, cvd.a);
        v44Var.a(aod.class, ivd.a);
        v44Var.a(lod.class, ovd.a);
        v44Var.a(god.class, rvd.a);
        v44Var.a(s8f.class, wje.a);
        v44Var.a(u7f.class, d2e.a);
        v44Var.a(i8f.class, e8e.a);
        v44Var.a(e8f.class, y7e.a);
        v44Var.a(y7f.class, k4e.a);
        v44Var.a(o8f.class, qje.a);
        v44Var.a(l8f.class, lje.a);
        v44Var.a(v8f.class, bke.a);
        v44Var.a(c8f.class, q5e.a);
        v44Var.a(g9f.class, jne.a);
        v44Var.a(e9f.class, nne.a);
        v44Var.a(y8f.class, dne.a);
        v44Var.a(y5f.class, jke.a);
        v44Var.a(gve.class, u5e.a);
        v44Var.a(zve.class, n6e.a);
        v44Var.a(aoe.class, exd.a);
        v44Var.a(fue.class, a5e.a);
        v44Var.a(rve.class, d6e.a);
        v44Var.a(fte.class, f3e.a);
        v44Var.a(kse.class, l2e.a);
        v44Var.a(rse.class, o2e.a);
        v44Var.a(hse.class, i2e.a);
        v44Var.a(xse.class, u2e.a);
        v44Var.a(hye.class, t7e.a);
        v44Var.a(bye.class, q7e.a);
        v44Var.a(ejd.class, npd.a);
        v44Var.a(i7f.class, ule.a);
        v44Var.a(o7f.class, fme.a);
        v44Var.a(l7f.class, zle.a);
        v44Var.a(vne.class, twd.a);
        v44Var.a(vqe.class, s0e.a);
        v44Var.a(qqe.class, o0e.a);
        v44Var.a(mqe.class, i0e.a);
        v44Var.a(zye.class, j9e.a);
        v44Var.a(lze.class, w9e.a);
        v44Var.a(fze.class, q9e.a);
        v44Var.a(bld.class, vrd.a);
        v44Var.a(wkd.class, bsd.a);
        v44Var.a(b0f.class, qae.a);
        v44Var.a(p0f.class, ice.a);
        v44Var.a(f0f.class, wae.a);
        v44Var.a(k0f.class, bbe.a);
        v44Var.a(imd.class, tsd.a);
        v44Var.a(dmd.class, ysd.a);
        v44Var.a(i6f.class, uke.a);
        v44Var.a(d6f.class, oke.a);
        v44Var.a(d7f.class, gle.a);
        v44Var.a(g7f.class, qle.a);
        v44Var.a(x1f.class, zde.a);
        v44Var.a(u2f.class, ree.a);
        v44Var.a(d2f.class, fee.a);
        v44Var.a(q2f.class, mee.a);
        v44Var.a(lnd.class, hud.a);
        v44Var.a(jnd.class, nud.a);
        v44Var.a(jue.class, f5e.a);
        v44Var.a(pte.class, r4e.a);
        v44Var.a(r0f.class, nce.a);
        v44Var.a(b1f.class, yce.a);
        v44Var.a(v0f.class, rce.a);
        v44Var.a(umd.class, htd.a);
        v44Var.a(mmd.class, ltd.a);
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
    public final boolean m1(a87 a87Var) {
        byte b2 = this.a;
        return pp1.a(a87Var);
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
    public final boolean n2(yc2 yc2Var, a87 a87Var) {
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
        z54 z54Var;
        int i;
        if (!str.isEmpty()) {
            if (lf0Var == lf0.d) {
                r44 r44Var = r44.a;
                if (enumMap.containsKey(r44Var)) {
                    z54Var = z54.valueOf(enumMap.get(r44Var).toString());
                } else {
                    z54Var = z54.L;
                }
                r44 r44Var2 = r44.c;
                if (enumMap.containsKey(r44Var2)) {
                    i = Integer.parseInt(enumMap.get(r44Var2).toString());
                } else {
                    i = 4;
                }
                dk0 dk0Var = (dk0) t44.b(str, z54Var, enumMap).f;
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
                qmb.c();
                return null;
            }
            ue6.h(lf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ue6.j("Found empty contents");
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
    public final frb p2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q1(x77 x77Var) {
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
        tua tuaVar = new tua(l21Var, l21.IN_OUT_OFFSET_Y, l21Var.getHeight());
        tuaVar.m.a(0.8f);
        tuaVar.m.b(400.0f);
        tuaVar.a(new tw0(w11Var, (byte) 2));
        tuaVar.b(new i21(fwVar, l21Var, (byte) 0));
        tuaVar.h();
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
    public final void w1(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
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
                ?? hr5Var = new hr5(4);
                ?? hr5Var2 = new hr5(4);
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
                        J3(jsonReader, hr5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, hr5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                ce9 f2 = hr5Var.f();
                if (!f2.isEmpty()) {
                    i7b i7bVar = new i7b(i, j, uri2, f2, hr5Var2.f());
                    jsonReader.close();
                    return i7bVar;
                }
                throw p28.c("PATHWAY-PRIORITY field is missing");
            }
            throw p28.c("Steering manifest JSON should be an object at root");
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

    public qcf(byte b2) {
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

    private final void K0(x77 x77Var) {
    }

    private final void K1(yc2 yc2Var) {
    }

    private final void K3(a87 a87Var) {
    }

    private final void L3(a87 a87Var) {
    }

    private final void O0(x77 x77Var) {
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

    private final void d3(a87 a87Var) {
    }

    private final void e3(a87 a87Var) {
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

    private final void h3(yc2 yc2Var, a88 a88Var) {
    }

    private final void i3(yc2 yc2Var, a88 a88Var) {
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
    public final void f(k57 k57Var, boolean z) {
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

    private final void A3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(a87 a87Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
