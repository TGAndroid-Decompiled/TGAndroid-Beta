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
public final class bm2 implements zz2, qdd, ct2, vie, xfc, l40, xz1, r40, v79, rd2, qw5, l59, im0, gna, s43 {
    public final byte a;
    public static final bm2 b = new bm2((byte) 1);
    public static final String[] c = new String[0];
    public static final bm2 d = new bm2((byte) 3);
    public static final bm2 e = new bm2((byte) 4);
    public static final bm2 f = new bm2((byte) 5);
    public static final bm2 h = new bm2((byte) 6);
    public static final bm2 n = new bm2((byte) 7);
    public static final bm2 r = new bm2((byte) 8);
    public static final bm2 s = new bm2((byte) 9);
    public static final bm2 w = new bm2((byte) 10);
    public static final bm2 x = new bm2((byte) 11);
    public static final bm2 y = new bm2((byte) 12);
    public static final bm2 E = new bm2((byte) 13);

    public bm2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static uz2 I1(Editable editable, int i) {
        Object[] objArr = (uz2[]) editable.getSpans(0, editable.length(), uz2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    uz2 uz2Var = objArr[i2];
                    if (uz2Var.a == i) {
                        return uz2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean L1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = tz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new bn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), bn.class);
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
                Object obj2 = (bn) obj;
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
                editable.setSpan(new uz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object I1 = I1(editable, 0);
            if (I1 != null) {
                int spanStart2 = editable.getSpanStart(I1);
                editable.removeSpan(I1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(I1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = tz2.a("language", attributes);
                if (a2 == null) {
                    a2 = tz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = tz2.a("lng", attributes);
                }
                editable.setSpan(new uz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object I12 = I1(editable, 1);
            if (I12 != null) {
                int spanStart3 = editable.getSpanStart(I12);
                editable.removeSpan(I12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(I12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = tz2.a("class", attributes);
                    if (tz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new uz2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                uz2[] uz2VarArr = (uz2[]) editable.getSpans(0, editable.length(), uz2.class);
                for (int length2 = uz2VarArr.length - 1; length2 >= 0; length2--) {
                    uz2 uz2Var = uz2VarArr[length2];
                    if (editable.getSpanFlags(uz2Var) == 17 && ((b2 = uz2Var.a) == 2 || b2 == 3)) {
                        obj = uz2Var;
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
                    editable.setSpan(new uz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object I13 = I1(editable, 3);
                if (I13 != null) {
                    int spanStart5 = editable.getSpanStart(I13);
                    editable.removeSpan(I13);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(I13, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final int H0() {
        return 0;
    }

    @Override
    public final ov1 I() {
        return null;
    }

    @Override
    public final Object K(ko2 ko2Var) {
        return new m0e((oce) ko2Var.b(oce.class), (m84) ko2Var.b(m84.class));
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean M() {
        return true;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int P0() {
        return 352321535;
    }

    @Override
    public final int P1() {
        return 0;
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void S(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        r40 r40Var;
        switch (this.a) {
            case 17:
                if (i == 6) {
                    r40Var = r40.l;
                } else if (i > i2) {
                    r40Var = r40.i;
                } else if (i < i2) {
                    r40Var = r40.j;
                } else {
                    r40Var = r40.k;
                }
                r40Var.S(shortBuffer, i, shortBuffer2, i2);
                return;
            default:
                if (i2 != 1 && i2 != 2) {
                    vi6.i("Output must be 2 or 1 channels");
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
                        shortBuffer2.put(llf.x3(s2, s3));
                    }
                }
                return;
        }
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final boolean W0() {
        return false;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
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
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final void e(int i, Serializable serializable) {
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
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final pw5 f1(xq4 xq4Var) {
        return new rw5(xq4Var);
    }

    @Override
    public final int g() {
        return 0;
    }

    @Override
    public final nma g0(lif lifVar, JSONObject jSONObject) {
        p40 p40Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            p40Var = new p40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            p40Var = new p40(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        p40 p40Var2 = p40Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        r10 r10Var = new r10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new nma(currentTimeMillis, p40Var2, r10Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final Object mo8get() {
        return iqc.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final TLRPC.Peer h() {
        return null;
    }

    @Override
    public final boolean h0() {
        return false;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final int i1(int i, int i2, int i3) {
        r40 r40Var;
        switch (this.a) {
            case 17:
                if (i2 == 6) {
                    r40Var = r40.l;
                } else if (i2 > i3) {
                    r40Var = r40.i;
                } else if (i2 < i3) {
                    r40Var = r40.j;
                } else {
                    r40Var = r40.k;
                }
                return r40Var.i1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override
    public final int j() {
        return 1711276032;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final TL_stories.StoryItem o0() {
        return null;
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final int r0() {
        return 872415231;
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean u0(long j) {
        return false;
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers v() {
        return null;
    }

    @Override
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    @Override
    public final ryb x2() {
        return null;
    }

    @Override
    public final String[] y0() {
        return c;
    }

    @Override
    public final int y1() {
        return 0;
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    public bm2(byte b2) {
        this.a = b2;
    }

    @Override
    public final void E0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void H1() {
    }

    @Override
    public final void I0() {
    }

    @Override
    public final void J() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void K0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d1() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void m1() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w1() {
    }

    @Override
    public final void w2() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(boolean z) {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void O0(CharSequence charSequence) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void g1(yd2 yd2Var) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void j0(int i) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void l1(int i) {
    }

    @Override
    public final void m(float f2) {
    }

    @Override
    public final void n(boolean z) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void n1(boolean z) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void q(String str, Throwable th) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void x(float f2, int i) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void D0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void p2(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(yd2 yd2Var, float f2, float f3) {
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void u(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
