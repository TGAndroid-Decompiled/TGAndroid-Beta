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
public final class ipf implements h13, Continuation, tlc, apd, c12, i85, fta, i50, gb3, wy6, ve2, uc9, nd8, cn2 {
    public static ipf b;
    public final byte a;
    public static final ipf c = new ipf((byte) 1);
    public static final ipf d = new ipf((byte) 2);
    public static final ipf e = new ipf((byte) 3);
    public static final ipf f = new ipf((byte) 4);
    public static final ipf h = new ipf((byte) 5);
    public static final ipf n = new ipf((byte) 6);
    public static final ipf r = new ipf((byte) 7);
    public static final ipf s = new ipf((byte) 8);
    public static final ipf w = new ipf((byte) 9);
    public static final ipf x = new ipf((byte) 10);
    public static final ipf y = new ipf((byte) 11);
    public static final ipf H = new ipf((byte) 12);
    public static final ipf I = new ipf((byte) 13);

    public ipf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (ipf.class) {
            if (b == null) {
                b = new ipf((byte) 0);
            }
        }
    }

    public static nsa I1(ewe eweVar) {
        return new nsa(System.currentTimeMillis() + 3600000, new z40(8), new b20(true, false, false), 10.0d, 1.2d, 60);
    }

    public static c13 i4(Editable editable, int i) {
        Object[] objArr = (c13[]) editable.getSpans(0, editable.length(), c13.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    c13 c13Var = objArr[i2];
                    if (c13Var.a == i) {
                        return c13Var;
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
                String a = b13.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new cn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), cn.class);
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
                Object obj2 = (cn) obj;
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
                editable.setSpan(new c13(0), editable.length(), editable.length(), 17);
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
                String a2 = b13.a("language", attributes);
                if (a2 == null) {
                    a2 = b13.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = b13.a("lng", attributes);
                }
                editable.setSpan(new c13(a2), editable.length(), editable.length(), 17);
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
                    String a3 = b13.a("class", attributes);
                    if (b13.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new c13(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                c13[] c13VarArr = (c13[]) editable.getSpans(0, editable.length(), c13.class);
                for (int length2 = c13VarArr.length - 1; length2 >= 0; length2--) {
                    c13 c13Var = c13VarArr[length2];
                    if (editable.getSpanFlags(c13Var) == 17 && ((b2 = c13Var.a) == 2 || b2 == 3)) {
                        obj = c13Var;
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
                    editable.setSpan(new c13(3), editable.length(), editable.length(), 17);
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

    public static void s4(JsonReader jsonReader, sz5 sz5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                zjb zjbVar = null;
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
                                    throw md8.c("The HOST string is present but empty");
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
                        zjbVar = new zjb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (zjbVar != null) {
                            sz5Var.c(new yjb(str, str2, zjbVar));
                            z = true;
                        } else {
                            throw md8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw md8.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw md8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw md8.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void t4(JsonReader jsonReader, sz5 sz5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    sz5Var.c(nextString);
                } else {
                    throw md8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw md8.c("The PATHWAY-PRIORITY array is present but empty");
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final long B() {
        throw new NoSuchElementException();
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    public final boolean C1(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final void D0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void E(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final ow1 F() {
        return null;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    public final void F1(String str) {
        if (C1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final void G1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final qt8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                nn6.k(le9.l(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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
        nn6.k("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final void L0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean N() {
        return true;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final int P() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final int R(bf2 bf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void S(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0() {
        byte b2 = this.a;
    }

    @Override
    public final jx1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void T0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void W1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X0() {
        return false;
    }

    @Override
    public final void X1() {
        byte b2 = this.a;
    }

    @Override
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override
    public final void Y0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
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
    public final Object b1(Uri uri, mb3 mb3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(mb3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? nz5Var = new nz5(4);
                ?? nz5Var2 = new nz5(4);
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
                        t4(jsonReader, nz5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        s4(jsonReader, nz5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                hp9 g = nz5Var.g();
                if (!g.isEmpty()) {
                    akb akbVar = new akb(i, j, uri2, g, nz5Var2.g());
                    jsonReader.close();
                    return akbVar;
                }
                throw md8.c("PATHWAY-PRIORITY field is missing");
            }
            throw md8.c("Steering manifest JSON should be an object at root");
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
    public final boolean b2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ib3 createDataSource() {
        return new lh0(false);
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void d0(ug7 ug7Var) {
        byte b2 = this.a;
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
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final nsa e1(ewe eweVar, JSONObject jSONObject) {
        return I1(eweVar);
    }

    @Override
    public final l4c e2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final TLRPC.Peer f() {
        return null;
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object mo4get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(i29.a, new gc0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(i29.c, new gc0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(uaa.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(i29.b, new gc0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= i29.values().length) {
                            return new fc0(obj, hashMap);
                        }
                        wzb.b("Not all priorities have been configured");
                        return null;
                    }
                    ild.c("Null flags");
                    return null;
                }
                ild.c("Null flags");
                return null;
            }
            ild.c("Null flags");
            return null;
        }
        ild.c("Null flags");
        return null;
    }

    @Override
    public final void h0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        byte b2 = this.a;
        return fr1.a(ug7Var);
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void k() {
        byte b2 = this.a;
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void l1(rg7 rg7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void m(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long n0() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void p0() {
        byte b2 = this.a;
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers q() {
        return null;
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void r() {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.ml0 r0(java.lang.String r21, defpackage.vg0 r22, java.util.EnumMap r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ipf.r0(java.lang.String, vg0, java.util.EnumMap):ml0");
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void t1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final Object then(Task task) {
        bp bpVar = di4.r;
        return null;
    }

    @Override
    public final long u() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean u1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void v(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        byte b2 = this.a;
    }

    @Override
    public final int w0() {
        return 0;
    }

    public final void w4(String str) {
        if (C1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void y1() {
        byte b2 = this.a;
    }

    @Override
    public final void z(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    @Override
    public final boolean z1(cn cnVar) {
        byte b2 = this.a;
        return false;
    }

    public final void z4(String str, Exception exc) {
        if (C1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void V1() {
    }

    private final void Y2() {
    }

    private final void Z1() {
    }

    private final void Z2() {
    }

    private final void k2() {
    }

    private final void l2() {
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
    public final void A1() {
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void G() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void J0() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void n1() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x1() {
    }

    private final void A2(bf2 bf2Var) {
    }

    private final void B2(bf2 bf2Var) {
    }

    private final void E2(bf2 bf2Var) {
    }

    private final void F2(bf2 bf2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(bf2 bf2Var) {
    }

    private final void J2(bf2 bf2Var) {
    }

    private final void M3(bf2 bf2Var) {
    }

    private final void N3(bf2 bf2Var) {
    }

    private final void Q2(bf2 bf2Var) {
    }

    private final void Q3(bf2 bf2Var) {
    }

    private final void R2(bf2 bf2Var) {
    }

    private final void R3(bf2 bf2Var) {
    }

    private final void S2(bf2 bf2Var) {
    }

    private final void S3(ug7 ug7Var) {
    }

    private final void T2(bf2 bf2Var) {
    }

    private final void T3(ug7 ug7Var) {
    }

    private final void U3(bf2 bf2Var) {
    }

    private final void V3(bf2 bf2Var) {
    }

    private final void Y3(bf2 bf2Var) {
    }

    private final void Z3(bf2 bf2Var) {
    }

    private final void g2(bf2 bf2Var) {
    }

    private final void h2(bf2 bf2Var) {
    }

    private final void i2(bf2 bf2Var) {
    }

    private final void i3(bf2 bf2Var) {
    }

    private final void j2(bf2 bf2Var) {
    }

    private final void j3(bf2 bf2Var) {
    }

    private final void m2(bf2 bf2Var) {
    }

    private final void n2(bf2 bf2Var) {
    }

    private final void o3(bf2 bf2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(bf2 bf2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(bf2 bf2Var) {
    }

    private final void q3(bf2 bf2Var) {
    }

    private final void r2(bf2 bf2Var) {
    }

    private final void r3(bf2 bf2Var) {
    }

    private final void s3(bf2 bf2Var) {
    }

    private final void t3(bf2 bf2Var) {
    }

    private final void u4(ug7 ug7Var) {
    }

    private final void v4(ug7 ug7Var) {
    }

    private final void w2(bf2 bf2Var) {
    }

    private final void w3(bf2 bf2Var) {
    }

    private final void x2(bf2 bf2Var) {
    }

    private final void x3(bf2 bf2Var) {
    }

    private final void y2(rg7 rg7Var) {
    }

    private final void z2(rg7 rg7Var) {
    }

    @Override
    public final void V0(CharSequence charSequence) {
    }

    @Override
    public final void g0(l85 l85Var) {
    }

    @Override
    public final void h(float f2) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void o1(boolean z) {
    }

    @Override
    public final void s0(int i) {
    }

    @Override
    public final void x(boolean z) {
    }

    private final void C2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void D2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void G2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(bf2 bf2Var, long j) {
    }

    private final void J3(bf2 bf2Var, long j) {
    }

    private final void M2(bf2 bf2Var, int i) {
    }

    private final void N2(bf2 bf2Var, int i) {
    }

    private final void O2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void S1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void W2(bf2 bf2Var, int i) {
    }

    private final void W3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void X2(bf2 bf2Var, int i) {
    }

    private final void X3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void a4(bf2 bf2Var, boolean z) {
    }

    private final void c4(bf2 bf2Var, boolean z) {
    }

    private final void e4(bf2 bf2Var, boolean z) {
    }

    private final void g4(bf2 bf2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void s(float f2, int i) {
    }

    private final void A3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void K2(bf2 bf2Var, int i, int i2) {
    }

    private final void L1(bf2 bf2Var, float f2, float f3) {
    }

    private final void L2(bf2 bf2Var, int i, int i2) {
    }

    private final void N1(bf2 bf2Var, float f2, float f3) {
    }

    private final void O3(bf2 bf2Var, float f2, float f3) {
    }

    private final void P3(bf2 bf2Var, float f2, float f3) {
    }

    private final void a3(bf2 bf2Var, float f2, float f3) {
    }

    private final void b3(bf2 bf2Var, float f2, float f3) {
    }

    private final void b4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void d4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void f4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void h4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void m3(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(bf2 bf2Var, float f2, float f3) {
    }

    private final void v2(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(bf2 bf2Var, float f2, float f3) {
    }

    @Override
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void V2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void c3(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
