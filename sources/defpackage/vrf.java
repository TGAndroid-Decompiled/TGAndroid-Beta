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
public final class vrf implements j23, Continuation, xnc, prd, a22, r95, wua, i60, kc3, h07, xf2, me9, cf8, fo2 {
    public static vrf b;
    public final byte a;
    public static final vrf c = new vrf((byte) 1);
    public static final vrf d = new vrf((byte) 2);
    public static final vrf e = new vrf((byte) 3);
    public static final vrf f = new vrf((byte) 4);
    public static final vrf h = new vrf((byte) 5);
    public static final vrf n = new vrf((byte) 6);
    public static final vrf r = new vrf((byte) 7);
    public static final vrf s = new vrf((byte) 8);
    public static final vrf w = new vrf((byte) 9);
    public static final vrf x = new vrf((byte) 10);
    public static final vrf y = new vrf((byte) 11);
    public static final vrf H = new vrf((byte) 12);
    public static final vrf I = new vrf((byte) 13);

    public vrf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (vrf.class) {
            if (b == null) {
                b = new vrf((byte) 0);
            }
        }
    }

    public static eua K1(sye syeVar) {
        return new eua(System.currentTimeMillis() + 3600000, new z50(8), new c30(true, false, false), 10.0d, 1.2d, 60);
    }

    public static e23 i4(Editable editable, int i) {
        Object[] objArr = (e23[]) editable.getSpans(0, editable.length(), e23.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    e23 e23Var = objArr[i2];
                    if (e23Var.a == i) {
                        return e23Var;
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
                String a = d23.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new co(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), co.class);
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
                Object obj2 = (co) obj;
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
                editable.setSpan(new e23(0), editable.length(), editable.length(), 17);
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
                String a2 = d23.a("language", attributes);
                if (a2 == null) {
                    a2 = d23.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = d23.a("lng", attributes);
                }
                editable.setSpan(new e23(a2), editable.length(), editable.length(), 17);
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
                    String a3 = d23.a("class", attributes);
                    if (d23.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new e23(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                e23[] e23VarArr = (e23[]) editable.getSpans(0, editable.length(), e23.class);
                for (int length2 = e23VarArr.length - 1; length2 >= 0; length2--) {
                    e23 e23Var = e23VarArr[length2];
                    if (editable.getSpanFlags(e23Var) == 17 && ((b2 = e23Var.a) == 2 || b2 == 3)) {
                        obj = e23Var;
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
                    editable.setSpan(new e23(3), editable.length(), editable.length(), 17);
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

    public static void s4(JsonReader jsonReader, z06 z06Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                xlb xlbVar = null;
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
                                    throw bf8.c("The HOST string is present but empty");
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
                        xlbVar = new xlb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (xlbVar != null) {
                            z06Var.c(new wlb(str, str2, xlbVar));
                            z = true;
                        } else {
                            throw bf8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw bf8.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw bf8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw bf8.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void t4(JsonReader jsonReader, z06 z06Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    z06Var.c(nextString);
                } else {
                    throw bf8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw bf8.c("The PATHWAY-PRIORITY array is present but empty");
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final long B() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void C0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    public final boolean D1(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final void E(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    public final void F1(String str) {
        if (D1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void G1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final cv8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void I1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean J1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final nx1 K() {
        return null;
    }

    @Override
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i >= i2) {
            if (i3 != 1 && i3 != 2) {
                wo6.j(dg9.m(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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
        wo6.j("Illegal use of DownsampleAudioResampler");
    }

    @Override
    public final void L0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void M0(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void M1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void O(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final iy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void R0() {
        byte b2 = this.a;
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void S(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void W(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void X0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean Y0() {
        return false;
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final void Z1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final void a2() {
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
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object b1(Uri uri, qc3 qc3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(qc3Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? u06Var = new u06(4);
                ?? u06Var2 = new u06(4);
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
                        t4(jsonReader, u06Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        s4(jsonReader, u06Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                zq9 g = u06Var.g();
                if (!g.isEmpty()) {
                    ylb ylbVar = new ylb(i, j, uri2, g, u06Var2.g());
                    jsonReader.close();
                    return ylbVar;
                }
                throw bf8.c("PATHWAY-PRIORITY field is missing");
            }
            throw bf8.c("Steering manifest JSON should be an object at root");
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
    public final void b2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c0(fi7 fi7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final mc3 createDataSource() {
        return new mi0(false);
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final void d0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final int e() {
        return 0;
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean e1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean e2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        byte b2 = this.a;
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final TLRPC.Peer g() {
        return null;
    }

    @Override
    public final void g0(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void g2() {
        byte b2 = this.a;
    }

    @Override
    public final Object mo24get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(v39.a, new gd0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(v39.c, new gd0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(ica.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(v39.b, new gd0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= v39.values().length) {
                            return new fd0(obj, hashMap);
                        }
                        w5c.h("Not all priorities have been configured");
                        return null;
                    }
                    uod.j("Null flags");
                    return null;
                }
                uod.j("Null flags");
                return null;
            }
            uod.j("Null flags");
            return null;
        }
        uod.j("Null flags");
        return null;
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final n6c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void i2(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void j() {
        byte b2 = this.a;
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void j1(ci7 ci7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void k(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final eua k1(sye syeVar, JSONObject jSONObject) {
        return K1(syeVar);
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void n0(eg2 eg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void o0() {
        byte b2 = this.a;
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void q() {
        byte b2 = this.a;
    }

    @Override
    public final defpackage.mm0 q0(java.lang.String r21, defpackage.wh0 r22, java.util.EnumMap r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vrf.q0(java.lang.String, wh0, java.util.EnumMap):mm0");
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void s1(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int t0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final boolean t1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object then(Task task) {
        bq bqVar = hj4.r;
        return null;
    }

    @Override
    public final long u() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final long u0() {
        throw new NoSuchElementException();
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void v(eg2 eg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final int w0() {
        return 0;
    }

    public final void w4(String str) {
        if (D1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1() {
        byte b2 = this.a;
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final TL_stories.StoryItem y0() {
        return null;
    }

    @Override
    public final boolean y1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void z(eg2 eg2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean z0(long j) {
        return false;
    }

    public final void z4(String str, Exception exc) {
        if (D1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void U1() {
    }

    private final void W1() {
    }

    private final void Y2() {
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
    public final void H0() {
    }

    @Override
    public final void J() {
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
    public final void U0() {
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
    public final void f0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void m() {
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
    public final void z1() {
    }

    private final void A2(eg2 eg2Var) {
    }

    private final void B2(eg2 eg2Var) {
    }

    private final void E2(eg2 eg2Var) {
    }

    private final void F2(eg2 eg2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(eg2 eg2Var) {
    }

    private final void J2(eg2 eg2Var) {
    }

    private final void M3(eg2 eg2Var) {
    }

    private final void N3(eg2 eg2Var) {
    }

    private final void Q2(eg2 eg2Var) {
    }

    private final void Q3(eg2 eg2Var) {
    }

    private final void R2(eg2 eg2Var) {
    }

    private final void R3(eg2 eg2Var) {
    }

    private final void S2(eg2 eg2Var) {
    }

    private final void S3(fi7 fi7Var) {
    }

    private final void T2(eg2 eg2Var) {
    }

    private final void T3(fi7 fi7Var) {
    }

    private final void U3(eg2 eg2Var) {
    }

    private final void V3(eg2 eg2Var) {
    }

    private final void X1(eg2 eg2Var) {
    }

    private final void Y1(eg2 eg2Var) {
    }

    private final void Y3(eg2 eg2Var) {
    }

    private final void Z3(eg2 eg2Var) {
    }

    private final void c2(eg2 eg2Var) {
    }

    private final void i3(eg2 eg2Var) {
    }

    private final void j2(eg2 eg2Var) {
    }

    private final void j3(eg2 eg2Var) {
    }

    private final void m2(eg2 eg2Var) {
    }

    private final void n2(eg2 eg2Var) {
    }

    private final void o3(eg2 eg2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(eg2 eg2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(eg2 eg2Var) {
    }

    private final void q3(eg2 eg2Var) {
    }

    private final void r2(eg2 eg2Var) {
    }

    private final void r3(eg2 eg2Var) {
    }

    private final void s3(eg2 eg2Var) {
    }

    private final void t3(eg2 eg2Var) {
    }

    private final void u4(fi7 fi7Var) {
    }

    private final void v4(fi7 fi7Var) {
    }

    private final void w2(eg2 eg2Var) {
    }

    private final void w3(eg2 eg2Var) {
    }

    private final void x2(eg2 eg2Var) {
    }

    private final void x3(eg2 eg2Var) {
    }

    private final void y2(ci7 ci7Var) {
    }

    private final void z2(ci7 ci7Var) {
    }

    @Override
    public final void W0(CharSequence charSequence) {
    }

    @Override
    public final void Z(u95 u95Var) {
    }

    @Override
    public final void i(float f2) {
    }

    @Override
    public final void l(boolean z) {
    }

    @Override
    public final void m1(int i) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void v1(boolean z) {
    }

    @Override
    public final void x(boolean z) {
    }

    private final void C2(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void D2(eg2 eg2Var, ht0 ht0Var) {
    }

    private final void G2(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(eg2 eg2Var, long j) {
    }

    private final void J3(eg2 eg2Var, long j) {
    }

    private final void M2(eg2 eg2Var, int i) {
    }

    private final void N2(eg2 eg2Var, int i) {
    }

    private final void O1(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P1(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void P2(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void W2(eg2 eg2Var, int i) {
    }

    private final void W3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void X2(eg2 eg2Var, int i) {
    }

    private final void X3(eg2 eg2Var, ad8 ad8Var) {
    }

    private final void a4(eg2 eg2Var, boolean z) {
    }

    private final void c4(eg2 eg2Var, boolean z) {
    }

    private final void e4(eg2 eg2Var, boolean z) {
    }

    private final void g4(eg2 eg2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t(float f2, int i) {
    }

    private final void A3(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void K2(eg2 eg2Var, int i, int i2) {
    }

    private final void L1(eg2 eg2Var, float f2, float f3) {
    }

    private final void L2(eg2 eg2Var, int i, int i2) {
    }

    private final void N1(eg2 eg2Var, float f2, float f3) {
    }

    private final void O3(eg2 eg2Var, float f2, float f3) {
    }

    private final void P3(eg2 eg2Var, float f2, float f3) {
    }

    private final void a3(eg2 eg2Var, float f2, float f3) {
    }

    private final void b3(eg2 eg2Var, float f2, float f3) {
    }

    private final void b4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void d4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void f4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void h4(eg2 eg2Var, boolean z, boolean z2) {
    }

    private final void m3(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(eg2 eg2Var, float f2, float f3) {
    }

    private final void v2(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(eg2 eg2Var, float f2, float f3) {
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(eg2 eg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void V2(eg2 eg2Var, float f2, float f3, boolean z) {
    }

    private final void c3(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(eg2 eg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(eg2 eg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
