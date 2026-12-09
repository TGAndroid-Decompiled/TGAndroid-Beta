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
public final class egf implements ts2, OnFailureListener, kbc, r87, h31, g5a, q40, oa4, cs6, pd2, rcd, f59, d68, nl2 {
    public static egf b;
    public final byte a;
    public static final egf c = new egf((byte) 1);
    public static final egf d = new egf((byte) 2);
    public static final egf e = new egf((byte) 3);
    public static final egf f = new egf((byte) 4);
    public static final egf h = new egf((byte) 5);
    public static final egf n = new egf((byte) 6);
    public static final egf r = new egf((byte) 7);
    public static final egf s = new egf((byte) 8);
    public static final egf w = new egf((byte) 9);
    public static final egf x = new egf((byte) 10);
    public static final egf y = new egf((byte) 11);
    public static final egf E = new egf((byte) 12);

    public egf(Context context) {
        this.a = (byte) 29;
    }

    public static void F3(JsonReader jsonReader, zt5 zt5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                sab sabVar = null;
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
                                    throw c68.c("The HOST string is present but empty");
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
                        sabVar = new sab(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (sabVar != null) {
                            zt5Var.c(new rab(str, str2, sabVar));
                            z = true;
                        } else {
                            throw c68.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw c68.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw c68.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw c68.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void G3(JsonReader jsonReader, zt5 zt5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    zt5Var.c(nextString);
                } else {
                    throw c68.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw c68.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void L3() {
        synchronized (egf.class) {
            if (b == null) {
                b = new egf((byte) 0);
            }
        }
    }

    public static byte[] k3(cu5 cu5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(cu5Var.size());
        Iterator<E> it = cu5Var.iterator();
        while (it.hasNext()) {
            v63 v63Var = (v63) it.next();
            Bundle a = v63Var.a();
            Bitmap bitmap = v63Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                p5f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(v63.x, byteArrayOutputStream.toByteArray());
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

    public static cg6 t3(bg6 bg6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (iOException instanceof ao5) {
            int i = ((ao5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!bg6Var.e) {
                    if (bg6Var.a(1)) {
                        return new cg6(1, 300000L);
                    }
                    if (bg6Var.a(2)) {
                        return new cg6(2, 60000L);
                    }
                    return null;
                } else if (bg6Var.a(2)) {
                    return new cg6(2, 60000L);
                } else {
                    if (bg6Var.a(1)) {
                        return new cg6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long v3(qd qdVar) {
        for (Throwable th = (IOException) qdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof c68) && !(th instanceof FileNotFoundException) && !(th instanceof xn5) && !(th instanceof lg6)) {
                if ((th instanceof t93) && ((t93) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((qdVar.b - 1) * 1000, 5000);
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
    public final void A() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void B1() {
        byte b2 = this.a;
    }

    @Override
    public final void C(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        fya fyaVar = new fya(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        fyaVar.m.a(0.8f);
        fyaVar.m.b(400.0f);
        fyaVar.a(new qx0(t21Var, (byte) 2));
        fyaVar.b(new f31(dxVar, i31Var, (byte) 0));
        fyaVar.h();
        s21Var.run();
    }

    @Override
    public final boolean C1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean D(vd2 vd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void D0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G(vd2 vd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean H0(vd2 vd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I0(y77 y77Var) {
        return false;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final em8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void M0(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(vd2 vd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final tw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(vd2 vd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final void a1(vd2 vd2Var) {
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
    public final void b2(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void c(i31 i31Var, s21 s21Var, ct0 ct0Var, s62 s62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        s62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        fya fyaVar = new fya((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        fyaVar.m.a(0.8f);
        fyaVar.m.b(400.0f);
        fyaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        fyaVar.b(new f31(s62Var, i31Var, (byte) 1));
        fyaVar.h();
        s21Var.run();
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void d0(pa7 pa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new r89(f96.class, Executor.class));
                f2.getClass();
                return new y74((Executor) f2);
            default:
                ArrayList arrayList = new ArrayList(ao2Var.H(rhd.class));
                o5f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, g07.e);
                return new zje((Context) ao2Var.a(Context.class), (rhd) arrayList.get(0));
        }
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void e2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void f2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g() {
        byte b2 = this.a;
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo9get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(su8.a, new ub0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(su8.c, new ub0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(b2a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(su8.b, new ub0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= su8.values().length) {
                            return new tb0(obj, hashMap);
                        }
                        bqb.d("Not all priorities have been configured");
                        return null;
                    }
                    c9d.i("Null flags");
                    return null;
                }
                c9d.i("Null flags");
                return null;
            }
            c9d.i("Null flags");
            return null;
        }
        c9d.i("Null flags");
        return null;
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override
    public final void i1(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final void j(y54 y54Var) {
        y54Var.a(b0f.class, fae.a);
        y54Var.a(laf.class, noe.a);
        y54Var.a(j0f.class, jae.a);
        y54Var.a(n1f.class, sae.a);
        y54Var.a(y0f.class, oae.a);
        y54Var.a(g1f.class, zae.a);
        y54Var.a(bve.class, e5e.a);
        y54Var.a(xue.class, y4e.a);
        y54Var.a(cye.class, y8e.a);
        y54Var.a(i9f.class, sme.a);
        y54Var.a(rue.class, r4e.a);
        y54Var.a(lue.class, n4e.a);
        y54Var.a(c3f.class, sde.a);
        y54Var.a(bdf.class, r7e.a);
        y54Var.a(nxe.class, j8e.a);
        y54Var.a(xwe.class, l7e.a);
        y54Var.a(i3f.class, xde.a);
        y54Var.a(x8f.class, dme.a);
        y54Var.a(a9f.class, jme.a);
        y54Var.a(s8f.class, yle.a);
        y54Var.a(e2f.class, bce.a);
        y54Var.a(xcf.class, m0e.a);
        y54Var.a(sq6.class, hce.a);
        y54Var.a(s4f.class, pge.a);
        y54Var.a(g5f.class, ghe.a);
        y54Var.a(d5f.class, ahe.a);
        y54Var.a(x4f.class, tge.a);
        y54Var.a(c7f.class, hje.a);
        y54Var.a(g7f.class, mje.a);
        y54Var.a(n7f.class, mke.a);
        y54Var.a(k7f.class, fke.a);
        y54Var.a(y1f.class, ube.a);
        y54Var.a(s7f.class, ske.a);
        y54Var.a(x7f.class, yke.a);
        y54Var.a(mga.class, ele.a);
        y54Var.a(e8f.class, jle.a);
        y54Var.a(o8f.class, qle.a);
        y54Var.a(k8f.class, ule.a);
        y54Var.a(z6f.class, jie.a);
        y54Var.a(ize.class, v9e.a);
        y54Var.a(s6f.class, tie.a);
        y54Var.a(m6f.class, oie.a);
        y54Var.a(t6f.class, zie.a);
        y54Var.a(e9f.class, nme.a);
        y54Var.a(fbf.class, jqe.a);
        y54Var.a(mse.class, i2e.a);
        y54Var.a(ase.class, v1e.a);
        y54Var.a(ure.class, p1e.a);
        y54Var.a(gse.class, a2e.a);
        y54Var.a(vse.class, r2e.a);
        y54Var.a(rse.class, n2e.a);
        y54Var.a(zse.class, u2e.a);
        y54Var.a(fte.class, x2e.a);
        y54Var.a(kte.class, d3e.a);
        y54Var.a(pte.class, j3e.a);
        y54Var.a(ute.class, q3e.a);
        y54Var.a(isd.class, tzd.a);
        y54Var.a(usd.class, c0e.a);
        y54Var.a(nsd.class, wzd.a);
        y54Var.a(yye.class, m9e.a);
        y54Var.a(fve.class, l5e.a);
        y54Var.a(ymd.class, dtd.a);
        y54Var.a(vmd.class, itd.a);
        y54Var.a(owe.class, m6e.a);
        y54Var.a(qnd.class, mtd.a);
        y54Var.a(gnd.class, rtd.a);
        y54Var.a(yod.class, vvd.a);
        y54Var.a(tod.class, cwd.a);
        y54Var.a(eod.class, vtd.a);
        y54Var.a(wnd.class, bud.a);
        y54Var.a(rqd.class, exd.a);
        y54Var.a(lqd.class, mxd.a);
        y54Var.a(jrd.class, gyd.a);
        y54Var.a(drd.class, myd.a);
        y54Var.a(fsd.class, jzd.a);
        y54Var.a(csd.class, nzd.a);
        y54Var.a(qrd.class, pyd.a);
        y54Var.a(nrd.class, vyd.a);
        y54Var.a(yrd.class, bzd.a);
        y54Var.a(trd.class, ezd.a);
        y54Var.a(gcf.class, jne.a);
        y54Var.a(ibf.class, r5e.a);
        y54Var.a(tkc.class, rbe.a);
        y54Var.a(tbf.class, lbe.a);
        y54Var.a(mbf.class, x7e.a);
        y54Var.a(ccf.class, dne.a);
        y54Var.a(zbf.class, yme.a);
        y54Var.a(jcf.class, one.a);
        y54Var.a(qbf.class, d9e.a);
        y54Var.a(ucf.class, wqe.a);
        y54Var.a(scf.class, are.a);
        y54Var.a(mcf.class, qqe.a);
        y54Var.a(m9f.class, wne.a);
        y54Var.a(tye.class, h9e.a);
        y54Var.a(mze.class, aae.a);
        y54Var.a(nre.class, r0e.a);
        y54Var.a(rxe.class, n8e.a);
        y54Var.a(eze.class, q9e.a);
        y54Var.a(swe.class, t6e.a);
        y54Var.a(xve.class, z5e.a);
        y54Var.a(ewe.class, c6e.a);
        y54Var.a(uve.class, w5e.a);
        y54Var.a(kwe.class, i6e.a);
        y54Var.a(u1f.class, gbe.a);
        y54Var.a(o1f.class, dbe.a);
        y54Var.a(rmd.class, atd.a);
        y54Var.a(waf.class, hpe.a);
        y54Var.a(cbf.class, spe.a);
        y54Var.a(zaf.class, mpe.a);
        y54Var.a(ire.class, g0e.a);
        y54Var.a(iue.class, g4e.a);
        y54Var.a(due.class, c4e.a);
        y54Var.a(zte.class, w3e.a);
        y54Var.a(m2f.class, wce.a);
        y54Var.a(y2f.class, jde.a);
        y54Var.a(s2f.class, dde.a);
        y54Var.a(pod.class, ivd.a);
        y54Var.a(kod.class, ovd.a);
        y54Var.a(o3f.class, dee.a);
        y54Var.a(c4f.class, vfe.a);
        y54Var.a(s3f.class, jee.a);
        y54Var.a(x3f.class, oee.a);
        y54Var.a(wpd.class, gwd.a);
        y54Var.a(rpd.class, lwd.a);
        y54Var.a(w9f.class, hoe.a);
        y54Var.a(r9f.class, boe.a);
        y54Var.a(raf.class, toe.a);
        y54Var.a(uaf.class, dpe.a);
        y54Var.a(k5f.class, mhe.a);
        y54Var.a(h6f.class, eie.a);
        y54Var.a(q5f.class, she.a);
        y54Var.a(d6f.class, zhe.a);
        y54Var.a(yqd.class, uxd.a);
        y54Var.a(wqd.class, ayd.a);
        y54Var.a(vxe.class, s8e.a);
        y54Var.a(cxe.class, e8e.a);
        y54Var.a(e4f.class, age.a);
        y54Var.a(o4f.class, lge.a);
        y54Var.a(i4f.class, ege.a);
        y54Var.a(iqd.class, uwd.a);
        y54Var.a(aqd.class, ywd.a);
    }

    @Override
    public final void j0(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean l1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l2() {
        byte b2 = this.a;
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final jac m0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        byte b2 = this.a;
        return nq1.a(pa7Var);
    }

    @Override
    public final qub m2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void n2(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        h33 h33Var = rm7.e;
        if (Log.isLoggable(h33Var.a, 6)) {
            String str = h33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p1(ma7 ma7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(vd2 vd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final al0 s(String str, jg0 jg0Var, EnumMap enumMap) {
        b74 b74Var;
        int i;
        if (!str.isEmpty()) {
            if (jg0Var == jg0.d) {
                u54 u54Var = u54.a;
                if (enumMap.containsKey(u54Var)) {
                    b74Var = b74.valueOf(enumMap.get(u54Var).toString());
                } else {
                    b74Var = b74.L;
                }
                u54 u54Var2 = u54.c;
                if (enumMap.containsKey(u54Var2)) {
                    i = Integer.parseInt(enumMap.get(u54Var2).toString());
                } else {
                    i = 4;
                }
                bl0 bl0Var = (bl0) w54.b(str, b74Var, enumMap).f;
                if (bl0Var != null) {
                    int i2 = bl0Var.b;
                    int i3 = bl0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    al0 al0Var = new al0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (bl0Var.e(i11, i9) == 1) {
                                al0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return al0Var;
                }
                bqb.b();
                return null;
            }
            jh6.i(jg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        jh6.j("Found empty contents");
        return null;
    }

    @Override
    public final boolean s0(vd2 vd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void u(vd2 vd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int u3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void v0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(w3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final Object w(Uri uri, u93 u93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(u93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? ut5Var = new ut5(4);
                ?? ut5Var2 = new ut5(4);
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
                        G3(jsonReader, ut5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        F3(jsonReader, ut5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                mh9 f2 = ut5Var.f();
                if (!f2.isEmpty()) {
                    tab tabVar = new tab(i, j, uri2, f2, ut5Var2.f());
                    jsonReader.close();
                    return tabVar;
                }
                throw c68.c("PATHWAY-PRIORITY field is missing");
            }
            throw c68.c("Steering manifest JSON should be an object at root");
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
    public final boolean w0(vd2 vd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(vd2Var.getContext(), str);
    }

    @Override
    public final void x0(w6a w6aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void x1(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean y1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(vd2 vd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int z1(int i, int i2, int i3) {
        return i / 2;
    }

    public egf(byte b2) {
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

    private final void Z1() {
    }

    private final void a2() {
    }

    private final void v() {
    }

    private final void x() {
    }

    private final void z3() {
    }

    @Override
    public final void finish() {
    }

    private final void A2(vd2 vd2Var) {
    }

    private final void B(vd2 vd2Var) {
    }

    private final void B2(vd2 vd2Var) {
    }

    private final void B3(int i) {
    }

    private final void C2(vd2 vd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D2(vd2 vd2Var) {
    }

    private final void E1(vd2 vd2Var) {
    }

    private final void F0(vd2 vd2Var) {
    }

    private final void F1(vd2 vd2Var) {
    }

    private final void G0(vd2 vd2Var) {
    }

    private final void G2(vd2 vd2Var) {
    }

    private final void H(vd2 vd2Var) {
    }

    private final void H2(vd2 vd2Var) {
    }

    private final void H3(pa7 pa7Var) {
    }

    private final void I(vd2 vd2Var) {
    }

    private final void I1(vd2 vd2Var) {
    }

    private final void I3(pa7 pa7Var) {
    }

    private final void K(vd2 vd2Var) {
    }

    private final void L0(ma7 ma7Var) {
    }

    private final void P0(ma7 ma7Var) {
    }

    private final void P1(vd2 vd2Var) {
    }

    private final void Q0(vd2 vd2Var) {
    }

    private final void Q2(String str) {
    }

    private final void R2(String str) {
    }

    private final void T0(vd2 vd2Var) {
    }

    private final void W2(vd2 vd2Var) {
    }

    private final void X2(vd2 vd2Var) {
    }

    private final void Y0(vd2 vd2Var) {
    }

    private final void Z0(vd2 vd2Var) {
    }

    private final void a0(vd2 vd2Var) {
    }

    private final void a3(vd2 vd2Var) {
    }

    private final void b0(vd2 vd2Var) {
    }

    private final void b3(vd2 vd2Var) {
    }

    private final void c3(pa7 pa7Var) {
    }

    private final void d3(pa7 pa7Var) {
    }

    private final void e3(vd2 vd2Var) {
    }

    private final void f1(vd2 vd2Var) {
    }

    private final void f3(vd2 vd2Var) {
    }

    private final void g1(vd2 vd2Var) {
    }

    private final void i3(vd2 vd2Var) {
    }

    private final void j3(vd2 vd2Var) {
    }

    private final void p0(vd2 vd2Var) {
    }

    private final void s2(vd2 vd2Var) {
    }

    private final void t0(vd2 vd2Var) {
    }

    private final void t2(vd2 vd2Var) {
    }

    private final void y2(vd2 vd2Var) {
    }

    private final void z2(vd2 vd2Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void o(yh3 yh3Var) {
    }

    private final void D1(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void S2(vd2 vd2Var, long j) {
    }

    private final void T1(vd2 vd2Var, int i) {
    }

    private final void T2(vd2 vd2Var, long j) {
    }

    private final void U0(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void V0(vd2 vd2Var, qr0 qr0Var) {
    }

    private final void Y1(vd2 vd2Var, int i) {
    }

    private final void b1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void d1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void f0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void g3(vd2 vd2Var, lb8 lb8Var) {
    }

    private final void h3(vd2 vd2Var, lb8 lb8Var) {
    }

    private final void i0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void l3(vd2 vd2Var, boolean z) {
    }

    private final void n3(vd2 vd2Var, boolean z) {
    }

    private final void p(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p3(vd2 vd2Var, boolean z) {
    }

    private final void q1(vd2 vd2Var, int i) {
    }

    private final void r(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r1(vd2 vd2Var, int i) {
    }

    private final void r3(vd2 vd2Var, boolean z) {
    }

    private final void s1(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void u2(String str, String str2) {
    }

    private final void v2(String str, String str2) {
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
    }

    private final void C0(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void E0(vd2 vd2Var, TLObject tLObject, boolean z) {
    }

    private final void E2(vd2 vd2Var, float f2, float f3) {
    }

    private final void F2(vd2 vd2Var, float f2, float f3) {
    }

    private final void K2(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void L2(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Y2(vd2 vd2Var, float f2, float f3) {
    }

    private final void Z2(vd2 vd2Var, float f2, float f3) {
    }

    private final void c2(vd2 vd2Var, float f2, float f3) {
    }

    private final void d2(vd2 vd2Var, float f2, float f3) {
    }

    private final void h1(vd2 vd2Var, int i, int i2) {
    }

    private final void k1(vd2 vd2Var, int i, int i2) {
    }

    private final void l(vd2 vd2Var, float f2, float f3) {
    }

    private final void m3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void n(vd2 vd2Var, float f2, float f3) {
    }

    private final void o3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void q3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void s3(vd2 vd2Var, boolean z, boolean z2) {
    }

    private final void w2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void x2(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void M2(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void N2(vd2 vd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void P2(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q1(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void R1(vd2 vd2Var, float f2, float f3, boolean z) {
    }

    private final void g2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void h2(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void U2(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void V2(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void o2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void p2(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void r2(vd2 vd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void A0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void z0(vd2 vd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void x3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void y3(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
