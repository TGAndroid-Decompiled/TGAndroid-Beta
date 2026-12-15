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
public final class ohf implements et2, OnFailureListener, xcc, a97, h31, c6a, r40, bb4, ws6, sd2, ced, w59, t68, zl2 {
    public static ohf b;
    public final byte a;
    public static final ohf c = new ohf((byte) 1);
    public static final ohf d = new ohf((byte) 2);
    public static final ohf e = new ohf((byte) 3);
    public static final ohf f = new ohf((byte) 4);
    public static final ohf h = new ohf((byte) 5);
    public static final ohf n = new ohf((byte) 6);
    public static final ohf r = new ohf((byte) 7);
    public static final ohf s = new ohf((byte) 8);
    public static final ohf w = new ohf((byte) 9);
    public static final ohf x = new ohf((byte) 10);
    public static final ohf y = new ohf((byte) 11);
    public static final ohf E = new ohf((byte) 12);

    public ohf(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, tu5 tu5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                acb acbVar = null;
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
                                    throw s68.c("The HOST string is present but empty");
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
                        acbVar = new acb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (acbVar != null) {
                            tu5Var.c(new zbb(str, str2, acbVar));
                            z = true;
                        } else {
                            throw s68.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw s68.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw s68.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw s68.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void H3(JsonReader jsonReader, tu5 tu5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    tu5Var.c(nextString);
                } else {
                    throw s68.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw s68.c("The PATHWAY-PRIORITY array is present but empty");
    }

    public static synchronized void M3() {
        synchronized (ohf.class) {
            if (b == null) {
                b = new ohf((byte) 0);
            }
        }
    }

    public static byte[] l3(wu5 wu5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(wu5Var.size());
        Iterator<E> it = wu5Var.iterator();
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            Bundle a = h73Var.a();
            Bitmap bitmap = h73Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                a7f.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(h73.x, byteArrayOutputStream.toByteArray());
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

    public static xg6 u3(wg6 wg6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (iOException instanceof uo5) {
            int i = ((uo5) iOException).c;
            if (i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) {
                if (!wg6Var.e) {
                    if (wg6Var.a(1)) {
                        return new xg6(1, 300000L);
                    }
                    if (wg6Var.a(2)) {
                        return new xg6(2, 60000L);
                    }
                    return null;
                } else if (wg6Var.a(2)) {
                    return new xg6(2, 60000L);
                } else {
                    if (wg6Var.a(1)) {
                        return new xg6(1, 300000L);
                    }
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static long w3(qd qdVar) {
        for (Throwable th = (IOException) qdVar.c; th != null; th = th.getCause()) {
            if (!(th instanceof s68) && !(th instanceof FileNotFoundException) && !(th instanceof ro5) && !(th instanceof gh6)) {
                if ((th instanceof fa3) && ((fa3) th).a == 2008) {
                    return -9223372036854775807L;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        return Math.min((qdVar.b - 1) * 1000, 5000);
    }

    public static short x3(short s2, short s3) {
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
    public final boolean A1(xa7 xa7Var) {
        byte b2 = this.a;
        return ds1.a(xa7Var);
    }

    @Override
    public final void B(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final zvb B2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void C() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void D0() {
        byte b2 = this.a;
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(ua7 ua7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object m = mo2Var.m(new j99(z96.class, Executor.class));
                m.getClass();
                return new l84((Executor) m);
            default:
                ArrayList arrayList = new ArrayList(mo2Var.H(djd.class));
                z6f.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, p07.e);
                return new lle((Context) mo2Var.a(Context.class), (djd) arrayList.get(0));
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean I(h87 h87Var) {
        return false;
    }

    @Override
    public final int I0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        v11.u(yd2Var.getContext(), str);
    }

    @Override
    public final void K(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean R() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void R0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(x3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final int W() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void W1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final um8 Y1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void Z(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override
    public final qw1 a0() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(String str, String str2) {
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
    public final void b0(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void b1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean b2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long c() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
        byte b2 = this.a;
    }

    @Override
    public final long d() {
        throw new NoSuchElementException();
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override
    public final void d2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e0(int i) {
        byte b2 = this.a;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    public final void f(k64 k64Var) {
        k64Var.a(l1f.class, qbe.a);
        k64Var.a(vbf.class, ype.a);
        k64Var.a(t1f.class, ube.a);
        k64Var.a(x2f.class, dce.a);
        k64Var.a(i2f.class, zbe.a);
        k64Var.a(q2f.class, kce.a);
        k64Var.a(mwe.class, p6e.a);
        k64Var.a(iwe.class, j6e.a);
        k64Var.a(mze.class, jae.a);
        k64Var.a(saf.class, doe.a);
        k64Var.a(cwe.class, c6e.a);
        k64Var.a(wve.class, y5e.a);
        k64Var.a(m4f.class, dfe.a);
        k64Var.a(lef.class, c9e.a);
        k64Var.a(yye.class, u9e.a);
        k64Var.a(iye.class, w8e.a);
        k64Var.a(s4f.class, ife.a);
        k64Var.a(haf.class, one.a);
        k64Var.a(kaf.class, une.a);
        k64Var.a(caf.class, jne.a);
        k64Var.a(o3f.class, mde.a);
        k64Var.a(hef.class, y1e.a);
        k64Var.a(u3f.class, sde.a);
        k64Var.a(c6f.class, aie.a);
        k64Var.a(q6f.class, rie.a);
        k64Var.a(n6f.class, lie.a);
        k64Var.a(h6f.class, eie.a);
        k64Var.a(m8f.class, ske.a);
        k64Var.a(q8f.class, xke.a);
        k64Var.a(x8f.class, xle.a);
        k64Var.a(u8f.class, qle.a);
        k64Var.a(i3f.class, fde.a);
        k64Var.a(c9f.class, dme.a);
        k64Var.a(h9f.class, jme.a);
        k64Var.a(l9f.class, pme.a);
        k64Var.a(o9f.class, ume.a);
        k64Var.a(y9f.class, bne.a);
        k64Var.a(u9f.class, fne.a);
        k64Var.a(j8f.class, uje.a);
        k64Var.a(s0f.class, gbe.a);
        k64Var.a(c8f.class, eke.a);
        k64Var.a(w7f.class, zje.a);
        k64Var.a(d8f.class, kke.a);
        k64Var.a(oaf.class, yne.a);
        k64Var.a(pcf.class, ure.a);
        k64Var.a(xte.class, t3e.a);
        k64Var.a(lte.class, g3e.a);
        k64Var.a(fte.class, a3e.a);
        k64Var.a(rte.class, l3e.a);
        k64Var.a(gue.class, c4e.a);
        k64Var.a(cue.class, y3e.a);
        k64Var.a(kue.class, f4e.a);
        k64Var.a(que.class, i4e.a);
        k64Var.a(vue.class, o4e.a);
        k64Var.a(ave.class, u4e.a);
        k64Var.a(fve.class, b5e.a);
        k64Var.a(ttd.class, f1e.a);
        k64Var.a(fud.class, o1e.a);
        k64Var.a(ytd.class, i1e.a);
        k64Var.a(i0f.class, xae.a);
        k64Var.a(qwe.class, w6e.a);
        k64Var.a(jod.class, oud.a);
        k64Var.a(god.class, tud.a);
        k64Var.a(zxe.class, x7e.a);
        k64Var.a(bpd.class, xud.a);
        k64Var.a(rod.class, cvd.a);
        k64Var.a(jqd.class, gxd.a);
        k64Var.a(eqd.class, mxd.a);
        k64Var.a(ppd.class, gvd.a);
        k64Var.a(hpd.class, mvd.a);
        k64Var.a(csd.class, pyd.a);
        k64Var.a(wrd.class, xyd.a);
        k64Var.a(usd.class, rzd.a);
        k64Var.a(osd.class, xzd.a);
        k64Var.a(qtd.class, u0e.a);
        k64Var.a(ntd.class, y0e.a);
        k64Var.a(btd.class, a0e.a);
        k64Var.a(ysd.class, g0e.a);
        k64Var.a(jtd.class, m0e.a);
        k64Var.a(etd.class, p0e.a);
        k64Var.a(qdf.class, uoe.a);
        k64Var.a(scf.class, c7e.a);
        k64Var.a(hdf.class, cde.a);
        k64Var.a(ddf.class, wce.a);
        k64Var.a(wcf.class, i9e.a);
        k64Var.a(mdf.class, ooe.a);
        k64Var.a(jdf.class, joe.a);
        k64Var.a(tdf.class, zoe.a);
        k64Var.a(adf.class, oae.a);
        k64Var.a(eef.class, hse.a);
        k64Var.a(cef.class, lse.a);
        k64Var.a(wdf.class, bse.a);
        k64Var.a(waf.class, hpe.a);
        k64Var.a(d0f.class, sae.a);
        k64Var.a(w0f.class, lbe.a);
        k64Var.a(yse.class, d2e.a);
        k64Var.a(cze.class, y9e.a);
        k64Var.a(o0f.class, bbe.a);
        k64Var.a(dye.class, e8e.a);
        k64Var.a(ixe.class, k7e.a);
        k64Var.a(pxe.class, o7e.a);
        k64Var.a(fxe.class, h7e.a);
        k64Var.a(vxe.class, t7e.a);
        k64Var.a(e3f.class, rce.a);
        k64Var.a(y2f.class, oce.a);
        k64Var.a(dod.class, lud.a);
        k64Var.a(gcf.class, sqe.a);
        k64Var.a(mcf.class, dre.a);
        k64Var.a(jcf.class, xqe.a);
        k64Var.a(tse.class, s1e.a);
        k64Var.a(tve.class, r5e.a);
        k64Var.a(ove.class, n5e.a);
        k64Var.a(kve.class, h5e.a);
        k64Var.a(w3f.class, hee.a);
        k64Var.a(i4f.class, uee.a);
        k64Var.a(c4f.class, oee.a);
        k64Var.a(aqd.class, twd.a);
        k64Var.a(vpd.class, zwd.a);
        k64Var.a(y4f.class, ofe.a);
        k64Var.a(m5f.class, ghe.a);
        k64Var.a(c5f.class, ufe.a);
        k64Var.a(h5f.class, zfe.a);
        k64Var.a(hrd.class, rxd.a);
        k64Var.a(crd.class, wxd.a);
        k64Var.a(gbf.class, spe.a);
        k64Var.a(bbf.class, mpe.a);
        k64Var.a(bcf.class, eqe.a);
        k64Var.a(ecf.class, oqe.a);
        k64Var.a(u6f.class, xie.a);
        k64Var.a(r7f.class, pje.a);
        k64Var.a(a7f.class, dje.a);
        k64Var.a(n7f.class, kje.a);
        k64Var.a(jsd.class, fzd.a);
        k64Var.a(hsd.class, lzd.a);
        k64Var.a(gze.class, dae.a);
        k64Var.a(nye.class, p9e.a);
        k64Var.a(o5f.class, lhe.a);
        k64Var.a(y5f.class, whe.a);
        k64Var.a(s5f.class, phe.a);
        k64Var.a(trd.class, fyd.a);
        k64Var.a(lrd.class, jyd.a);
    }

    @Override
    public final boolean f0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void f1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean f2(xa7 xa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final Object mo21get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(jv8.a, new vb0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(jv8.c, new vb0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(y2a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(jv8.b, new vb0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= jv8.values().length) {
                            return new ub0(obj, hashMap);
                        }
                        irb.b("Not all priorities have been configured");
                        return null;
                    }
                    oad.f("Null flags");
                    return null;
                }
                oad.f("Null flags");
                return null;
            }
            oad.f("Null flags");
            return null;
        }
        oad.f("Null flags");
        return null;
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
        o74 o74Var;
        int i;
        if (!str.isEmpty()) {
            if (kg0Var == kg0.d) {
                g64 g64Var = g64.a;
                if (enumMap.containsKey(g64Var)) {
                    o74Var = o74.valueOf(enumMap.get(g64Var).toString());
                } else {
                    o74Var = o74.L;
                }
                g64 g64Var2 = g64.c;
                if (enumMap.containsKey(g64Var2)) {
                    i = Integer.parseInt(enumMap.get(g64Var2).toString());
                } else {
                    i = 4;
                }
                cl0 cl0Var = (cl0) i64.b(str, o74Var, enumMap).f;
                if (cl0Var != null) {
                    int i2 = cl0Var.b;
                    int i3 = cl0Var.c;
                    int i4 = i << 1;
                    int i5 = i2 + i4;
                    int i6 = i4 + i3;
                    int max = Math.max(0, i5);
                    int max2 = Math.max(0, i6);
                    int min = Math.min(max / i5, max2 / i6);
                    int i7 = (max - (i2 * min)) / 2;
                    int i8 = (max2 - (i3 * min)) / 2;
                    bl0 bl0Var = new bl0(max, max2);
                    int i9 = 0;
                    while (i9 < i3) {
                        int i10 = i7;
                        int i11 = 0;
                        while (i11 < i2) {
                            if (cl0Var.e(i11, i9) == 1) {
                                bl0Var.d(i10, i8, min, min);
                            }
                            i11++;
                            i10 += min;
                        }
                        i9++;
                        i8 += min;
                    }
                    return bl0Var;
                }
                irb.a();
                return null;
            }
            ei6.i(kg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ei6.j("Found empty contents");
        return null;
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void j(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        i31Var.setInOutOffset(i31Var.getMeasuredHeight());
        p62Var.accept(Float.valueOf(i31Var.getTranslationY()));
        jza jzaVar = new jza((Object) i31Var, i31.IN_OUT_OFFSET_Y, 0.0f);
        jzaVar.m.a(0.8f);
        jzaVar.m.b(400.0f);
        jzaVar.a(new g31(i31Var, ct0Var, (byte) 0));
        jzaVar.b(new f31(p62Var, i31Var, (byte) 1));
        jzaVar.h();
        s21Var.run();
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void l0(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final wbc m0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void n0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void n1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        jza jzaVar = new jza(i31Var, i31.IN_OUT_OFFSET_Y, i31Var.getHeight());
        jzaVar.m.a(0.8f);
        jzaVar.m.b(400.0f);
        jzaVar.a(new qx0(t21Var, (byte) 2));
        jzaVar.b(new f31(dxVar, i31Var, (byte) 0));
        jzaVar.h();
        s21Var.run();
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void onFailure(Exception exc) {
        s33 s33Var = bn7.e;
        if (Log.isLoggable(s33Var.a, 6)) {
            String str = s33Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final void q2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void r(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(ga3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? ou5Var = new ou5(4);
                ?? ou5Var2 = new ou5(4);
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
                        H3(jsonReader, ou5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        G3(jsonReader, ou5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                fi9 f2 = ou5Var.f();
                if (!f2.isEmpty()) {
                    bcb bcbVar = new bcb(i, j, uri2, f2, ou5Var2.f());
                    jsonReader.close();
                    return bcbVar;
                }
                throw s68.c("PATHWAY-PRIORITY field is missing");
            }
            throw s68.c("Steering manifest JSON should be an object at root");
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
    public final void s1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void s2() {
        byte b2 = this.a;
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void t0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void t2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void u() {
        byte b2 = this.a;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    public final int v3(int i) {
        if (i == 7) {
            return 6;
        }
        return 3;
    }

    @Override
    public final void w0(u7a u7aVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void w1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean w2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final String x(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void y1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean z1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z2() {
        byte b2 = this.a;
    }

    public ohf(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void B3() {
    }

    private final void C1() {
    }

    private final void E3() {
    }

    private final void F1() {
    }

    private final void F3() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void K3() {
    }

    private final void L() {
    }

    private final void L3() {
    }

    private final void M() {
    }

    private final void p() {
    }

    private final void v() {
    }

    @Override
    public final void finish() {
    }

    private final void A(yd2 yd2Var) {
    }

    private final void A0(ua7 ua7Var) {
    }

    private final void A2(yd2 yd2Var) {
    }

    private final void B0(ua7 ua7Var) {
    }

    private final void C2(yd2 yd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D2(yd2 yd2Var) {
    }

    private final void D3(int i) {
    }

    private final void E0(yd2 yd2Var) {
    }

    private final void F(yd2 yd2Var) {
    }

    private final void H2(yd2 yd2Var) {
    }

    private final void I2(yd2 yd2Var) {
    }

    private final void I3(xa7 xa7Var) {
    }

    private final void J0(yd2 yd2Var) {
    }

    private final void J3(xa7 xa7Var) {
    }

    private final void M0(yd2 yd2Var) {
    }

    private final void O(yd2 yd2Var) {
    }

    private final void O0(yd2 yd2Var) {
    }

    private final void R2(String str) {
    }

    private final void S(yd2 yd2Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void U0(yd2 yd2Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void b3(yd2 yd2Var) {
    }

    private final void c3(yd2 yd2Var) {
    }

    private final void d3(xa7 xa7Var) {
    }

    private final void e3(xa7 xa7Var) {
    }

    private final void f3(yd2 yd2Var) {
    }

    private final void g2(yd2 yd2Var) {
    }

    private final void g3(yd2 yd2Var) {
    }

    private final void h0(yd2 yd2Var) {
    }

    private final void i0(yd2 yd2Var) {
    }

    private final void i1(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void k3(yd2 yd2Var) {
    }

    private final void l1(yd2 yd2Var) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m1(yd2 yd2Var) {
    }

    private final void q1(yd2 yd2Var) {
    }

    private final void r2(yd2 yd2Var) {
    }

    private final void s0(yd2 yd2Var) {
    }

    private final void v0(yd2 yd2Var) {
    }

    private final void v2(yd2 yd2Var) {
    }

    private final void w(yd2 yd2Var) {
    }

    private final void x2(yd2 yd2Var) {
    }

    private final void z(yd2 yd2Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void y(ji3 ji3Var) {
    }

    private final void K0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void L0(yd2 yd2Var, rr0 rr0Var) {
    }

    private final void P0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void S0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void T(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T2(yd2 yd2Var, long j) {
    }

    private final void U2(yd2 yd2Var, long j) {
    }

    private final void V(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void Y0(yd2 yd2Var, int i) {
    }

    private final void c1(yd2 yd2Var, int i) {
    }

    private final void g1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void h3(yd2 yd2Var, ec8 ec8Var) {
    }

    private final void i3(yd2 yd2Var, ec8 ec8Var) {
    }

    private final void l(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m2(String str, String str2) {
    }

    private final void m3(yd2 yd2Var, boolean z) {
    }

    private final void n(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void n2(String str, String str2) {
    }

    private final void o3(yd2 yd2Var, boolean z) {
    }

    private final void q3(yd2 yd2Var, boolean z) {
    }

    private final void s3(yd2 yd2Var, boolean z) {
    }

    private final void v1(yd2 yd2Var, int i) {
    }

    private final void x1(yd2 yd2Var, int i) {
    }

    @Override
    public final void e(h87 h87Var, boolean z) {
    }

    private final void F2(yd2 yd2Var, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, float f2, float f3) {
    }

    private final void K1(yd2 yd2Var, float f2, float f3) {
    }

    private final void L2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void O1(yd2 yd2Var, float f2, float f3) {
    }

    private final void V0(yd2 yd2Var, int i, int i2) {
    }

    private final void W0(yd2 yd2Var, int i, int i2) {
    }

    private final void Z2(yd2 yd2Var, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, float f2, float f3) {
    }

    private final void g(yd2 yd2Var, float f2, float f3) {
    }

    private final void k(yd2 yd2Var, float f2, float f3) {
    }

    private final void n3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void o2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void q0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void r3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void t3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void N2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void P2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void R1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void r1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void u1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void T1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void U1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void V2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void Z1(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void e2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void j0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void p0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y3(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
