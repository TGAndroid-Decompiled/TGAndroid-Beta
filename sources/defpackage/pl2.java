package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;
public final class pl2 implements pz2, d8d, ss2, gde, ebc, l40, e02, q40, t49, nd2, gv5, l29, jm0, rja, j43 {
    public final byte a;
    public static final pl2 b = new pl2((byte) 1);
    public static final String[] c = new String[0];
    public static final pl2 d = new pl2((byte) 3);
    public static final pl2 e = new pl2((byte) 4);
    public static final pl2 f = new pl2((byte) 5);
    public static final pl2 h = new pl2((byte) 6);
    public static final pl2 n = new pl2((byte) 7);
    public static final pl2 r = new pl2((byte) 8);
    public static final pl2 s = new pl2((byte) 9);
    public static final pl2 w = new pl2((byte) 10);
    public static final pl2 x = new pl2((byte) 11);
    public static final pl2 y = new pl2((byte) 12);
    public static final pl2 E = new pl2((byte) 13);

    public pl2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static kz2 f2(Editable editable, int i) {
        Object[] objArr = (kz2[]) editable.getSpans(0, editable.length(), kz2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    kz2 kz2Var = objArr[i2];
                    if (kz2Var.a == i) {
                        return kz2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean g2(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = jz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new an(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), an.class);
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
                Object obj2 = (an) obj;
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
                editable.setSpan(new kz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object f2 = f2(editable, 0);
            if (f2 != null) {
                int spanStart2 = editable.getSpanStart(f2);
                editable.removeSpan(f2);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(f2, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = jz2.a("language", attributes);
                if (a2 == null) {
                    a2 = jz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = jz2.a("lng", attributes);
                }
                editable.setSpan(new kz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object f22 = f2(editable, 1);
            if (f22 != null) {
                int spanStart3 = editable.getSpanStart(f22);
                editable.removeSpan(f22);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(f22, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = jz2.a("class", attributes);
                    if (jz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new kz2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                kz2[] kz2VarArr = (kz2[]) editable.getSpans(0, editable.length(), kz2.class);
                for (int length2 = kz2VarArr.length - 1; length2 >= 0; length2--) {
                    kz2 kz2Var = kz2VarArr[length2];
                    if (editable.getSpanFlags(kz2Var) == 17 && ((b2 = kz2Var.a) == 2 || b2 == 3)) {
                        obj = kz2Var;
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
                    editable.setSpan(new kz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object f23 = f2(editable, 3);
                if (f23 != null) {
                    int spanStart5 = editable.getSpanStart(f23);
                    editable.removeSpan(f23);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(f23, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public final int A1(int i, int i2, int i3) {
        q40 q40Var;
        switch (this.a) {
            case 17:
                if (i2 == 6) {
                    q40Var = q40.l;
                } else if (i2 > i3) {
                    q40Var = q40.i;
                } else if (i2 < i3) {
                    q40Var = q40.j;
                } else {
                    q40Var = q40.k;
                }
                return q40Var.A1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean D1(an anVar) {
        return false;
    }

    @Override
    public final int E0() {
        return 0;
    }

    @Override
    public final int F0() {
        return 352321535;
    }

    @Override
    public final int F1() {
        return 0;
    }

    @Override
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void H() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final wv1 I() {
        return null;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final ul8 J1() {
        return null;
    }

    @Override
    public final TL_stories.StoryItem L0() {
        return null;
    }

    @Override
    public final boolean L1(long j) {
        return false;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final boolean M0(long j) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override
    public final String[] Q0() {
        return c;
    }

    @Override
    public final qw1 R() {
        return null;
    }

    @Override
    public final boolean R0() {
        return false;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int U() {
        return 872415231;
    }

    @Override
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final fv5 Y1(it4 it4Var) {
        return new hv5(it4Var);
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    @Override
    public final boolean a0() {
        return true;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final int b2() {
        return 1711276032;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final Object d0(ao2 ao2Var) {
        return new wud((a7e) ao2Var.a(a7e.class), (y74) ao2Var.a(y74.class));
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final Object mo8get() {
        return dlc.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final void h(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i != 6 && i != 7 && i != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    @Override
    public final TLRPC.Peer j() {
        return null;
    }

    @Override
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override
    public final mub l2() {
        return null;
    }

    @Override
    public final boolean m1() {
        return false;
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers w() {
        return null;
    }

    @Override
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        q40 q40Var;
        switch (this.a) {
            case 17:
                if (i == 6) {
                    q40Var = q40.l;
                } else if (i > i2) {
                    q40Var = q40.i;
                } else if (i < i2) {
                    q40Var = q40.j;
                } else {
                    q40Var = q40.k;
                }
                q40Var.w0(shortBuffer, i, shortBuffer2, i2);
                return;
            default:
                if (i2 != 1 && i2 != 2) {
                    ih6.i("Output must be 2 or 1 channels");
                    return;
                }
                int min = Math.min(shortBuffer.remaining() / i, shortBuffer2.remaining() / i2);
                for (int i3 = 0; i3 < min; i3++) {
                    short s2 = shortBuffer.get();
                    short s3 = shortBuffer.get();
                    shortBuffer.position(shortBuffer.position() + 4);
                    if (i2 == 2) {
                        shortBuffer2.put(s2);
                        shortBuffer2.put(s3);
                    } else if (i2 == 1) {
                        shortBuffer2.put(wff.x3(s2, s3));
                    }
                }
                return;
        }
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override
    public final aja z0(wcf wcfVar, JSONObject jSONObject) {
        o40 o40Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            o40Var = new o40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            o40Var = new o40(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        o40 o40Var2 = o40Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        r10 r10Var = new r10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new aja(currentTimeMillis, o40Var2, r10Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    public pl2(byte b2) {
        this.a = b2;
    }

    @Override
    public final void A() {
    }

    @Override
    public final void C() {
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void K() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void Z0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void c1() {
    }

    @Override
    public final void c2() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void l1() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t1() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void C0(td2 td2Var) {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void F(td2 td2Var) {
    }

    @Override
    public final void H1(td2 td2Var) {
    }

    @Override
    public final void I1(td2 td2Var) {
    }

    @Override
    public final void K0(td2 td2Var) {
    }

    @Override
    public final void N1(td2 td2Var) {
    }

    @Override
    public final void O(td2 td2Var) {
    }

    @Override
    public final void O1(int i) {
    }

    @Override
    public final void P0(td2 td2Var) {
    }

    @Override
    public final void Q(td2 td2Var) {
    }

    @Override
    public final void Q1(boolean z) {
    }

    @Override
    public final void S(ca7 ca7Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void X0(td2 td2Var) {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void b1(td2 td2Var) {
    }

    @Override
    public final void c0(ca7 ca7Var) {
    }

    @Override
    public final void d1(td2 td2Var) {
    }

    @Override
    public final void e2(td2 td2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g1(CharSequence charSequence) {
    }

    @Override
    public final void i0(td2 td2Var) {
    }

    @Override
    public final void k(td2 td2Var) {
    }

    @Override
    public final void k1(td2 td2Var) {
    }

    @Override
    public final void m(float f2) {
    }

    @Override
    public final void m2(td2 td2Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q1(z97 z97Var) {
    }

    @Override
    public final void y1(td2 td2Var) {
    }

    @Override
    public final void z(td2 td2Var) {
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void g0(td2 td2Var, int i) {
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override
    public final void r(String str, Throwable th) {
    }

    @Override
    public final void s0(td2 td2Var, long j) {
    }

    @Override
    public final void u1(td2 td2Var, int i) {
    }

    @Override
    public final void x(float f2, int i) {
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void U0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void a2(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void e1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override
    public final void u(td2 td2Var, float f2, float f3) {
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void v(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void S1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
