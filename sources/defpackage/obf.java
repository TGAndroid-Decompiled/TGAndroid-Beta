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
public final class obf implements dr2, OnFailureListener, w6c, e57, z11, c1a, i30, r84, no6, zb2, b8d, j09, m18, yj2 {
    public static obf b;
    public final byte a;
    public static final obf c = new obf((byte) 1);
    public static final obf d = new obf((byte) 2);
    public static final obf e = new obf((byte) 3);
    public static final obf f = new obf((byte) 4);
    public static final obf h = new obf((byte) 5);
    public static final obf n = new obf((byte) 6);
    public static final obf r = new obf((byte) 7);
    public static final obf s = new obf((byte) 8);
    public static final obf w = new obf((byte) 9);
    public static final obf x = new obf((byte) 10);
    public static final obf y = new obf((byte) 11);
    public static final obf E = new obf((byte) 12);

    public obf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, pq5 pq5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                c6b c6bVar = null;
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
                                    throw l18.c("The HOST string is present but empty");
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
                        c6bVar = new c6b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (c6bVar != null) {
                            pq5Var.c(new b6b(str, str2, c6bVar));
                            z = true;
                        } else {
                            throw l18.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw l18.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw l18.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw l18.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, pq5 pq5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    pq5Var.c(nextString);
                } else {
                    throw l18.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw l18.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (obf.class) {
            if (b == null) {
                b = new obf((byte) 0);
            }
        }
    }

    public static byte[] l3(sq5 sq5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(sq5Var.size());
        Iterator<E> it = sq5Var.iterator();
        while (it.hasNext()) {
            x43 x43Var = (x43) it.next();
            Bundle a = x43Var.a();
            Bitmap bitmap = x43Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                u0f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(x43.x, byteArrayOutputStream.toByteArray());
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

    public static pc6 u3(oc6 oc6Var, ed edVar) {
        IOException iOException = (IOException) edVar.c;
        if (iOException instanceof qk5) {
            int i = ((qk5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!oc6Var.e) {
                    if (oc6Var.a(1)) {
                        return new pc6(1, 300000L);
                    }
                    if (oc6Var.a(2)) {
                        return new pc6(2, 60000L);
                    }
                    return null;
                } else if (oc6Var.a(2)) {
                    return new pc6(2, 60000L);
                } else {
                    if (oc6Var.a(1)) {
                        return new pc6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(ed edVar) {
        for (Throwable th = (IOException) edVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof l18) && !(th instanceof FileNotFoundException) && !(th instanceof nk5) && !(th instanceof yc6)) {
                if ((th instanceof w73) && ((w73) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((edVar.b - 1) * 1000, 5000);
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
    public final void A(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(hm hmVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void C() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void C0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final nh8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(fc2 fc2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(a77 a77Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final lv1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(a77 a77Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Y0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(fc2 fc2Var, float f2, float f3) {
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
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 1:
                Object h2 = km2Var.h(new y39(r56.class, Executor.class));
                h2.getClass();
                return new a64((Executor) h2);
            default:
                ArrayList arrayList = new ArrayList(km2Var.G(bdd.class));
                r0f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, uw6.e);
                return new kfe((Context) km2Var.a(Context.class), (bdd) arrayList.get(0));
        }
    }

    @Override
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        a21Var.setInOutOffset(a21Var.getMeasuredHeight());
        d52Var.accept(Float.valueOf(a21Var.getTranslationY()));
        pta ptaVar = new pta((Object) a21Var, a21.IN_OUT_OFFSET_Y, 0.0f);
        ptaVar.m.a(0.8f);
        ptaVar.m.b(400.0f);
        ptaVar.a(new y11(a21Var, fv0Var, (byte) 0));
        ptaVar.b(new x11(d52Var, a21Var, (byte) 1));
        ptaVar.h();
        k11Var.run();
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void d() {
        byte b2 = this.a;
    }

    @Override
    public final void d0(a77 a77Var) {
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
    public final v5c e0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long g() {
        throw new NoSuchElementException();
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo8get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(cq8.a, new ma0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(cq8.c, new ma0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(vx9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(cq8.b, new ma0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= cq8.values().length) {
                            return new la0(obj, hashMap);
                        }
                        llb.g("Not all priorities have been configured");
                        return null;
                    }
                    p4d.j("Null flags");
                    return null;
                }
                p4d.j("Null flags");
                return null;
            }
            p4d.j("Null flags");
            return null;
        }
        p4d.j("Null flags");
        return null;
    }

    @Override
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void i() {
        byte b2 = this.a;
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

    public final void j(y34 y34Var) {
        y34Var.a(mve.class, p5e.a);
        y34Var.a(v5f.class, yje.a);
        y34Var.a(uve.class, t5e.a);
        y34Var.a(ywe.class, c6e.a);
        y34Var.a(jwe.class, y5e.a);
        y34Var.a(rwe.class, j6e.a);
        y34Var.a(mqe.class, o0e.a);
        y34Var.a(iqe.class, i0e.a);
        y34Var.a(nte.class, i4e.a);
        y34Var.a(s4f.class, die.a);
        y34Var.a(cqe.class, b0e.a);
        y34Var.a(wpe.class, xzd.a);
        y34Var.a(nye.class, d9e.a);
        y34Var.a(l8f.class, b3e.a);
        y34Var.a(zse.class, t3e.a);
        y34Var.a(ise.class, v2e.a);
        y34Var.a(tye.class, i9e.a);
        y34Var.a(h4f.class, ohe.a);
        y34Var.a(k4f.class, uhe.a);
        y34Var.a(b4f.class, jhe.a);
        y34Var.a(pxe.class, l7e.a);
        y34Var.a(h8f.class, wvd.a);
        y34Var.a(uxe.class, r7e.a);
        y34Var.a(d0f.class, ace.a);
        y34Var.a(r0f.class, rce.a);
        y34Var.a(o0f.class, lce.a);
        y34Var.a(i0f.class, ece.a);
        y34Var.a(n2f.class, see.a);
        y34Var.a(r2f.class, xee.a);
        y34Var.a(y2f.class, wfe.a);
        y34Var.a(v2f.class, pfe.a);
        y34Var.a(jxe.class, e7e.a);
        y34Var.a(d3f.class, cge.a);
        y34Var.a(h3f.class, jge.a);
        y34Var.a(l3f.class, pge.a);
        y34Var.a(p3f.class, uge.a);
        y34Var.a(y3f.class, bhe.a);
        y34Var.a(u3f.class, fhe.a);
        y34Var.a(k2f.class, ude.a);
        y34Var.a(tue.class, f5e.a);
        y34Var.a(d2f.class, eee.a);
        y34Var.a(x1f.class, zde.a);
        y34Var.a(e2f.class, kee.a);
        y34Var.a(n4f.class, yhe.a);
        y34Var.a(p6f.class, ule.a);
        y34Var.a(xne.class, sxd.a);
        y34Var.a(lne.class, fxd.a);
        y34Var.a(fne.class, zwd.a);
        y34Var.a(rne.class, kxd.a);
        y34Var.a(goe.class, byd.a);
        y34Var.a(coe.class, xxd.a);
        y34Var.a(koe.class, eyd.a);
        y34Var.a(qoe.class, hyd.a);
        y34Var.a(voe.class, nyd.a);
        y34Var.a(ape.class, tyd.a);
        y34Var.a(fpe.class, azd.a);
        y34Var.a(rnd.class, dvd.a);
        y34Var.a(dod.class, mvd.a);
        y34Var.a(wnd.class, gvd.a);
        y34Var.a(jue.class, w4e.a);
        y34Var.a(qqe.class, v0e.a);
        y34Var.a(hid.class, mod.a);
        y34Var.a(eid.class, rod.a);
        y34Var.a(zre.class, w1e.a);
        y34Var.a(zid.class, wod.a);
        y34Var.a(pid.class, bpd.a);
        y34Var.a(hkd.class, frd.a);
        y34Var.a(ckd.class, lrd.a);
        y34Var.a(njd.class, fpd.a);
        y34Var.a(fjd.class, lpd.a);
        y34Var.a(amd.class, nsd.a);
        y34Var.a(uld.class, vsd.a);
        y34Var.a(smd.class, ptd.a);
        y34Var.a(mmd.class, vtd.a);
        y34Var.a(ond.class, sud.a);
        y34Var.a(lnd.class, xud.a);
        y34Var.a(zmd.class, ytd.a);
        y34Var.a(wmd.class, eud.a);
        y34Var.a(hnd.class, kud.a);
        y34Var.a(cnd.class, nud.a);
        y34Var.a(q7f.class, uie.a);
        y34Var.a(s6f.class, b1e.a);
        y34Var.a(g7f.class, b7e.a);
        y34Var.a(c7f.class, v6e.a);
        y34Var.a(w6f.class, h3e.a);
        y34Var.a(m7f.class, oie.a);
        y34Var.a(j7f.class, jie.a);
        y34Var.a(t7f.class, zie.a);
        y34Var.a(bgc.class, n4e.a);
        y34Var.a(e8f.class, hme.a);
        y34Var.a(c8f.class, lme.a);
        y34Var.a(w7f.class, bme.a);
        y34Var.a(w4f.class, hje.a);
        y34Var.a(eue.class, r4e.a);
        y34Var.a(xue.class, k5e.a);
        y34Var.a(yme.class, bwd.a);
        y34Var.a(dte.class, x3e.a);
        y34Var.a(pue.class, a5e.a);
        y34Var.a(dse.class, d2e.a);
        y34Var.a(ire.class, i1e.a);
        y34Var.a(pre.class, m1e.a);
        y34Var.a(fre.class, g1e.a);
        y34Var.a(vre.class, s1e.a);
        y34Var.a(fxe.class, q6e.a);
        y34Var.a(zwe.class, n6e.a);
        y34Var.a(bid.class, jod.a);
        y34Var.a(g6f.class, ske.a);
        y34Var.a(m6f.class, dle.a);
        y34Var.a(j6f.class, xke.a);
        y34Var.a(tme.class, qvd.a);
        y34Var.a(tpe.class, qzd.a);
        y34Var.a(ope.class, mzd.a);
        y34Var.a(kpe.class, gzd.a);
        y34Var.a(xxe.class, h8e.a);
        y34Var.a(jye.class, u8e.a);
        y34Var.a(dye.class, o8e.a);
        y34Var.a(yjd.class, sqd.a);
        y34Var.a(tjd.class, yqd.a);
        y34Var.a(zye.class, o9e.a);
        y34Var.a(nze.class, gbe.a);
        y34Var.a(dze.class, u9e.a);
        y34Var.a(ize.class, z9e.a);
        y34Var.a(fld.class, prd.a);
        y34Var.a(ald.class, urd.a);
        y34Var.a(g5f.class, sje.a);
        y34Var.a(b5f.class, mje.a);
        y34Var.a(b6f.class, eke.a);
        y34Var.a(e6f.class, oke.a);
        y34Var.a(v0f.class, xce.a);
        y34Var.a(s1f.class, pde.a);
        y34Var.a(b1f.class, dde.a);
        y34Var.a(o1f.class, kde.a);
        y34Var.a(hmd.class, dtd.a);
        y34Var.a(fmd.class, jtd.a);
        y34Var.a(hte.class, c4e.a);
        y34Var.a(nse.class, o3e.a);
        y34Var.a(pze.class, lbe.a);
        y34Var.a(zze.class, wbe.a);
        y34Var.a(tze.class, pbe.a);
        y34Var.a(rld.class, dsd.a);
        y34Var.a(jld.class, hsd.a);
    }

    @Override
    public final void j0(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(a77 a77Var) {
        byte b2 = this.a;
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final zpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(r2a r2aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m2(fc2 fc2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(x67 x67Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        j5 j5Var = zi7.e;
        if (Log.isLoggable(j5Var.b, 6)) {
            String str = j5Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        pta ptaVar = new pta(a21Var, a21.IN_OUT_OFFSET_Y, a21Var.getHeight());
        ptaVar.m.a(0.8f);
        ptaVar.m.b(400.0f);
        ptaVar.a(new iw0(l11Var, (byte) 2));
        ptaVar.b(new x11(gwVar, a21Var, (byte) 0));
        ptaVar.h();
        k11Var.run();
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(fc2 fc2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(z3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void u(fc2 fc2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        n01.u(fc2Var.getContext(), str);
    }

    @Override
    public final rj0 v(String str, bf0 bf0Var, EnumMap enumMap) {
        d54 d54Var;
        int i;
        if (!str.isEmpty()) {
            if (bf0Var == bf0.d) {
                u34 u34Var = u34.a;
                if (enumMap.containsKey(u34Var)) {
                    d54Var = d54.valueOf(enumMap.get(u34Var).toString());
                } else {
                    d54Var = d54.L;
                }
                u34 u34Var2 = u34.c;
                if (enumMap.containsKey(u34Var2)) {
                    i = Integer.parseInt(enumMap.get(u34Var2).toString());
                } else {
                    i = 4;
                }
                sj0 sj0Var = (sj0) w34.b(str, d54Var, enumMap).f;
                if (sj0Var != null) {
                    int i2 = sj0Var.b;
                    int i3 = sj0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    rj0 rj0Var = new rj0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (sj0Var.e(i11, i9) == 1) {
                                rj0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return rj0Var;
                }
                llb.c();
                return null;
            }
            wd6.h(bf0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        wd6.i("Found empty contents");
        return null;
    }

    @Override
    public final void v1(fc2 fc2Var) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final Object w(Uri uri, x73 x73Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(x73Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? kq5Var = new kq5(4);
                ?? kq5Var2 = new kq5(4);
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
                        J3(jsonReader, kq5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, kq5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                yc9 f2 = kq5Var.f();
                if (!f2.isEmpty()) {
                    d6b d6bVar = new d6b(i, j, uri2, f2, kq5Var2.f());
                    jsonReader.close();
                    return d6bVar;
                }
                throw l18.c("PATHWAY-PRIORITY field is missing");
            }
            throw l18.c("Steering manifest JSON should be an object at root");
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
    public final boolean w0(fc2 fc2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean x0(l47 l47Var) {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    public obf(byte b2) {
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

    private final void R() {
    }

    private final void X() {
    }

    private final void b2() {
    }

    private final void c2() {
    }

    private final void x() {
    }

    private final void x3() {
    }

    private final void y() {
    }

    private final void y3() {
    }

    @Override
    public final void finish() {
    }

    private final void A2(fc2 fc2Var) {
    }

    private final void B(fc2 fc2Var) {
    }

    private final void B0(fc2 fc2Var) {
    }

    private final void B2(fc2 fc2Var) {
    }

    private final void C2(fc2 fc2Var) {
    }

    private final void D(fc2 fc2Var) {
    }

    private final void D2(fc2 fc2Var) {
    }

    private final void E2(fc2 fc2Var) {
    }

    private final void E3(int i) {
    }

    private final void F3(int i) {
    }

    private final void H1(fc2 fc2Var) {
    }

    private final void H2(fc2 fc2Var) {
    }

    private final void I(fc2 fc2Var) {
    }

    private final void I2(fc2 fc2Var) {
    }

    private final void J(fc2 fc2Var) {
    }

    private final void K3(a77 a77Var) {
    }

    private final void L0(fc2 fc2Var) {
    }

    private final void L3(a77 a77Var) {
    }

    private final void O0(fc2 fc2Var) {
    }

    private final void O1(fc2 fc2Var) {
    }

    private final void P1(fc2 fc2Var) {
    }

    private final void Q1(fc2 fc2Var) {
    }

    private final void R0(x67 x67Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(x67 x67Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(fc2 fc2Var) {
    }

    private final void W0(fc2 fc2Var) {
    }

    private final void X2(fc2 fc2Var) {
    }

    private final void Y2(fc2 fc2Var) {
    }

    private final void b1(fc2 fc2Var) {
    }

    private final void b3(fc2 fc2Var) {
    }

    private final void c3(fc2 fc2Var) {
    }

    private final void d1(fc2 fc2Var) {
    }

    private final void d3(a77 a77Var) {
    }

    private final void e3(a77 a77Var) {
    }

    private final void f0(fc2 fc2Var) {
    }

    private final void f3(fc2 fc2Var) {
    }

    private final void g3(fc2 fc2Var) {
    }

    private final void i0(fc2 fc2Var) {
    }

    private final void j3(fc2 fc2Var) {
    }

    private final void k3(fc2 fc2Var) {
    }

    private final void m1(fc2 fc2Var) {
    }

    private final void o1(fc2 fc2Var) {
    }

    private final void t2(fc2 fc2Var) {
    }

    private final void u2(fc2 fc2Var) {
    }

    private final void z0(fc2 fc2Var) {
    }

    private final void z2(fc2 fc2Var) {
    }

    @Override
    public final void V(ag3 ag3Var) {
    }

    @Override
    public final void r(float f2) {
    }

    private final void B1(fc2 fc2Var, int i) {
    }

    private final void C1(fc2 fc2Var, int i) {
    }

    private final void D1(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(fc2 fc2Var, long j) {
    }

    private final void U2(fc2 fc2Var, long j) {
    }

    private final void X0(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void Y1(fc2 fc2Var, int i) {
    }

    private final void Z0(fc2 fc2Var, iq0 iq0Var) {
    }

    private final void Z1(fc2 fc2Var, int i) {
    }

    private final void e1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(fc2 fc2Var, x68 x68Var) {
    }

    private final void i3(fc2 fc2Var, x68 x68Var) {
    }

    private final void m3(fc2 fc2Var, boolean z) {
    }

    private final void o(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o3(fc2 fc2Var, boolean z) {
    }

    private final void p0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void q3(fc2 fc2Var, boolean z) {
    }

    private final void s(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void s3(fc2 fc2Var, boolean z) {
    }

    private final void v0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w2(String str, String str2) {
    }

    @Override
    public final void f(l47 l47Var, boolean z) {
    }

    private final void F0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(fc2 fc2Var, float f2, float f3) {
    }

    private final void G2(fc2 fc2Var, float f2, float f3) {
    }

    private final void H0(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    private final void L2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(fc2 fc2Var, float f2, float f3) {
    }

    private final void a3(fc2 fc2Var, float f2, float f3) {
    }

    private final void f2(fc2 fc2Var, float f2, float f3) {
    }

    private final void g2(fc2 fc2Var, float f2, float f3) {
    }

    private final void l(fc2 fc2Var, float f2, float f3) {
    }

    private final void n(fc2 fc2Var, float f2, float f3) {
    }

    private final void n3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void p1(fc2 fc2Var, int i, int i2) {
    }

    private final void p3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void r3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void t3(fc2 fc2Var, boolean z, boolean z2) {
    }

    private final void x1(fc2 fc2Var, int i, int i2) {
    }

    private final void x2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(fc2 fc2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void X1(fc2 fc2Var, float f2, float f3, boolean z) {
    }

    private final void n2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(fc2 fc2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(fc2 fc2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
