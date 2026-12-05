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
public final class gl2 implements iz2, l7d, ks2, pce, kac, b40, zz1, g40, k39, fd2, wt5, e19, zl0, sia, a43 {
    public final byte a;
    public static final gl2 b = new gl2((byte) 1);
    public static final String[] c = new String[0];
    public static final gl2 d = new gl2((byte) 3);
    public static final gl2 e = new gl2((byte) 4);
    public static final gl2 f = new gl2((byte) 5);
    public static final gl2 h = new gl2((byte) 6);
    public static final gl2 n = new gl2((byte) 7);
    public static final gl2 r = new gl2((byte) 8);
    public static final gl2 s = new gl2((byte) 9);
    public static final gl2 w = new gl2((byte) 10);
    public static final gl2 x = new gl2((byte) 11);
    public static final gl2 y = new gl2((byte) 12);
    public static final gl2 E = new gl2((byte) 13);

    public gl2() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static dz2 T1(Editable editable, int i) {
        Object[] objArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
        if (objArr.length != 0) {
            for (int length = objArr.length; length > 0; length--) {
                int i2 = length - 1;
                if (editable.getSpanFlags(objArr[i2]) == 17) {
                    dz2 dz2Var = objArr[i2];
                    if (dz2Var.a == i) {
                        return dz2Var;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static boolean Y1(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = cz2.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new pm(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), pm.class);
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
                Object obj2 = (pm) obj;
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
                editable.setSpan(new dz2(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object T1 = T1(editable, 0);
            if (T1 != null) {
                int spanStart2 = editable.getSpanStart(T1);
                editable.removeSpan(T1);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(T1, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else if (str.equals("pre")) {
            if (z) {
                String a2 = cz2.a("language", attributes);
                if (a2 == null) {
                    a2 = cz2.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = cz2.a("lng", attributes);
                }
                editable.setSpan(new dz2(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object T12 = T1(editable, 1);
            if (T12 != null) {
                int spanStart3 = editable.getSpanStart(T12);
                editable.removeSpan(T12);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(T12, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        } else {
            int i2 = 3;
            if (str.equals("blockquote")) {
                if (z) {
                    String a3 = cz2.a("class", attributes);
                    if (cz2.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                        z2 = true;
                    }
                    if (!z2) {
                        i2 = 2;
                    }
                    editable.setSpan(new dz2(i2), editable.length(), editable.length(), 17);
                    return true;
                }
                dz2[] dz2VarArr = (dz2[]) editable.getSpans(0, editable.length(), dz2.class);
                for (int length2 = dz2VarArr.length - 1; length2 >= 0; length2--) {
                    dz2 dz2Var = dz2VarArr[length2];
                    if (editable.getSpanFlags(dz2Var) == 17 && ((b2 = dz2Var.a) == 2 || b2 == 3)) {
                        obj = dz2Var;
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
                    editable.setSpan(new dz2(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object T13 = T1(editable, 3);
                if (T13 != null) {
                    int spanStart5 = editable.getSpanStart(T13);
                    editable.removeSpan(T13);
                    if (spanStart5 != editable.length()) {
                        editable.setSpan(T13, spanStart5, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override
    public final float C0() {
        return -1.0f;
    }

    @Override
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final TL_stories.StoryItem E0() {
        return null;
    }

    @Override
    public final boolean F0(long j) {
        return false;
    }

    @Override
    public final boolean G0() {
        return false;
    }

    @Override
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qv1 J() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final qk8 K1() {
        return null;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final String[] P0() {
        return c;
    }

    @Override
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final int Q1() {
        return 1711276032;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    @Override
    public final boolean S0() {
        return false;
    }

    @Override
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override
    public final int V() {
        return 872415231;
    }

    @Override
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        return new fud((j6e) rn2Var.a(j6e.class), (r74) rn2Var.a(r74.class));
    }

    @Override
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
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
        return true;
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void f(int i, Serializable serializable) {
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
    public final vt5 f1(cq4 cq4Var) {
        return new xt5(cq4Var);
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final Object mo4get() {
        return lkc.a;
    }

    @Override
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        g40 g40Var;
        switch (this.a) {
            case 17:
                if (i == 6) {
                    g40Var = g40.l;
                } else if (i > i2) {
                    g40Var = g40.i;
                } else if (i < i2) {
                    g40Var = g40.j;
                } else {
                    g40Var = g40.k;
                }
                g40Var.i0(shortBuffer, i, shortBuffer2, i2);
                return;
            default:
                if (i2 != 1 && i2 != 2) {
                    zf6.i("Output must be 2 or 1 channels");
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
                        shortBuffer2.put(fff.z3(s2, s3));
                    }
                }
                return;
        }
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean j1() {
        return false;
    }

    @Override
    public final TLRPC.Peer k() {
        return null;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override
    public final boolean k2(int i) {
        return false;
    }

    @Override
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final ntb n2() {
        return null;
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final int p1(int i, int i2, int i3) {
        g40 g40Var;
        switch (this.a) {
            case 17:
                if (i2 == 6) {
                    g40Var = g40.l;
                } else if (i2 > i3) {
                    g40Var = g40.i;
                } else if (i2 < i3) {
                    g40Var = g40.j;
                } else {
                    g40Var = g40.k;
                }
                return g40Var.p1(i, i2, i3);
            default:
                return (i / i2) * i3;
        }
    }

    @Override
    public final int q1() {
        return 0;
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final int t1() {
        return 0;
    }

    @Override
    public final bia u0(fcf fcfVar, JSONObject jSONObject) {
        e40 e40Var;
        long currentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (jSONObject.has("session")) {
            e40Var = new e40(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8));
        } else {
            e40Var = new e40(new JSONObject().optInt("max_custom_exception_events", 8));
        }
        e40 e40Var2 = e40Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        i10 i10Var = new i10(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j = optInt;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j * 1000) + System.currentTimeMillis();
        }
        return new bia(currentTimeMillis, e40Var2, i10Var, optDouble, optDouble2, optInt2);
    }

    @Override
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override
    public final int w0() {
        return 352321535;
    }

    @Override
    public final TLRPC.TL_channels_sendAsPeers x() {
        return null;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    public gl2(byte b2) {
        this.a = b2;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void B() {
    }

    @Override
    public final void D1() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void I1() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void P1() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void R1() {
    }

    @Override
    public final void V0() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void e1() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void h1() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void m2() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void y1() {
    }

    @Override
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void C(boolean z) {
    }

    @Override
    public final void C1(int i) {
    }

    @Override
    public final void D0(ld2 ld2Var) {
    }

    @Override
    public final void E1(boolean z) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void H1(ld2 ld2Var) {
    }

    @Override
    public final void J1(ld2 ld2Var) {
    }

    @Override
    public final void K0(ld2 ld2Var) {
    }

    @Override
    public final void O0(ld2 ld2Var) {
    }

    @Override
    public final void O1(ld2 ld2Var) {
    }

    @Override
    public final void P(ld2 ld2Var) {
    }

    @Override
    public final void R(ld2 ld2Var) {
    }

    @Override
    public final void T(e97 e97Var) {
    }

    @Override
    public final void T0(ld2 ld2Var) {
    }

    @Override
    public final void X0(ld2 ld2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(ld2 ld2Var) {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void c1(CharSequence charSequence) {
    }

    @Override
    public final void d0(e97 e97Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void g2(ld2 ld2Var) {
    }

    @Override
    public final void i1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void n(float f2) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void o1(b97 b97Var) {
    }

    @Override
    public final void o2(ld2 ld2Var) {
    }

    @Override
    public final void w1(ld2 ld2Var) {
    }

    @Override
    public final void z0(int i) {
    }

    @Override
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override
    public final void s(String str, Throwable th) {
    }

    @Override
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override
    public final void y(float f2, int i) {
    }

    @Override
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void I0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override
    public final void L0(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a1(View view, CharSequence charSequence, boolean z) {
    }

    @Override
    public final void b2(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void g1(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(ld2 ld2Var, float f2, float f3) {
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ld2 ld2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void w(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    @Override
    public final void F1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    @Override
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
