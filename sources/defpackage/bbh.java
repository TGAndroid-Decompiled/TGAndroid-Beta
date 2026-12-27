package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;
public final class bbh implements b23, Continuation, b7e, uaf, t12, l95, oua, g60, cc3, zz6, pf2, je9, xe8, xn2 {
    public static bbh b;
    public final byte a;
    public static final bbh c = new bbh((byte) 1);
    public static final bbh d = new bbh((byte) 2);
    public static final bbh e = new bbh((byte) 3);
    public static final bbh f = new bbh((byte) 4);
    public static final bbh h = new bbh((byte) 5);
    public static final bbh n = new bbh((byte) 6);
    public static final bbh r = new bbh((byte) 7);
    public static final bbh s = new bbh((byte) 8);
    public static final bbh w = new bbh((byte) 9);
    public static final bbh x = new bbh((byte) 10);
    public static final bbh y = new bbh((byte) 11);
    public static final bbh H = new bbh((byte) 12);
    public static final bbh I = new bbh((byte) 13);

    public bbh(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (bbh.class) {
            if (b == null) {
                b = new bbh((byte) 0);
            }
        }
    }

    public static xta E1(yhg yhgVar) {
        return new xta(System.currentTimeMillis() + 3600000, new x50(8), new a30(true, false, false), 10.0d, 1.2d, 60);
    }

    public static w13 i4(Editable editable, int i) {
        Object[] objArr = (w13[]) editable.getSpans(0, editable.length(), w13.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    w13 w13Var = objArr[i2];
                    if (w13Var.a == i) {
                        return w13Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean j4(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = v13.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new ao(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), ao.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (ao) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        } else if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new w13(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object i4 = i4(editable, 0);
            if (i4 != null) {
                int spanStart2 = editable.getSpanStart(i4);
                editable.removeSpan(i4);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(i4, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = v13.a("language", attributes);
                if (a2 == null) {
                    a2 = v13.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = v13.a("lng", attributes);
                }
                editable.setSpan(new w13(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object i42 = i4(editable, 1);
            if (i42 != null) {
                int spanStart3 = editable.getSpanStart(i42);
                editable.removeSpan(i42);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(i42, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = v13.a("class", attributes);
                    if (v13.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new w13(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                w13[] w13VarArr = (w13[]) editable.getSpans(0, editable.length(), w13.class);
                for (int length2 = w13VarArr.length - 1; length2 >= 0; length2--) {
                    w13 w13Var = w13VarArr[length2];
                    if (editable.getSpanFlags(w13Var) == 17 && ((b2 = w13Var.a) == 2 || b2 == 3)) {
                        obj = w13Var;
                        break;
                    }
                }
                if (obj != null) {
                    int spanStart4 = editable.getSpanStart(obj);
                    editable.removeSpan(obj);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(obj, spanStart4, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new w13(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object i43 = i4(editable, 3);
                if (i43 != null) {
                    int spanStart5 = editable.getSpanStart(i43);
                    editable.removeSpan(i43);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(i43, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static void s4(JsonReader jsonReader, r06 r06Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                qlb qlbVar = null;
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
                                    throw we8.c("The HOST string is present but empty");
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
                        qlbVar = new qlb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (qlbVar != null) {
                            r06Var.c(new plb(str, str2, qlbVar));
                            z = true;
                        } else {
                            throw we8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw we8.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw we8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw we8.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void t4(JsonReader jsonReader, r06 r06Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    r06Var.c(nextString);
                } else {
                    throw we8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw we8.c("The PATHWAY-PRIORITY array is present but empty");
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void A1() {
        byte b2 = this.a;
    }

    @Override
    public final void B(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean B1(ao aoVar) {
        byte b2 = this.a;
        return false;
    }

    public final boolean C1(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final gx1 D() {
        return null;
    }

    @Override
    public final void D0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    public final void D1(String str) {
        if (C1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void F(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                po6.j(ayb.i(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
                return;
            }
            int remaining = shortBuffer.remaining() / i3;
            int ceil = (int) Math.ceil((i2 / i) * remaining);
            int i4 = remaining - ceil;
            float f2 = ceil;
            float f3 = f2 / f2;
            float f4 = i4;
            float f5 = f4 / f4;
            while (ceil > 0 && i4 > 0) {
                if (f3 >= f5) {
                    shortBuffer2.put(shortBuffer.get());
                    if (i3 == 2) {
                        shortBuffer2.put(shortBuffer.get());
                    }
                    ceil--;
                    f3 = ceil / f2;
                } else {
                    shortBuffer.position(shortBuffer.position() + i3);
                    i4--;
                    f5 = i4 / f4;
                }
            }
            return;
        }
        po6.j("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void J1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final yu8 K1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void L1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean M1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void P(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void Q0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void R(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final by1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V0() {
        return false;
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final Object Y0(Uri uri, ic3 ic3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(ic3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? m06Var = new m06(4);
                ?? m06Var2 = new m06(4);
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
                        t4(jsonReader, m06Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        s4(jsonReader, m06Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                tq9 g = m06Var.g();
                if (!g.isEmpty()) {
                    rlb rlbVar = new rlb(i, j, uri2, g, m06Var2.g());
                    jsonReader.close();
                    return rlbVar;
                }
                throw we8.c("PATHWAY-PRIORITY field is missing");
            }
            throw we8.c("Steering manifest JSON should be an object at root");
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
    public final boolean Y1(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Z(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Z0(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        switch (this.a) {
            case 11:
                return (byte[]) obj;
            default:
                return (byte[]) obj;
        }
    }

    @Override
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final xta c1(yhg yhgVar, JSONObject jSONObject) {
        return E1(yhgVar);
    }

    @Override
    public final void c2(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final ec3 createDataSource() {
        return new ji0(false);
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean d0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final int e() {
        return 0;
    }

    @Override
    public final void e0(vh7 vh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final TLRPC.Peer f() {
        return null;
    }

    @Override
    public final void f0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo11get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(q39.a, new ed0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(q39.c, new ed0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(aca.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(q39.b, new ed0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= q39.values().length) {
                            return new dd0(obj, hashMap);
                        }
                        dld.b("Not all priorities have been configured");
                        return null;
                    }
                    yaf.i("Null flags");
                    return null;
                }
                yaf.i("Null flags");
                return null;
            }
            yaf.i("Null flags");
            return null;
        }
        yaf.i("Null flags");
        return null;
    }

    @Override
    public final defpackage.jm0 h0(java.lang.String r21, defpackage.th0 r22, java.util.EnumMap r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbh.h0(java.lang.String, th0, java.util.EnumMap):jm0");
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void i0(wf2 wf2Var) {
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

    @Override
    public final void j() {
        byte b2 = this.a;
    }

    @Override
    public final long j0() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        byte b2 = this.a;
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k2() {
        byte b2 = this.a;
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final rpd l2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void m1(sh7 sh7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m2(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n(wf2 wf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void q0() {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final long t() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final Object then(Task task) {
        zp zpVar = aj4.r;
        return null;
    }

    @Override
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void w(wf2 wf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final TL_stories.StoryItem w0() {
        return null;
    }

    @Override
    public final void w1(wf2 wf2Var) {
        byte b2 = this.a;
    }

    public final void w4(String str) {
        if (C1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean x1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long y() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    public final void z4(String str, Exception exc) {
        if (C1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void Q1() {
    }

    private final void R1() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void b2() {
    }

    private final void f2() {
    }

    private final void m4() {
    }

    private final void n4() {
    }

    private final void q4() {
    }

    private final void r4() {
    }

    private final void x4() {
    }

    private final void y3() {
    }

    private final void y4() {
    }

    private final void z3() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void H0() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void N0() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c0() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n1() {
    }

    @Override
    public final void q1() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void z1() {
    }

    private final void A2(wf2 wf2Var) {
    }

    private final void B2(wf2 wf2Var) {
    }

    private final void E2(wf2 wf2Var) {
    }

    private final void F2(wf2 wf2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(wf2 wf2Var) {
    }

    private final void J2(wf2 wf2Var) {
    }

    private final void M3(wf2 wf2Var) {
    }

    private final void N3(wf2 wf2Var) {
    }

    private final void Q2(wf2 wf2Var) {
    }

    private final void Q3(wf2 wf2Var) {
    }

    private final void R2(wf2 wf2Var) {
    }

    private final void R3(wf2 wf2Var) {
    }

    private final void S2(wf2 wf2Var) {
    }

    private final void S3(vh7 vh7Var) {
    }

    private final void T1(wf2 wf2Var) {
    }

    private final void T2(wf2 wf2Var) {
    }

    private final void T3(vh7 vh7Var) {
    }

    private final void U3(wf2 wf2Var) {
    }

    private final void V3(wf2 wf2Var) {
    }

    private final void X1(wf2 wf2Var) {
    }

    private final void Y3(wf2 wf2Var) {
    }

    private final void Z1(wf2 wf2Var) {
    }

    private final void Z3(wf2 wf2Var) {
    }

    private final void a2(wf2 wf2Var) {
    }

    private final void g2(wf2 wf2Var) {
    }

    private final void i3(wf2 wf2Var) {
    }

    private final void j3(wf2 wf2Var) {
    }

    private final void n2(wf2 wf2Var) {
    }

    private final void o3(wf2 wf2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(wf2 wf2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(wf2 wf2Var) {
    }

    private final void q3(wf2 wf2Var) {
    }

    private final void r2(wf2 wf2Var) {
    }

    private final void r3(wf2 wf2Var) {
    }

    private final void s3(wf2 wf2Var) {
    }

    private final void t3(wf2 wf2Var) {
    }

    private final void u4(vh7 vh7Var) {
    }

    private final void v4(vh7 vh7Var) {
    }

    private final void w2(wf2 wf2Var) {
    }

    private final void w3(wf2 wf2Var) {
    }

    private final void x2(wf2 wf2Var) {
    }

    private final void x3(wf2 wf2Var) {
    }

    private final void y2(sh7 sh7Var) {
    }

    private final void z2(sh7 sh7Var) {
    }

    @Override
    public final void K0(CharSequence charSequence) {
    }

    @Override
    public final void M(o95 o95Var) {
    }

    @Override
    public final void e1(int i) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void m0(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    private final void C2(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void D2(wf2 wf2Var, ct0 ct0Var) {
    }

    private final void G2(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(wf2 wf2Var, long j) {
    }

    private final void J3(wf2 wf2Var, long j) {
    }

    private final void M2(wf2 wf2Var, int i) {
    }

    private final void N1(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void N2(wf2 wf2Var, int i) {
    }

    private final void O1(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P2(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void W2(wf2 wf2Var, int i) {
    }

    private final void W3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void X2(wf2 wf2Var, int i) {
    }

    private final void X3(wf2 wf2Var, vc8 vc8Var) {
    }

    private final void a4(wf2 wf2Var, boolean z) {
    }

    private final void c4(wf2 wf2Var, boolean z) {
    }

    private final void e4(wf2 wf2Var, boolean z) {
    }

    private final void g4(wf2 wf2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s(float f2, int i) {
    }

    private final void A3(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void G1(wf2 wf2Var, float f2, float f3) {
    }

    private final void I1(wf2 wf2Var, float f2, float f3) {
    }

    private final void K2(wf2 wf2Var, int i, int i2) {
    }

    private final void L2(wf2 wf2Var, int i, int i2) {
    }

    private final void O3(wf2 wf2Var, float f2, float f3) {
    }

    private final void P3(wf2 wf2Var, float f2, float f3) {
    }

    private final void a3(wf2 wf2Var, float f2, float f3) {
    }

    private final void b3(wf2 wf2Var, float f2, float f3) {
    }

    private final void b4(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void d4(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void f4(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void h4(wf2 wf2Var, boolean z, boolean z2) {
    }

    private final void m3(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(wf2 wf2Var, float f2, float f3) {
    }

    private final void v2(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(wf2 wf2Var, float f2, float f3) {
    }

    @Override
    public final void A0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void J0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void V2(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    private final void c3(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
