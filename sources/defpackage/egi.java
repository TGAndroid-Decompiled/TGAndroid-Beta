package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class egi implements ps2, wva, OnFailureListener, dye, c97, kk0, an0, k55, vmb, ev3, f93, bt6, hd2, e1g, m59, d78, il2 {
    public static egi b;
    public final byte a;
    public static final egi c = new egi((byte) 1);
    public static final egi d = new egi((byte) 2);
    public static final egi e = new egi((byte) 3);
    public static final egi f = new egi((byte) 4);
    public static final egi h = new egi((byte) 5);
    public static final egi n = new egi((byte) 6);
    public static final egi r = new egi((byte) 7);
    public static final egi s = new egi((byte) 8);
    public static final egi w = new egi((byte) 9);
    public static final egi x = new egi((byte) 10);
    public static final egi y = new egi((byte) 11);
    public static final egi H = new egi((byte) 12);

    public egi(byte b2) {
        this.a = b2;
    }

    public static void M3(JsonReader jsonReader, bv5 bv5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                iab iabVar = null;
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
                                    throw c78.c("The HOST string is present but empty");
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
                        iabVar = new iab(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str != null) {
                    if (str2 != null) {
                        if (iabVar != null) {
                            bv5Var.c(new hab(str, str2, iabVar));
                            z = true;
                        } else {
                            throw c78.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                        }
                    } else {
                        throw c78.c("ID field is missing in a PATHWAY-CLONE object");
                    }
                } else {
                    throw c78.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (z) {
            return;
        }
        throw c78.c("The PATHWAY-CLONES array is present but empty");
    }

    public static void N3(JsonReader jsonReader, bv5 bv5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (hashSet.add(nextString)) {
                    bv5Var.c(nextString);
                } else {
                    throw c78.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!hashSet.isEmpty()) {
            return;
        }
        throw c78.c("The PATHWAY-PRIORITY array is present but empty");
    }

    @Override
    public final void A(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean A0(j87 j87Var) {
        return false;
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean C0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void D1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override
    public final boolean E1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void F(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
        byte b2 = this.a;
    }

    @Override
    public final void H(od2 od2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void H0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void I1() {
        byte b2 = this.a;
    }

    @Override
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean J1(nn nnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
        x74 x74Var;
        int i;
        if (!str.isEmpty()) {
            if (ah0Var == ah0.d) {
                n64 n64Var = n64.a;
                if (enumMap.containsKey(n64Var)) {
                    x74Var = x74.valueOf(enumMap.get(n64Var).toString());
                } else {
                    x74Var = x74.L;
                }
                n64 n64Var2 = n64.c;
                if (enumMap.containsKey(n64Var2)) {
                    i = Integer.parseInt(enumMap.get(n64Var2).toString());
                    if (i < 0) {
                        ji6.l(emb.j(i, "Negative margin is not allowed: "));
                        return null;
                    }
                } else {
                    i = 4;
                }
                pl0 pl0Var = (pl0) q64.b(str, x74Var, enumMap).f;
                if (pl0Var != null) {
                    if (i >= 0) {
                        int i2 = pl0Var.b;
                        int i3 = pl0Var.c;
                        long j = i << 1;
                        long j2 = i2 + j;
                        long j3 = i3 + j;
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
                            int i4 = (int) j2;
                            int i5 = (int) j3;
                            int max = Math.max(0, i4);
                            int max2 = Math.max(0, i5);
                            int min = Math.min(max / i4, max2 / i5);
                            int i6 = (max - (i2 * min)) / 2;
                            int i7 = (max2 - (i3 * min)) / 2;
                            ol0 ol0Var = new ol0(max, max2);
                            int i8 = 0;
                            while (i8 < i3) {
                                int i9 = i6;
                                int i10 = 0;
                                while (i10 < i2) {
                                    if (pl0Var.e(i10, i8) == 1) {
                                        ol0Var.e(i9, i7, min, min);
                                    }
                                    i10++;
                                    i9 += min;
                                }
                                i8++;
                                i7 += min;
                            }
                            return ol0Var;
                        }
                        ji6.l(emb.j(i, "Quiet zone too large: "));
                        return null;
                    }
                    ji6.l(emb.j(i, "Negative quiet zone is not allowed: "));
                    return null;
                }
                vce.a();
                return null;
            }
            ji6.j(ah0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        ji6.l("Found empty contents");
        return null;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int M1() {
        return 0;
    }

    @Override
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void O(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int O0() {
        return 0;
    }

    @Override
    public final void O1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final int P(od2 od2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void P1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Q(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final om8 Q1() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final hw1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final void R1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override
    public final void S0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean S1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void T(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void T0(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
        byte b2 = this.a;
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override
    public final void V1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final String W0(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void X(int i) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean Y() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void Y0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final yu3 b(bv3 bv3Var, dt4 dt4Var) {
        if (dt4Var.x == null) {
            return null;
        }
        return new z74(new xu3(6001, new Exception()));
    }

    @Override
    public final boolean b0() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void b1() {
        byte b2 = this.a;
    }

    @Override
    public final void b2(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void c1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final h93 createDataSource() {
        return new qh0(false);
    }

    @Override
    public final dv3 d(bv3 bv3Var, dt4 dt4Var) {
        return dv3.t;
    }

    @Override
    public final void d0(xa7 xa7Var) {
        byte b2 = this.a;
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void d2() {
        byte b2 = this.a;
    }

    @Override
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override
    public final void e1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void e2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final long f() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public final void f0(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    @Override
    public final void f1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override
    public final boolean g2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object mo6get() {
        ?? obj = new Object();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            hashMap.put(dv8.a, new oc0(30000L, 86400000L, set));
            if (set != null) {
                hashMap.put(dv8.c, new oc0(1000L, 86400000L, set));
                if (set != null) {
                    Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(i2a.b)));
                    if (unmodifiableSet != null) {
                        hashMap.put(dv8.b, new oc0(86400000L, 86400000L, unmodifiableSet));
                        if (hashMap.keySet().size() >= dv8.values().length) {
                            return new nc0(obj, hashMap);
                        }
                        vce.b("Not all priorities have been configured");
                        return null;
                    }
                    i1g.h("Null flags");
                    return null;
                }
                i1g.h("Null flags");
                return null;
            }
            i1g.h("Null flags");
            return null;
        }
        i1g.h("Null flags");
        return null;
    }

    @Override
    public final boolean h(dt4 dt4Var) {
        String str = dt4Var.t;
        if (!Objects.equals(str, "text/x-ssa") && !Objects.equals(str, "text/vtt") && !Objects.equals(str, "application/x-mp4-vtt") && !Objects.equals(str, "application/x-subrip") && !Objects.equals(str, "application/x-quicktime-tx3g") && !Objects.equals(str, "application/pgs") && !Objects.equals(str, "application/vobsub") && !Objects.equals(str, "application/dvbsubs") && !Objects.equals(str, "application/ttml+xml")) {
            return false;
        }
        return true;
    }

    @Override
    public final void h0(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long i() {
        throw new NoSuchElementException();
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void i2() {
        byte b2 = this.a;
    }

    @Override
    public final boolean j() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final void j1(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final long k() {
        throw new NoSuchElementException();
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override
    public final void k1(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final dhe k2() {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final int l0() {
        return 0;
    }

    @Override
    public final void l2(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final xmb m(dt4 dt4Var) {
        String str = dt4Var.t;
        List list = dt4Var.w;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    return new ts2(list);
                case 1:
                    return new fha((byte) 14);
                case 2:
                    return new ae3((byte) 25);
                case 3:
                    return new cj9((byte) 16);
                case 4:
                    return new r2f(list);
                case 5:
                    return new aya(list);
                case 6:
                    return new ikf(list);
                case 7:
                    return new kmb();
                case '\b':
                    return new s1f();
            }
        }
        ji6.l(h50.i("Unsupported MIME type: ", str));
        return null;
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void n() {
        byte b2 = this.a;
    }

    @Override
    public final boolean n1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean next() {
        return false;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        byte b2 = this.a;
        return mq1.a(xa7Var);
    }

    @Override
    public final void onFailure(Exception exc) {
        q75 q75Var = dn7.e;
        if (Log.isLoggable(q75Var.a, 6)) {
            String str = q75Var.b;
            String str2 = "Error preloading model resource";
            if (str != null) {
                str2 = str.concat("Error preloading model resource");
            }
            Log.e("MobileVisionBase", str2, exc);
        }
    }

    @Override
    public final void p(od2 od2Var) {
        byte b2 = this.a;
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final Object q(Uri uri, l93 l93Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(l93Var));
        try {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                ?? wu5Var = new wu5(4);
                ?? wu5Var2 = new wu5(4);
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
                        N3(jsonReader, wu5Var);
                    } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                        M3(jsonReader, wu5Var2);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                oh9 g = wu5Var.g();
                if (!g.isEmpty()) {
                    jab jabVar = new jab(i, j, uri2, g, wu5Var2.g());
                    jsonReader.close();
                    return jabVar;
                }
                throw c78.c("PATHWAY-PRIORITY field is missing");
            }
            throw c78.c("Steering manifest JSON should be an object at root");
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
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                Object i = un2Var.i(new z89(pm0.class, Executor.class));
                i.getClass();
                return new v84((Executor) i);
            default:
                ArrayList arrayList = new ArrayList(un2Var.K(g6g.class));
                dvh.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, u07.e);
                return new h8h((Context) un2Var.b(Context.class), (g6g) arrayList.get(0));
        }
    }

    @Override
    public final void s0(od2 od2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override
    public final void t() {
        byte b2 = this.a;
    }

    @Override
    public final void t0() {
        byte b2 = this.a;
    }

    @Override
    public final void t1(ta7 ta7Var) {
        byte b2 = this.a;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
        byte b2 = this.a;
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final int v(dt4 dt4Var) {
        if (dt4Var.x != null) {
            return 1;
        }
        return 0;
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override
    public final void w0(od2 od2Var, long j) {
        byte b2 = this.a;
    }

    @Override
    public final int x(dt4 dt4Var) {
        String str = dt4Var.t;
        if (str != null) {
            char c2 = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        c2 = '\b';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                case 1:
                case 2:
                    return 2;
                case 3:
                    return 1;
                case 4:
                    return 2;
                case 5:
                    return 1;
                case 6:
                    return 2;
                case 7:
                case '\b':
                    return 1;
            }
        }
        ji6.l(h50.i("Unsupported MIME type: ", str));
        return 0;
    }

    @Override
    public final boolean x0(od2 od2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final void x1(od2 od2Var, int i) {
        byte b2 = this.a;
    }

    public final void y(s64 s64Var) {
        s64Var.a(goh.class, nyg.a);
        s64Var.a(qyh.class, tch.a);
        s64Var.a(ooh.class, ryg.a);
        s64Var.a(sph.class, azg.a);
        s64Var.a(dph.class, wyg.a);
        s64Var.a(lph.class, hzg.a);
        s64Var.a(hjh.class, ltg.a);
        s64Var.a(djh.class, ftg.a);
        s64Var.a(hmh.class, gxg.a);
        s64Var.a(oxh.class, zah.a);
        s64Var.a(xih.class, ysg.a);
        s64Var.a(rih.class, usg.a);
        s64Var.a(irh.class, a2h.a);
        s64Var.a(h1i.class, zvg.a);
        s64Var.a(tlh.class, rwg.a);
        s64Var.a(dlh.class, tvg.a);
        s64Var.a(nrh.class, f2h.a);
        s64Var.a(dxh.class, kah.a);
        s64Var.a(sga.class, qah.a);
        s64Var.a(xwh.class, fah.a);
        s64Var.a(jqh.class, j0h.a);
        s64Var.a(d1i.class, wog.a);
        s64Var.a(pqh.class, p0h.a);
        s64Var.a(xsh.class, x4h.a);
        s64Var.a(lth.class, o5h.a);
        s64Var.a(ith.class, i5h.a);
        s64Var.a(cth.class, b5h.a);
        s64Var.a(hvh.class, p7h.a);
        s64Var.a(lvh.class, u7h.a);
        s64Var.a(svh.class, t8h.a);
        s64Var.a(pvh.class, m8h.a);
        s64Var.a(dqh.class, c0h.a);
        s64Var.a(xvh.class, z8h.a);
        s64Var.a(cwh.class, f9h.a);
        s64Var.a(gwh.class, l9h.a);
        s64Var.a(kwh.class, q9h.a);
        s64Var.a(twh.class, x9h.a);
        s64Var.a(pwh.class, bah.a);
        s64Var.a(evh.class, r6h.a);
        s64Var.a(nnh.class, dyg.a);
        s64Var.a(xuh.class, b7h.a);
        s64Var.a(ruh.class, w6h.a);
        s64Var.a(yuh.class, h7h.a);
        s64Var.a(jxh.class, uah.a);
        s64Var.a(lzh.class, peh.a);
        s64Var.a(sgh.class, pqg.a);
        s64Var.a(ggh.class, dqg.a);
        s64Var.a(agh.class, xpg.a);
        s64Var.a(mgh.class, hqg.a);
        s64Var.a(bhh.class, yqg.a);
        s64Var.a(xgh.class, uqg.a);
        s64Var.a(fhh.class, brg.a);
        s64Var.a(lhh.class, erg.a);
        s64Var.a(qhh.class, krg.a);
        s64Var.a(vhh.class, qrg.a);
        s64Var.a(aih.class, xrg.a);
        s64Var.a(qgg.class, cog.a);
        s64Var.a(chg.class, nog.a);
        s64Var.a(vgg.class, hog.a);
        s64Var.a(dnh.class, uxg.a);
        s64Var.a(ljh.class, stg.a);
        s64Var.a(ibg.class, mhg.a);
        s64Var.a(fbg.class, rhg.a);
        s64Var.a(ukh.class, uug.a);
        s64Var.a(acg.class, whg.a);
        s64Var.a(qbg.class, big.a);
        s64Var.a(idg.class, fkg.a);
        s64Var.a(ddg.class, lkg.a);
        s64Var.a(ocg.class, fig.a);
        s64Var.a(gcg.class, lig.a);
        s64Var.a(yeg.class, nlg.a);
        s64Var.a(seg.class, vlg.a);
        s64Var.a(qfg.class, pmg.a);
        s64Var.a(kfg.class, vmg.a);
        s64Var.a(ngg.class, sng.a);
        s64Var.a(kgg.class, wng.a);
        s64Var.a(xfg.class, ymg.a);
        s64Var.a(ufg.class, eng.a);
        s64Var.a(ggg.class, kng.a);
        s64Var.a(bgg.class, nng.a);
        s64Var.a(m0i.class, pbh.a);
        s64Var.a(ozh.class, ytg.a);
        s64Var.a(c0i.class, zzg.a);
        s64Var.a(yzh.class, tzg.a);
        s64Var.a(szh.class, fwg.a);
        s64Var.a(i0i.class, kbh.a);
        s64Var.a(f0i.class, fbh.a);
        s64Var.a(p0i.class, ubh.a);
        s64Var.a(vzh.class, lxg.a);
        s64Var.a(a1i.class, cfh.a);
        s64Var.a(y0i.class, gfh.a);
        s64Var.a(s0i.class, weh.a);
        s64Var.a(sxh.class, cch.a);
        s64Var.a(ymh.class, pxg.a);
        s64Var.a(rnh.class, iyg.a);
        s64Var.a(tfh.class, apg.a);
        s64Var.a(xlh.class, vwg.a);
        s64Var.a(jnh.class, yxg.a);
        s64Var.a(ykh.class, bvg.a);
        s64Var.a(dkh.class, gug.a);
        s64Var.a(kkh.class, kug.a);
        s64Var.a(akh.class, dug.a);
        s64Var.a(qkh.class, qug.a);
        s64Var.a(zph.class, ozg.a);
        s64Var.a(tph.class, lzg.a);
        s64Var.a(bbg.class, jhg.a);
        s64Var.a(czh.class, ndh.a);
        s64Var.a(izh.class, ydh.a);
        s64Var.a(fzh.class, sdh.a);
        s64Var.a(ofh.class, qog.a);
        s64Var.a(oih.class, nsg.a);
        s64Var.a(jih.class, jsg.a);
        s64Var.a(fih.class, dsg.a);
        s64Var.a(sqh.class, e1h.a);
        s64Var.a(erh.class, r1h.a);
        s64Var.a(yqh.class, l1h.a);
        s64Var.a(zcg.class, sjg.a);
        s64Var.a(ucg.class, yjg.a);
        s64Var.a(trh.class, l2h.a);
        s64Var.a(hsh.class, d4h.a);
        s64Var.a(xrh.class, r2h.a);
        s64Var.a(csh.class, w2h.a);
        s64Var.a(feg.class, pkg.a);
        s64Var.a(aeg.class, ukg.a);
        s64Var.a(byh.class, nch.a);
        s64Var.a(xxh.class, hch.a);
        s64Var.a(xyh.class, zch.a);
        s64Var.a(azh.class, jdh.a);
        s64Var.a(pth.class, u5h.a);
        s64Var.a(muh.class, m6h.a);
        s64Var.a(vth.class, a6h.a);
        s64Var.a(iuh.class, h6h.a);
        s64Var.a(ffg.class, dmg.a);
        s64Var.a(dfg.class, jmg.a);
        s64Var.a(bmh.class, axg.a);
        s64Var.a(ilh.class, mwg.a);
        s64Var.a(jsh.class, i4h.a);
        s64Var.a(tsh.class, t4h.a);
        s64Var.a(nsh.class, m4h.a);
        s64Var.a(peg.class, dlg.a);
        s64Var.a(jeg.class, hlg.a);
    }

    @Override
    public final int y0() {
        byte b2 = this.a;
        return 0;
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override
    public final void z(od2 od2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        byte b2 = this.a;
        e21.u(od2Var.getContext(), str);
    }

    private final void G3() {
    }

    private final void H3() {
    }

    private final void I() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void M() {
    }

    private final void Q3() {
    }

    private final void R3() {
    }

    private final void U2() {
    }

    private final void V2() {
    }

    private final void a0() {
    }

    private final void g0() {
    }

    private final void u2() {
    }

    private final void v2() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void release() {
    }

    @Override
    public final void s() {
    }

    private final void C1(od2 od2Var) {
    }

    private final void E2(od2 od2Var) {
    }

    private final void F1(od2 od2Var) {
    }

    private final void F2(od2 od2Var) {
    }

    private final void I0(od2 od2Var) {
    }

    private final void I3(int i) {
    }

    private final void J0(od2 od2Var) {
    }

    private final void J3(int i) {
    }

    private final void K0(ta7 ta7Var) {
    }

    private final void K2(od2 od2Var) {
    }

    private final void L2(od2 od2Var) {
    }

    private final void M0(ta7 ta7Var) {
    }

    private final void M2(od2 od2Var) {
    }

    private final void N0(od2 od2Var) {
    }

    private final void N2(od2 od2Var) {
    }

    private final void O2(od2 od2Var) {
    }

    private final void O3(xa7 xa7Var) {
    }

    private final void P2(od2 od2Var) {
    }

    private final void P3(xa7 xa7Var) {
    }

    private final void S(od2 od2Var) {
    }

    private final void S2(od2 od2Var) {
    }

    private final void T2(od2 od2Var) {
    }

    private final void U(od2 od2Var) {
    }

    private final void V(od2 od2Var) {
    }

    private final void W(od2 od2Var) {
    }

    private final void X0(od2 od2Var) {
    }

    private final void c3(String str) {
    }

    private final void d3(String str) {
    }

    private final void i3(od2 od2Var) {
    }

    private final void j0(od2 od2Var) {
    }

    private final void j3(od2 od2Var) {
    }

    private final void l1(od2 od2Var) {
    }

    private final void m2(od2 od2Var) {
    }

    private final void m3(od2 od2Var) {
    }

    private final void n0(od2 od2Var) {
    }

    private final void n2(od2 od2Var) {
    }

    private final void n3(od2 od2Var) {
    }

    private final void o2(od2 od2Var) {
    }

    private final void o3(xa7 xa7Var) {
    }

    private final void p2(od2 od2Var) {
    }

    private final void p3(xa7 xa7Var) {
    }

    private final void q0(od2 od2Var) {
    }

    private final void q1(od2 od2Var) {
    }

    private final void q3(od2 od2Var) {
    }

    private final void r3(od2 od2Var) {
    }

    private final void u0(od2 od2Var) {
    }

    private final void u3(od2 od2Var) {
    }

    private final void v3(od2 od2Var) {
    }

    @Override
    public final long g(long j) {
        return j;
    }

    private final void A3(od2 od2Var, boolean z) {
    }

    private final void C3(od2 od2Var, boolean z) {
    }

    private final void D(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void G2(String str, String str2) {
    }

    private final void H2(String str, String str2) {
    }

    private final void T1(od2 od2Var, int i) {
    }

    private final void Z0(od2 od2Var, es0 es0Var) {
    }

    private final void a2(od2 od2Var, int i) {
    }

    private final void c2(od2 od2Var, efc efcVar) {
    }

    private final void e3(od2 od2Var, long j) {
    }

    private final void f3(od2 od2Var, long j) {
    }

    private final void h1(od2 od2Var, es0 es0Var) {
    }

    private final void j2(od2 od2Var, efc efcVar) {
    }

    private final void o0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void r1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void s2(od2 od2Var, int i) {
    }

    private final void s3(od2 od2Var, dc8 dc8Var) {
    }

    private final void t2(od2 od2Var, int i) {
    }

    private final void t3(od2 od2Var, dc8 dc8Var) {
    }

    private final void w1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void w3(od2 od2Var, boolean z) {
    }

    private final void y3(od2 od2Var, boolean z) {
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
    }

    @Override
    public final void i1(m55 m55Var, long j) {
    }

    @Override
    public final void o(Looper looper, uo8 uo8Var) {
    }

    private final void B(od2 od2Var, float f2, float f3) {
    }

    private final void B3(od2 od2Var, boolean z, boolean z2) {
    }

    private final void C(od2 od2Var, float f2, float f3) {
    }

    private final void D3(od2 od2Var, boolean z, boolean z2) {
    }

    private final void E0(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void F0(od2 od2Var, TLObject tLObject, boolean z) {
    }

    private final void H1(od2 od2Var, int i, int i2) {
    }

    private final void I2(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void J2(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void K1(od2 od2Var, int i, int i2) {
    }

    private final void Q2(od2 od2Var, float f2, float f3) {
    }

    private final void R2(od2 od2Var, float f2, float f3) {
    }

    private final void W2(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void X2(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void k3(od2 od2Var, float f2, float f3) {
    }

    private final void l3(od2 od2Var, float f2, float f3) {
    }

    private final void w2(od2 od2Var, float f2, float f3) {
    }

    private final void x2(od2 od2Var, float f2, float f3) {
    }

    private final void x3(od2 od2Var, boolean z, boolean z2) {
    }

    private final void z3(od2 od2Var, boolean z, boolean z2) {
    }

    private final void Y2(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void Z2(od2 od2Var, qzc qzcVar, float f2, float f3) {
    }

    private final void a3(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void b3(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    private final void q2(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void r2(od2 od2Var, float f2, float f3, boolean z) {
    }

    private final void y2(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void z2(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void A2(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void B2(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void C2(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void D2(od2 od2Var, int i, float f2, float f3, boolean z) {
    }

    private final void g3(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void h3(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void B0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void z0(od2 od2Var, tub tubVar, int i, float f2, float f3, boolean z) {
    }

    private final void E3(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void F3(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
