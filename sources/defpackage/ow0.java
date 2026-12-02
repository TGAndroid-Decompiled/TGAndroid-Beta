package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.net.HttpURLConnection;
import java.net.IDN;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public abstract class ow0 extends FrameLayout implements as7, ptb {
    public static boolean R0 = true;
    public static int S0;
    public static HashMap T0;
    public float A0;
    public int B0;
    public boolean C0;
    public int D0;
    public int E;
    public Runnable E0;
    public int F;
    public boolean F0;
    public String G;
    public x5d G0;
    public String H;
    public String H0;
    public int I;
    public final Rect I0;
    public int J;
    public int J0;
    public String K;
    public mw0 K0;
    public String L;
    public final zu0 L0;
    public String M;
    public int M0;
    public int N;
    public int N0;
    public boolean O;
    public long O0;
    public boolean P;
    public final int P0;
    public long Q;
    public nic Q0;
    public long R;
    public boolean S;
    public boolean T;
    public boolean U;
    public TLRPC.User V;
    public aw6 W;
    public kw0 a;
    public Activity a0;
    public String b;
    public boolean b0;
    public sv0 c;
    public String c0;
    public nw0 d;
    public pd d0;
    public final stb e;
    public int e0;
    public final TextView f;
    public long f0;
    public long g0;
    public boolean h;
    public hb1 h0;
    public boolean i0;
    public String j0;
    public rp0 k0;
    public qr0 l0;
    public jq0 m0;
    public final gf1 n;
    public mu0 n0;
    public mu0 o0;
    public final boolean p0;
    public int q0;
    public cmb r;
    public boolean r0;
    public final jc0 s;
    public BotWebViewContainer$BotWebViewProxy s0;
    public long t0;
    public boolean u0;
    public BotWebViewContainer$WebViewProxy v0;
    public boolean w;
    public kw0 w0;
    public lv2 x;
    public int x0;
    public ValueCallback y;
    public boolean y0;
    public boolean z0;

    public ow0(int i, stb stbVar, Context context, boolean z) {
        super(context);
        gf1 gf1Var = new gf1();
        this.n = gf1Var;
        int i2 = xtb.Fi;
        this.E = h(i2);
        int i3 = xtb.Ji;
        this.F = h(i3);
        this.G = "";
        this.I = h(i2);
        this.J = h(i3);
        this.K = "";
        this.L = "";
        this.N = ygc.t0;
        this.B0 = -1;
        this.I0 = new Rect(0, 0, 0, 0);
        this.J0 = 0;
        this.L0 = new zu0(this, (byte) 2);
        this.M0 = -1;
        this.N0 = 0;
        int i4 = S0;
        S0 = i4 + 1;
        this.P0 = i4;
        this.p0 = z;
        this.e = stbVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.a0 = (Activity) context;
        }
        gf1Var.k = false;
        gf1Var.b(i, 153);
        jc0 jc0Var = new jc0(this, context);
        this.s = jc0Var;
        int h = h(xtb.Bj);
        this.q0 = h;
        jc0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        jc0Var.getImageReceiver().S0 = true;
        addView(jc0Var, tye.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(pf6.M0(2131752886, null));
        vub.X(textView, xtb.y6, stbVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = ol.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, tye.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(k11.x(Uri.parse(str2), "https", null, Q(ol.K0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < split.length; i++) {
            if (i > 0) {
                sb.append("-d");
            }
            sb.append(split[i].replaceAll("\\-", "-h"));
        }
        sb.append(".");
        sb.append(zg7.s1(ygc.t0).l4.C2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String K0 = ol.K0(str, false);
            try {
                K0 = IDN.toASCII(K0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(K0);
            HashMap hashMap = T0;
            if (hashMap == null) {
                hashMap = new HashMap();
                T0 = hashMap;
            }
            hashMap.put(Q, K0);
            return k11.x(Uri.parse(str), "https", null, Q, null);
        }
        return str;
    }

    public static String i(String str) {
        if (str != null && !str.isEmpty()) {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            String host = parse.getHost();
            int port = parse.getPort();
            if (scheme != null && host != null) {
                StringBuilder p = op8.p(scheme, "://", host);
                if (port != -1 && ((!scheme.equalsIgnoreCase("http") || port != 80) && (!scheme.equalsIgnoreCase("https") || port != 443))) {
                    p.append(":");
                    p.append(port);
                }
                return p.toString();
            }
        }
        return null;
    }

    public static boolean n(Uri uri) {
        if ("tonsite".equals(uri.getScheme())) {
            return true;
        }
        String authority = uri.getAuthority();
        if (authority == null && uri.getScheme() == null) {
            authority = Uri.parse("http://" + uri.toString()).getAuthority();
        }
        if (authority != null) {
            if (authority.endsWith(".ton") || authority.endsWith(".adnl")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String r(String str) {
        String str2;
        if (T0 == null || str == null) {
            return str;
        }
        String K0 = ol.K0(str, false);
        if (K0 != null) {
            if (K0.endsWith("." + zg7.s1(ygc.t0).l4.C2.f) && (str2 = (String) T0.get(K0)) != null) {
                return k11.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        jc0 jc0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jc0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = ol.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        jc0Var.requestLayout();
    }

    private void setupWebView(kw0 kw0Var) {
        V(kw0Var, null);
    }

    public static void t(int i, kw0 kw0Var, mw0 mw0Var, String str, JSONObject jSONObject) {
        if (kw0Var == null) {
            return;
        }
        es7.f(i).d(new rd7(kw0Var, mw0Var, str, jSONObject, (byte) 15));
    }

    public static JSONObject x(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject y(String str, Object obj, String str2, Object obj2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject z(String str, Object obj, String str2, Object obj2, String str3, Object obj3, String str4, Object obj4) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put(str2, obj2);
            jSONObject.put(str3, obj3);
            jSONObject.put(str4, obj4);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean A() {
        if (this.a != null && this.S) {
            v("back_button_pressed", null);
            return true;
        }
        return false;
    }

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r57, final defpackage.mw0 r58, java.lang.String r59, java.lang.String r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, mw0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            ve4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.c0, str)) {
                this.c0 = null;
            }
        } catch (JSONException e) {
            ve4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.Q > 10000 && z2) {
            return;
        }
        this.Q = 0L;
        boolean[] zArr = {false};
        if (k11.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        k11.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(kw0 kw0Var);

    public final void J() {
        e("preserveWebView");
        this.C0 = true;
        if (this.p0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.t0++;
        }
        kw0 kw0Var = this.a;
        if (kw0Var != null) {
            kw0Var.f(null, null);
            this.a.setCloseListener(null);
        }
        BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.s0;
        if (botWebViewContainer$BotWebViewProxy != null) {
            botWebViewContainer$BotWebViewProxy.a = null;
        }
        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.v0;
        if (botWebViewContainer$WebViewProxy != null) {
            botWebViewContainer$WebViewProxy.a = null;
        }
    }

    public final void L(int i, kw0 kw0Var, Object obj, String str, boolean z) {
        String str2;
        this.N = i;
        this.C0 = false;
        boolean z2 = this.p0;
        if (z2) {
            this.t0++;
            this.u0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.H0 = str2;
        }
        V(kw0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.J0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / ol.p), "right", 0, "bottom", 0));
        this.J0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.I0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / ol.p), "top", Float.valueOf(rect.top / ol.p), "right", Float.valueOf(rect.right / ol.p), "bottom", Float.valueOf(rect.bottom / ol.p)));
                rect2.set(rect);
            }
        }
    }

    public final void O() {
        try {
            if (this.H != null) {
                C(this.s0, d(), "web_app_setup_main_button", this.H);
            }
            if (this.M != null) {
                C(this.s0, d(), "web_app_setup_secondary_button", this.M);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void P(mw0 mw0Var, mu0 mu0Var, String str) {
        stb stbVar;
        boolean z;
        boolean z2;
        if (mu0Var != null && this.V != null) {
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(mw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = mu0Var.h(optString);
                        if (h.isEmpty()) {
                            u(mw0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        fv0 fv0Var = new fv0(this, mw0Var, string, mu0Var, optString);
                        e S = LaunchActivity.S();
                        if (S != null) {
                            stbVar = S.getResourceProvider();
                        } else {
                            stbVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        ky0 h2 = dn9.h(1, stbVar, context, false);
                        LinearLayout j = dn9.j(context, 1);
                        af0 af0Var = new af0(context);
                        TLRPC.User X1 = zg7.s1(mu0Var.a).X1(Long.valueOf(mu0Var.b));
                        oc0 oc0Var = new oc0((stb) null);
                        oc0Var.q(X1);
                        af0Var.g(X1, oc0Var);
                        j.addView(af0Var, tye.t(80, 80, 49, 0, 21, 0, 13));
                        int i = xtb.G6;
                        TextView b = u6f.b(context, 20.0f, i, true, null);
                        b.setText(pf6.M0(2131752963, null));
                        b.setGravity(17);
                        j.addView(b, tye.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b2 = u6f.b(context, 14.0f, i, false, null);
                        dn9.r(null, null, 2131752964, new Object[]{uh3.G(null, null, X1)}, b2);
                        b2.setGravity(17);
                        j.addView(b2, tye.t(-1, -2, 7, 32, 0, 32, 19));
                        grb grbVar = new grb(context, stbVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        grbVar.setBackground(new po2(colorDrawable, xtb.V0(context, 2131231235, xtb.v0(xtb.b7, stbVar))));
                        vub.x(grbVar, colorDrawable, xtb.a7, stbVar, PorterDuff.Mode.SRC_IN);
                        grbVar.setFixedSize(12);
                        j.addView(grbVar, tye.t(-1, 12, 7, 0, 0, 0, 0));
                        gj5 gj5Var = new gj5(context, stbVar);
                        gj5Var.setText(pf6.M0(2131752965, null));
                        j.addView(gj5Var, tye.t(-1, -2, 7, 0, 0, 0, 0));
                        a61 a61Var = new a61(stbVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            lu0 lu0Var = (lu0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            ku0 ku0Var = new ku0(lu0Var, z2, context);
                            int i4 = xtb.i6;
                            fv0 fv0Var2 = fv0Var;
                            eg0 f0 = xtb.f0(xtb.v0(i4, stbVar), 2, i2);
                            rub M = vub.M(i4);
                            ku0Var.setBackground(f0);
                            vub.j(ku0Var, f0, null, M, stbVar);
                            int i5 = i2;
                            ku0Var.setOnClickListener(new jg(strArr, lu0Var, arrayList, a61Var, (byte) 5));
                            j.addView(ku0Var, tye.o(i5, 56));
                            arrayList.add(ku0Var);
                            i3++;
                            fv0Var = fv0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        fv0 fv0Var3 = fv0Var;
                        a61Var.i(pf6.M0(2131752967, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        a61Var.setEnabled(z);
                        j.addView(a61Var, tye.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.N = j;
                        h2.I(xtb.h5);
                        a61Var.setOnClickListener(new jg(zArr, fv0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new of(zArr, fv0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(mw0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(mw0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, lv2 lv2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.W = new aw6(this, lv2Var, strArr, (byte) 29);
                Activity activity = this.a0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        lv2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        kw0 kw0Var = this.a;
        if (kw0Var != null && kw0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        kw0 kw0Var2 = this.a;
        if (kw0Var2 != null && kw0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        kw0 kw0Var3 = this.a;
        if (kw0Var3 != null) {
            kw0Var3.b = true;
        }
        if (this.O) {
            e("setPageLoaded: already loaded");
            return;
        }
        jc0 jc0Var = this.s;
        if (z && kw0Var3 != null && jc0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(jc0Var, property, 0.0f));
            animatorSet.addListener(new h0(this, (byte) 26));
            animatorSet.start();
        } else {
            if (kw0Var3 != null) {
                kw0Var3.setAlpha(1.0f);
            }
            if (jc0Var != null) {
                jc0Var.setAlpha(0.0f);
                jc0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.O = true;
        this.c.getClass();
    }

    public final void T(mw0 mw0Var, mu0 mu0Var, String str, String str2, String str3) {
        if (mu0Var != null && this.V != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(mw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            mu0Var.n(optString, jSONObject.optString("value"));
                            u(mw0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(mw0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(mw0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(mw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final void U() {
        kw0 kw0Var = this.a;
        if (kw0Var != null && this.p0) {
            kw0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!t5d.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            kw0 kw0Var2 = this.a;
            if (!kw0Var2.S) {
                q5d.a(kw0Var2, "TelegramWebviewProxyMessage", singleton, new ah0(kw0Var2, (byte) 14));
                this.a.S = true;
            }
            if (t5d.a("DOCUMENT_START_SCRIPT")) {
                kw0 kw0Var3 = this.a;
                if (kw0Var3.T == null) {
                    boolean z = q5d.a;
                    if (t5d.d.b()) {
                        kw0Var3.T = new gw8((ScriptHandlerBoundaryInterface) nz0.a(ScriptHandlerBoundaryInterface.class, q5d.c(kw0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 11);
                        return;
                    }
                    rkc.e("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.kw0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow0.V(kw0, java.lang.Object):void");
    }

    public final void W(int i, pd pdVar, Runnable runnable) {
        if (pdVar != null && !k(i)) {
            pdVar.setOnDismissListener(new of(this, runnable, (byte) 7));
            this.d0 = pdVar;
            pdVar.k0 = false;
            pdVar.show();
            if (this.M0 != i) {
                this.M0 = i;
                this.N0 = 0;
                this.O0 = 0L;
            }
            this.N0++;
        }
    }

    public final void Y(String str) {
        String str2;
        String M0 = pf6.M0(2131743520, "UnknownError");
        if (str != null) {
            str2 = ": ".concat(str);
        } else {
            str2 = "";
        }
        g(M0.concat(str2));
    }

    public final void a() {
        if (this.a == null && !this.h) {
            try {
                setupWebView(null);
            } catch (Throwable th) {
                ve4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                kw0 kw0Var = this.a;
                if (kw0Var != null) {
                    removeView(kw0Var);
                }
            }
        }
    }

    public final void b(mw0 mw0Var, mu0 mu0Var, String str, String str2, String str3) {
        if (mu0Var != null && this.V != null) {
            try {
                String string = new JSONObject(str).getString("req_id");
                try {
                    mu0Var.m(new JSONObject());
                    u(mw0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(mw0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.V == null) {
            return;
        }
        rp0 rp0Var = this.k0;
        if (rp0Var == null) {
            this.k0 = rp0.b(getContext(), this.N, this.V.id);
        } else {
            rp0Var.f();
        }
    }

    public final mw0 d() {
        kw0 kw0Var = this.a;
        long j = this.t0;
        boolean z = this.u0;
        String str = this.H0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = kw0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        aw6 aw6Var;
        Uri[] uriArr;
        if (i == es7.q4) {
            kw0 kw0Var = this.a;
            if (kw0Var != null) {
                kw0Var.setBackgroundColor(h(xtb.d6));
            }
            if (!this.r0) {
                int i3 = xtb.Bj;
                int h = h(i3);
                this.q0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                jc0 jc0Var = this.s;
                jc0Var.setColorFilter(porterDuffColorFilter);
                cmb cmbVar = this.r;
                if (cmbVar != null) {
                    cmbVar.n = Integer.valueOf(this.q0);
                    this.r.e(i3, this.e, 1.0f, false);
                }
                jc0Var.invalidate();
            }
            w();
        } else if (i == es7.f5) {
            int intValue = ((Integer) objArr[0]).intValue();
            int intValue2 = ((Integer) objArr[1]).intValue();
            Intent intent = (Intent) objArr[2];
            if (intValue == 3000 && this.y != null) {
                if (intValue2 == -1 && intent != null) {
                    if (intent.getClipData() != null) {
                        ClipData clipData = intent.getClipData();
                        uriArr = new Uri[clipData.getItemCount()];
                        for (int i4 = 0; i4 < clipData.getItemCount(); i4++) {
                            uriArr[i4] = clipData.getItemAt(i4).getUri();
                        }
                    } else if (intent.getData() != null) {
                        uriArr = new Uri[]{intent.getData()};
                    }
                    this.y.onReceiveValue(uriArr);
                    this.y = null;
                }
                uriArr = null;
                this.y.onReceiveValue(uriArr);
                this.y = null;
            }
        } else if (i == es7.g5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (aw6Var = this.W) != null) {
                aw6Var.run();
                this.W = null;
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.s) {
            if (this.w) {
                canvas.save();
                canvas.translate(0.0f, (a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            if (this.w) {
                canvas.restore();
            }
            if (!this.w) {
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                this.n.a(0.0f, canvas, rectF, this);
                invalidate();
            }
            return drawChild;
        } else if (view == this.f) {
            canvas.save();
            canvas.translate(0.0f, (a.getCurrentActionBarHeight() - ((View) getParent()).getTranslationY()) / 2.0f);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            if (view == this.a) {
                if (!ol.m0) {
                    if (getLayerType() == 2 && !canvas.isHardwareAccelerated()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e(String str) {
        ve4.b("[webviewcontainer] #" + this.P0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.C0);
        kw0 kw0Var = this.a;
        if (kw0Var != null) {
            if (kw0Var.getParent() != null) {
                removeView(this.a);
            }
            if (!this.C0) {
                this.a.destroy();
                I(this.a);
            }
            this.O = false;
            if (this.k0 != null) {
                this.k0 = null;
            }
            if (this.n0 != null) {
                this.n0 = null;
            }
            if (this.o0 != null) {
                this.o0 = null;
            }
            qr0 qr0Var = this.l0;
            if (qr0Var != null) {
                qr0Var.f.remove(this.L0);
                this.l0 = null;
                this.K0 = null;
            }
        }
    }

    public final void g(String str) {
        new b41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.s0;
    }

    public int getMinHeight() {
        if (getParent() instanceof q32) {
            q32 q32Var = (q32) getParent();
            if (q32Var.K) {
                return (int) ((q32Var.getMeasuredHeight() - q32Var.getOffsetY()) + this.A0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        kw0 kw0Var = this.a;
        if (kw0Var == null) {
            return null;
        }
        return i(kw0Var.getUrl());
    }

    public BotWebViewContainer$WebViewProxy getProxy() {
        return this.v0;
    }

    public String getTrustedOrigin() {
        return this.H0;
    }

    public String getUrlLoaded() {
        return this.b;
    }

    public kw0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        stb stbVar = this.e;
        if (stbVar != null) {
            return stbVar.i(i);
        }
        return xtb.w0(null, i, false);
    }

    public final void j(mw0 mw0Var, mu0 mu0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (mu0Var != null && this.V != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("req_id");
                try {
                    String optString = jSONObject2.optString("key");
                    if (optString == null) {
                        u(mw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = mu0Var.f(optString);
                        if (mu0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(mw0Var, str2, jSONObject);
                            return;
                        }
                        u(mw0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(mw0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(mw0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    public final boolean k(int i) {
        if (this.d0 != null || (this.O0 > 0 && System.currentTimeMillis() < this.O0)) {
            return true;
        }
        if (this.M0 != i || this.N0 <= 3) {
            return false;
        }
        this.O0 = System.currentTimeMillis() + 3000;
        this.N0 = 0;
        return true;
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        invalidate();
        if ((this.O || z2) && (z3 = this.p0) && (getParent() instanceof q32)) {
            q32 q32Var = (q32) getParent();
            if (z) {
                if (q32Var.getSwipeOffsetY() == q32Var.getTopActionBarOffsetY() + (-q32Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.P = z4;
            }
            int max = Math.max(getMinHeight(), (int) (q32Var.getTopActionBarOffsetY() + ((q32Var.getMeasuredHeight() - q32Var.getOffsetY()) - q32Var.getSwipeOffsetY()) + this.A0));
            if (z2 || max != this.x0 || this.y0 != z || this.z0 != this.P) {
                this.x0 = max;
                this.y0 = z;
                this.z0 = this.P;
                String str = "{height:" + (max / ol.p) + ",is_state_stable:" + z + ",is_expanded:" + this.P + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    es7.f(this.N).d(new hv0(this, jg4.y("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(mw0 mw0Var) {
        boolean z;
        if (mw0Var != null) {
            String str = (String) mw0Var.e;
            if (((ow0) mw0Var.c) == this && ((kw0) mw0Var.d) == this.a && mw0Var.a == this.t0 && (z = mw0Var.b) == this.u0) {
                if (z) {
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.H0) && TextUtils.equals(str, getOriginHost())) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o() {
        if (this.a == null) {
            return false;
        }
        if (this.u0) {
            if (TextUtils.isEmpty(this.H0) || !TextUtils.equals(this.H0, getOriginHost())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e("attached");
        es7.e().b(this, es7.q4);
        es7.e().b(this, es7.f5);
        es7.e().b(this, es7.g5);
        setTag(2131296353, new sy(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        es7.e().n(this, es7.q4);
        es7.e().n(this, es7.f5);
        es7.e().n(this, es7.g5);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.B0;
        if (i3 >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
        this.n.f = getMeasuredWidth();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.b0) {
            l(true, false);
        }
    }

    public final void p(int i, long j) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = zg7.s1(i).Y1(j);
        String p = mhc.p(X1);
        jc0 jc0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            jc0Var.setVisibility(0);
            jc0Var.setAlpha(1.0f);
            jc0Var.p(null, null, dmb.g(2131624006, Integer.valueOf(h(xtb.a7))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = hw6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                i2++;
                tL_attachMenuBot = tL_attachMenuBot2;
                if (tL_attachMenuBot.bot_id == j) {
                    break;
                }
            } else {
                tL_attachMenuBot = null;
                break;
            }
        }
        boolean z = true;
        if (tL_attachMenuBot != null) {
            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList2 = tL_attachMenuBot.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList2.get(i3);
                    i3++;
                    tL_attachMenuBotIcon = tL_attachMenuBotIcon2;
                    if (tL_attachMenuBotIcon.name.equals("placeholder_static")) {
                        break;
                    }
                } else {
                    tL_attachMenuBotIcon = null;
                    break;
                }
            }
            if (tL_attachMenuBotIcon == null) {
                tL_attachMenuBotIcon = hw6.l0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                jc0Var.setVisibility(0);
                jc0Var.setAlpha(1.0f);
                jc0Var.n(dr5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        stb stbVar = this.e;
        if (Y1 != null && (botInfo = Y1.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            jc0Var.setVisibility(0);
            jc0Var.setAlpha(1.0f);
            cmb i4 = dmb.i(512, 512, Y1.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.n = Integer.valueOf(this.q0);
                this.r.e(xtb.Bj, stbVar, 1.0f, false);
            }
            jc0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = ol.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        jc0Var.setVisibility(0);
        jc0Var.setAlpha(1.0f);
        cmb i5 = dmb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.n = Integer.valueOf(this.q0);
            this.r.e(xtb.Bj, stbVar, 1.0f, false);
        }
        jc0Var.p(null, null, this.r);
        setupFlickerParams(true);
    }

    public final void q(int i, String str, boolean z) {
        String str2;
        this.N = i;
        if (this.p0) {
            this.t0++;
            this.u0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.H0 = str2;
            if (this.a != null) {
                U();
            }
        }
        es7.f(i).d(new hv0(this, str, (byte) 1));
    }

    public final void s(mw0 mw0Var) {
        if (this.V != null) {
            c();
            rp0 rp0Var = this.k0;
            if (rp0Var == null) {
                return;
            }
            try {
                u(mw0Var, "biometry_info_received", rp0Var.e());
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.V = user;
    }

    public void setDelegate(sv0 sv0Var) {
        this.c = sv0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (ol.B(i) > 0.7f) {
            a = xtb.a(0.0f, -0.15f, i);
        } else {
            a = xtb.a(0.025f, 0.15f, i);
        }
        if (this.q0 == a) {
            return;
        }
        this.q0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        jc0 jc0Var = this.s;
        jc0Var.setColorFilter(porterDuffColorFilter);
        cmb cmbVar = this.r;
        if (cmbVar != null) {
            cmbVar.n = Integer.valueOf(this.q0);
            this.r.e(xtb.Bj, this.e, 1.0f, false);
        }
        this.r0 = true;
        jc0Var.invalidate();
        invalidate();
    }

    public void setForceHeight(int i) {
        if (this.B0 == i) {
            return;
        }
        this.B0 = i;
        requestLayout();
    }

    public void setIsBackButtonVisible(boolean z) {
        this.S = z;
    }

    public void setOnCloseRequestedListener(Runnable runnable) {
        this.E0 = runnable;
        kw0 kw0Var = this.a;
        if (kw0Var != null) {
            kw0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(nic nicVar) {
        this.Q0 = nicVar;
    }

    public void setOpener(kw0 kw0Var) {
        kw0 kw0Var2;
        this.w0 = kw0Var;
        if (!this.p0 && (kw0Var2 = this.a) != null) {
            kw0Var2.f = kw0Var;
        }
    }

    public void setParentActivity(Activity activity) {
        this.a0 = activity;
    }

    public void setViewPortByMeasureSuppressed(boolean z) {
        this.b0 = z;
    }

    public void setViewPortHeightOffset(float f) {
        this.A0 = f;
    }

    public void setWasOpenedByBot(x5d x5dVar) {
        this.G0 = x5dVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.F0 = z;
    }

    public void setWebViewProgressListener(lv2 lv2Var) {
        this.x = lv2Var;
    }

    public void setWebViewScrollListener(nw0 nw0Var) {
        this.d = nw0Var;
        kw0 kw0Var = this.a;
        if (kw0Var != null) {
            kw0Var.f(this, nw0Var);
        }
    }

    public final void u(mw0 mw0Var, String str, JSONObject jSONObject) {
        if (!m(mw0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        jc0 jc0Var;
        int h;
        try {
            if (this.a != null && (h = h(xtb.d6)) != this.D0) {
                this.D0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.r0 && (jc0Var = this.s) != null) {
                int i = this.q0;
                int i2 = xtb.Bj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.q0 = h2;
                    jc0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    cmb cmbVar = this.r;
                    if (cmbVar != null) {
                        cmbVar.n = Integer.valueOf(this.q0);
                    }
                    jc0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.p0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        es7.f(this.N).d(new hv0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ux0.u(this.e, true);
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (u != null) {
            jSONObject = new JSONObject().put("theme_params", u);
            v("theme_changed", jSONObject);
        }
        jSONObject = new JSONObject();
        v("theme_changed", jSONObject);
    }

    public void F() {
    }

    public void I(kw0 kw0Var) {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setKeyboardFocusable(boolean z) {
    }

    public void B(boolean z, String str) {
    }

    public void G(boolean z, boolean z2) {
    }
}
