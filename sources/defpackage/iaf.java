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
public final class iaf implements zr2, OnFailureListener, z5c, w47, y21, d0a, i40, j94, eo6, vc2, v6d, jz8, r08, wk2 {
    public static iaf b;
    public final byte a;
    public static final iaf c = new iaf((byte) 1);
    public static final iaf d = new iaf((byte) 2);
    public static final iaf e = new iaf((byte) 3);
    public static final iaf f = new iaf((byte) 4);
    public static final iaf h = new iaf((byte) 5);
    public static final iaf n = new iaf((byte) 6);
    public static final iaf r = new iaf((byte) 7);
    public static final iaf s = new iaf((byte) 8);
    public static final iaf w = new iaf((byte) 9);
    public static final iaf x = new iaf((byte) 10);
    public static final iaf y = new iaf((byte) 11);
    public static final iaf E = new iaf((byte) 12);

    public iaf(Context context) {
        this.a = (byte) 29;
    }

    public static void I3(JsonReader jsonReader, hq5 hq5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                c5b c5bVar = null;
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
                                    throw q08.c("The HOST string is present but empty");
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
                        c5bVar = new c5b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (c5bVar != null) {
                            hq5Var.c(new b5b(str, str2, c5bVar));
                            z = true;
                        } else {
                            throw q08.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw q08.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw q08.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw q08.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void J3(JsonReader jsonReader, hq5 hq5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    hq5Var.c(nextString);
                } else {
                    throw q08.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw q08.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void O3() {
        synchronized (iaf.class) {
            if (b == null) {
                b = new iaf((byte) 0);
            }
        }
    }

    public static byte[] l3(kq5 kq5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(kq5Var.size());
        Iterator<E> it = kq5Var.iterator();
        while (it.hasNext()) {
            t53 t53Var = (t53) it.next();
            Bundle a = t53Var.a();
            Bitmap bitmap = t53Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                kze.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(t53.x, byteArrayOutputStream.toByteArray());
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

    public static gc6 u3(fc6 fc6Var, ee eeVar) {
        IOException iOException = (IOException) eeVar.c;
        if (iOException instanceof hk5) {
            int i = ((hk5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!fc6Var.e) {
                    if (fc6Var.a(1)) {
                        return new gc6(1, 300000L);
                    }
                    if (fc6Var.a(2)) {
                        return new gc6(2, 60000L);
                    }
                    return null;
                } else if (fc6Var.a(2)) {
                    return new gc6(2, 60000L);
                } else {
                    if (fc6Var.a(1)) {
                        return new gc6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(ee eeVar) {
        for (Throwable th = (IOException) eeVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof q08) && !(th instanceof FileNotFoundException) && !(th instanceof ek5) && !(th instanceof pc6)) {
                if ((th instanceof s83) && ((s83) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((eeVar.b - 1) * 1000, 5000);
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
    public final void A(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A1(hn hnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object C(Uri uri, t83 t83Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(t83Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? cq5Var = new cq5(4);
                ?? cq5Var2 = new cq5(4);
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
                        J3(jsonReader, cq5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        I3(jsonReader, cq5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                bc9 f2 = cq5Var.f();
                if (!f2.isEmpty()) {
                    d5b d5bVar = new d5b(i, j, uri2, f2, cq5Var2.f());
                    jsonReader.close();
                    return d5bVar;
                }
                throw q08.c("PATHWAY-PRIORITY field is missing");
            }
            throw q08.c("Steering manifest JSON should be an object at root");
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
    public final void C0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void D(z21 z21Var, j21 j21Var, k21 k21Var, gx gxVar) {
        qsa qsaVar = new qsa(z21Var, z21.IN_OUT_OFFSET_Y, z21Var.getHeight());
        qsaVar.m.a(0.8f);
        qsaVar.m.b(400.0f);
        qsaVar.a(new hx0(k21Var, (byte) 2));
        qsaVar.b(new w21(gxVar, z21Var, (byte) 0));
        qsaVar.h();
        j21Var.run();
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void J0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final og8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K0(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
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
    public final String M0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void N1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void O(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(bd2 bd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R1(s67 s67Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final iw1 S() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T(s67 s67Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X0(bd2 bd2Var) {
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
    public final void Z0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a2(bd2 bd2Var, float f2, float f3) {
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
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 1:
                Object g = hn2Var.g(new z29(j56.class, Executor.class));
                g.getClass();
                return new t64((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(hn2Var.G(vbd.class));
                hze.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, lw6.e);
                return new eee((Context) hn2Var.a(Context.class), (vbd) arrayList.get(0));
        }
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final long c() {
        throw new NoSuchElementException();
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
    public final void d0(s67 s67Var) {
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
    public final y4c e0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    public final void g(r44 r44Var) {
        r44Var.a(fue.class, j4e.a);
        r44Var.a(p4f.class, sie.a);
        r44Var.a(nue.class, n4e.a);
        r44Var.a(rve.class, w4e.a);
        r44Var.a(cve.class, s4e.a);
        r44Var.a(kve.class, d5e.a);
        r44Var.a(gpe.class, izd.a);
        r44Var.a(cpe.class, czd.a);
        r44Var.a(gse.class, c3e.a);
        r44Var.a(m3f.class, xge.a);
        r44Var.a(woe.class, vyd.a);
        r44Var.a(qoe.class, ryd.a);
        r44Var.a(gxe.class, x7e.a);
        r44Var.a(f7f.class, v1e.a);
        r44Var.a(sre.class, n2e.a);
        r44Var.a(cre.class, p1e.a);
        r44Var.a(mxe.class, c8e.a);
        r44Var.a(b3f.class, ige.a);
        r44Var.a(llb.class, oge.a);
        r44Var.a(v2f.class, dge.a);
        r44Var.a(iwe.class, f6e.a);
        r44Var.a(b7f.class, qud.a);
        r44Var.a(nwe.class, l6e.a);
        r44Var.a(wye.class, uae.a);
        r44Var.a(kze.class, lbe.a);
        r44Var.a(hze.class, fbe.a);
        r44Var.a(bze.class, yae.a);
        r44Var.a(g1f.class, mde.a);
        r44Var.a(k1f.class, rde.a);
        r44Var.a(r1f.class, qee.a);
        r44Var.a(o1f.class, jee.a);
        r44Var.a(cwe.class, y5e.a);
        r44Var.a(w1f.class, wee.a);
        r44Var.a(a2f.class, dfe.a);
        r44Var.a(e2f.class, jfe.a);
        r44Var.a(i2f.class, ofe.a);
        r44Var.a(fgb.class, vfe.a);
        r44Var.a(o2f.class, zfe.a);
        r44Var.a(d1f.class, oce.a);
        r44Var.a(mte.class, z3e.a);
        r44Var.a(w0f.class, yce.a);
        r44Var.a(q0f.class, tce.a);
        r44Var.a(x0f.class, ede.a);
        r44Var.a(h3f.class, sge.a);
        r44Var.a(j5f.class, oke.a);
        r44Var.a(rme.class, mwd.a);
        r44Var.a(fme.class, zvd.a);
        r44Var.a(zle.class, tvd.a);
        r44Var.a(lme.class, ewd.a);
        r44Var.a(ane.class, vwd.a);
        r44Var.a(wme.class, rwd.a);
        r44Var.a(ene.class, ywd.a);
        r44Var.a(kne.class, bxd.a);
        r44Var.a(pne.class, hxd.a);
        r44Var.a(une.class, nxd.a);
        r44Var.a(zne.class, uxd.a);
        r44Var.a(lmd.class, wtd.a);
        r44Var.a(xmd.class, fud.a);
        r44Var.a(qmd.class, aud.a);
        r44Var.a(cte.class, q3e.a);
        r44Var.a(kpe.class, pzd.a);
        r44Var.a(bhd.class, gnd.a);
        r44Var.a(ygd.class, lnd.a);
        r44Var.a(tqe.class, q0e.a);
        r44Var.a(thd.class, qnd.a);
        r44Var.a(jhd.class, vnd.a);
        r44Var.a(bjd.class, zpd.a);
        r44Var.a(wid.class, fqd.a);
        r44Var.a(hid.class, znd.a);
        r44Var.a(zhd.class, fod.a);
        r44Var.a(ukd.class, hrd.a);
        r44Var.a(okd.class, prd.a);
        r44Var.a(mld.class, jsd.a);
        r44Var.a(gld.class, psd.a);
        r44Var.a(imd.class, mtd.a);
        r44Var.a(fmd.class, rtd.a);
        r44Var.a(tld.class, ssd.a);
        r44Var.a(qld.class, ysd.a);
        r44Var.a(bmd.class, etd.a);
        r44Var.a(wld.class, htd.a);
        r44Var.a(k6f.class, ohe.a);
        r44Var.a(m5f.class, vzd.a);
        r44Var.a(a6f.class, v5e.a);
        r44Var.a(w5f.class, p5e.a);
        r44Var.a(q5f.class, b2e.a);
        r44Var.a(g6f.class, ihe.a);
        r44Var.a(d6f.class, dhe.a);
        r44Var.a(n6f.class, the.a);
        r44Var.a(t5f.class, h3e.a);
        r44Var.a(y6f.class, ble.a);
        r44Var.a(w6f.class, fle.a);
        r44Var.a(q6f.class, vke.a);
        r44Var.a(q3f.class, bie.a);
        r44Var.a(xse.class, l3e.a);
        r44Var.a(qte.class, e4e.a);
        r44Var.a(sle.class, vud.a);
        r44Var.a(wre.class, r2e.a);
        r44Var.a(ite.class, u3e.a);
        r44Var.a(xqe.class, x0e.a);
        r44Var.a(cqe.class, c0e.a);
        r44Var.a(jqe.class, g0e.a);
        r44Var.a(zpe.class, zzd.a);
        r44Var.a(pqe.class, m0e.a);
        r44Var.a(yve.class, k5e.a);
        r44Var.a(sve.class, h5e.a);
        r44Var.a(vgd.class, dnd.a);
        r44Var.a(a5f.class, mje.a);
        r44Var.a(g5f.class, xje.a);
        r44Var.a(d5f.class, rje.a);
        r44Var.a(nle.class, kud.a);
        r44Var.a(noe.class, kyd.a);
        r44Var.a(ioe.class, gyd.a);
        r44Var.a(eoe.class, ayd.a);
        r44Var.a(qwe.class, b7e.a);
        r44Var.a(cxe.class, o7e.a);
        r44Var.a(wwe.class, i7e.a);
        r44Var.a(sid.class, mpd.a);
        r44Var.a(nid.class, spd.a);
        r44Var.a(sxe.class, i8e.a);
        r44Var.a(gye.class, aae.a);
        r44Var.a(wxe.class, o8e.a);
        r44Var.a(bye.class, t8e.a);
        r44Var.a(zjd.class, jqd.a);
        r44Var.a(ujd.class, oqd.a);
        r44Var.a(a4f.class, mie.a);
        r44Var.a(v3f.class, gie.a);
        r44Var.a(v4f.class, yie.a);
        r44Var.a(y4f.class, ije.a);
        r44Var.a(oze.class, rbe.a);
        r44Var.a(l0f.class, jce.a);
        r44Var.a(uze.class, xbe.a);
        r44Var.a(h0f.class, ece.a);
        r44Var.a(bld.class, xrd.a);
        r44Var.a(zkd.class, dsd.a);
        r44Var.a(ase.class, w2e.a);
        r44Var.a(hre.class, i2e.a);
        r44Var.a(iye.class, fae.a);
        r44Var.a(sye.class, qae.a);
        r44Var.a(mye.class, jae.a);
        r44Var.a(lkd.class, xqd.a);
        r44Var.a(dkd.class, brd.a);
    }

    @Override
    public final void g0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo4get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(dp8.a, new mb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(dp8.c, new mb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(xw9.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(dp8.b, new mb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= dp8.values().length) {
                            return new lb0(obj, hashMap);
                        }
                        okb.g("Not all priorities have been configured");
                        return null;
                    }
                    w3d.j("Null flags");
                    return null;
                }
                w3d.j("Null flags");
                return null;
            }
            w3d.j("Null flags");
            return null;
        }
        w3d.j("Null flags");
        return null;
    }

    @Override
    public final boolean h() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void h1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void i() {
        byte b2 = this.a;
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
    public final void j0(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean j1(s67 s67Var) {
        byte b2 = this.a;
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final dpb l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void m0(s1a s1aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void m2(bd2 bd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(p67 p67Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void onFailure(Exception exc) {
        f23 f23Var = si7.e;
        if (Log.isLoggable(f23Var.b, 6)) {
            String str = f23Var.c;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(z21 z21Var, j21 j21Var, vs0 vs0Var, z52 z52Var) {
        z21Var.setInOutOffset(z21Var.getMeasuredHeight());
        z52Var.accept(Float.valueOf(z21Var.getTranslationY()));
        qsa qsaVar = new qsa((Object) z21Var, z21.IN_OUT_OFFSET_Y, 0.0f);
        qsaVar.m.a(0.8f);
        qsaVar.m.b(400.0f);
        qsaVar.a(new x21(z21Var, vs0Var, (byte) 0));
        qsaVar.b(new w21(z52Var, z21Var, (byte) 1));
        qsaVar.h();
        j21Var.run();
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q0(bd2 bd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void r0() {
        byte b2 = this.a;
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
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
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void u(bd2 bd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m11.u(bd2Var.getContext(), str);
    }

    @Override
    public final rk0 v(String str, bg0 bg0Var, EnumMap enumMap) {
        w54 w54Var;
        int i;
        if (!str.isEmpty()) {
            if (bg0Var == bg0.d) {
                n44 n44Var = n44.a;
                if (enumMap.containsKey(n44Var)) {
                    w54Var = w54.valueOf(enumMap.get(n44Var).toString());
                } else {
                    w54Var = w54.L;
                }
                n44 n44Var2 = n44.c;
                if (enumMap.containsKey(n44Var2)) {
                    i = Integer.parseInt(enumMap.get(n44Var2).toString());
                } else {
                    i = 4;
                }
                sk0 sk0Var = (sk0) p44.b(str, w54Var, enumMap).f;
                if (sk0Var != null) {
                    int i2 = sk0Var.b;
                    int i3 = sk0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    rk0 rk0Var = new rk0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (sk0Var.e(i11, i9) == 1) {
                                rk0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return rk0Var;
                }
                okb.c();
                return null;
            }
            mo6.f(bg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        no5.i("Found empty contents");
        return null;
    }

    @Override
    public final void v1(bd2 bd2Var) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean x0(d47 d47Var) {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void z1() {
        byte b2 = this.a;
    }

    public iaf(byte b2) {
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

    private final void A2(bd2 bd2Var) {
    }

    private final void B0(bd2 bd2Var) {
    }

    private final void B2(bd2 bd2Var) {
    }

    private final void C2(bd2 bd2Var) {
    }

    private final void D2(bd2 bd2Var) {
    }

    private final void E2(bd2 bd2Var) {
    }

    private final void E3(int i) {
    }

    private final void F3(int i) {
    }

    private final void H1(bd2 bd2Var) {
    }

    private final void H2(bd2 bd2Var) {
    }

    private final void I(bd2 bd2Var) {
    }

    private final void I2(bd2 bd2Var) {
    }

    private final void J(bd2 bd2Var) {
    }

    private final void K3(s67 s67Var) {
    }

    private final void L0(bd2 bd2Var) {
    }

    private final void L3(s67 s67Var) {
    }

    private final void O0(bd2 bd2Var) {
    }

    private final void O1(bd2 bd2Var) {
    }

    private final void P1(bd2 bd2Var) {
    }

    private final void Q1(bd2 bd2Var) {
    }

    private final void R0(p67 p67Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(p67 p67Var) {
    }

    private final void S2(String str) {
    }

    private final void V0(bd2 bd2Var) {
    }

    private final void W0(bd2 bd2Var) {
    }

    private final void X2(bd2 bd2Var) {
    }

    private final void Y2(bd2 bd2Var) {
    }

    private final void b3(bd2 bd2Var) {
    }

    private final void c1(bd2 bd2Var) {
    }

    private final void c3(bd2 bd2Var) {
    }

    private final void d1(bd2 bd2Var) {
    }

    private final void d3(s67 s67Var) {
    }

    private final void e3(s67 s67Var) {
    }

    private final void f0(bd2 bd2Var) {
    }

    private final void f3(bd2 bd2Var) {
    }

    private final void g3(bd2 bd2Var) {
    }

    private final void j3(bd2 bd2Var) {
    }

    private final void k3(bd2 bd2Var) {
    }

    private final void m1(bd2 bd2Var) {
    }

    private final void o1(bd2 bd2Var) {
    }

    private final void p0(bd2 bd2Var) {
    }

    private final void t2(bd2 bd2Var) {
    }

    private final void u2(bd2 bd2Var) {
    }

    private final void x(bd2 bd2Var) {
    }

    private final void y(bd2 bd2Var) {
    }

    private final void z0(bd2 bd2Var) {
    }

    private final void z2(bd2 bd2Var) {
    }

    @Override
    public final void V(xg3 xg3Var) {
    }

    @Override
    public final void r(float f2) {
    }

    private final void B1(bd2 bd2Var, int i) {
    }

    private final void C1(bd2 bd2Var, int i) {
    }

    private final void D1(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void E1(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void T2(bd2 bd2Var, long j) {
    }

    private final void U2(bd2 bd2Var, long j) {
    }

    private final void Y0(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void Y1(bd2 bd2Var, int i) {
    }

    private final void Z1(bd2 bd2Var, int i) {
    }

    private final void a1(bd2 bd2Var, ir0 ir0Var) {
    }

    private final void e1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void g1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(bd2 bd2Var, z58 z58Var) {
    }

    private final void i3(bd2 bd2Var, z58 z58Var) {
    }

    private final void m3(bd2 bd2Var, boolean z) {
    }

    private final void n(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o3(bd2 bd2Var, boolean z) {
    }

    private final void q3(bd2 bd2Var, boolean z) {
    }

    private final void s3(bd2 bd2Var, boolean z) {
    }

    private final void t0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void v2(String str, String str2) {
    }

    private final void w2(String str, String str2) {
    }

    @Override
    public final void f(d47 d47Var, boolean z) {
    }

    private final void F0(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(bd2 bd2Var, float f2, float f3) {
    }

    private final void G2(bd2 bd2Var, float f2, float f3) {
    }

    private final void H0(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    private final void L2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void Z2(bd2 bd2Var, float f2, float f3) {
    }

    private final void a3(bd2 bd2Var, float f2, float f3) {
    }

    private final void f2(bd2 bd2Var, float f2, float f3) {
    }

    private final void g2(bd2 bd2Var, float f2, float f3) {
    }

    private final void j(bd2 bd2Var, float f2, float f3) {
    }

    private final void l(bd2 bd2Var, float f2, float f3) {
    }

    private final void n3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void p1(bd2 bd2Var, int i, int i2) {
    }

    private final void p3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void r3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void t3(bd2 bd2Var, boolean z, boolean z2) {
    }

    private final void x1(bd2 bd2Var, int i, int i2) {
    }

    private final void x2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void y2(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void N2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(bd2 bd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void S1(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void X1(bd2 bd2Var, float f2, float f3, boolean z) {
    }

    private final void n2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void o2(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void p2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void q2(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void r2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void s2(bd2 bd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void E0(bd2 bd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void A3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void B3(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
