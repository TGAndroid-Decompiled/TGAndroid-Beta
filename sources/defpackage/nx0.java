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
public abstract class nx0 extends FrameLayout implements r18, c6c {
    public static boolean U0 = true;
    public static int V0;
    public static HashMap W0;
    public int A0;
    public boolean B0;
    public boolean C0;
    public float D0;
    public int E0;
    public boolean F0;
    public int G0;
    public int H;
    public Runnable H0;
    public int I;
    public boolean I0;
    public String J;
    public tkd J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public kx0 N0;
    public String O;
    public final yv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public vvc T0;
    public long U;
    public boolean V;
    public boolean W;
    public ix0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public qw0 c;
    public e47 c0;
    public mx0 d;
    public Activity d0;
    public final f6c e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ee g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public mc1 k0;
    public boolean l0;
    public String m0;
    public final lg1 n;
    public tq0 n0;
    public ss0 o0;
    public lr0 p0;
    public lv0 q0;
    public oyb r;
    public lv0 r0;
    public final gd0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public lx2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public ix0 z0;

    public nx0(int i, f6c f6cVar, Context context, boolean z) {
        super(context);
        lg1 lg1Var = new lg1();
        this.n = lg1Var;
        int i2 = j6c.xi;
        this.H = h(i2);
        int i3 = j6c.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = ztc.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new yv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = f6cVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        lg1Var.k = false;
        lg1Var.b(i, 153);
        gd0 gd0Var = new gd0(this, context);
        this.s = gd0Var;
        int h = h(j6c.tj);
        this.t0 = h;
        gd0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        gd0Var.getImageReceiver().V0 = true;
        addView(gd0Var, zdf.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(on6.M0(2131752888, null));
        m7c.X(textView, j6c.s6, f6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = cm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, zdf.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(l21.x(Uri.parse(str2), "https", null, Q(cm.K0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            pj4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            pj4.g(e, true);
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
        sb.append(ep7.s1(ztc.w0).q4.D2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String K0 = cm.K0(str, false);
            try {
                K0 = IDN.toASCII(K0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(K0);
            HashMap hashMap = W0;
            if (hashMap == null) {
                hashMap = new HashMap();
                W0 = hashMap;
            }
            hashMap.put(Q, K0);
            return l21.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = wz8.p(scheme, "://", host);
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
        if (W0 == null || str == null) {
            return str;
        }
        String K0 = cm.K0(str, false);
        if (K0 != null) {
            if (K0.endsWith("." + ep7.s1(ztc.w0).q4.D2.f) && (str2 = (String) W0.get(K0)) != null) {
                return l21.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        gd0 gd0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gd0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = cm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        gd0Var.requestLayout();
    }

    private void setupWebView(ix0 ix0Var) {
        V(ix0Var, null);
    }

    public static void t(int i, ix0 ix0Var, kx0 kx0Var, String str, JSONObject jSONObject) {
        if (ix0Var == null) {
            return;
        }
        v18.f(i).d(new tl7(ix0Var, kx0Var, str, jSONObject, (byte) 15));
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
        if (this.a != null && this.V) {
            v("back_button_pressed", null);
            return true;
        }
        return false;
    }

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r56, final defpackage.kx0 r57, java.lang.String r58, java.lang.String r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, kx0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            pj4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            pj4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (l21.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        l21.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(ix0 ix0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.f(null, null);
            this.a.setCloseListener(null);
        }
        BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = this.v0;
        if (botWebViewContainer$BotWebViewProxy != null) {
            botWebViewContainer$BotWebViewProxy.a = null;
        }
        BotWebViewContainer$WebViewProxy botWebViewContainer$WebViewProxy = this.y0;
        if (botWebViewContainer$WebViewProxy != null) {
            botWebViewContainer$WebViewProxy.a = null;
        }
    }

    public final void L(int i, ix0 ix0Var, Object obj, String str, boolean z) {
        String str2;
        this.Q = i;
        this.F0 = false;
        boolean z2 = this.s0;
        if (z2) {
            this.w0++;
            this.x0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.K0 = str2;
        }
        V(ix0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.M0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / cm.p), "right", 0, "bottom", 0));
        this.M0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / cm.p), "top", Float.valueOf(rect.top / cm.p), "right", Float.valueOf(rect.right / cm.p), "bottom", Float.valueOf(rect.bottom / cm.p)));
                rect2.set(rect);
            }
        }
    }

    public final void O() {
        try {
            if (this.K != null) {
                C(this.v0, d(), "web_app_setup_main_button", this.K);
            }
            if (this.P != null) {
                C(this.v0, d(), "web_app_setup_secondary_button", this.P);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void P(kx0 kx0Var, lv0 lv0Var, String str) {
        f6c f6cVar;
        boolean z;
        boolean z2;
        if (lv0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = lv0Var.h(optString);
                        if (h.isEmpty()) {
                            u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        ew0 ew0Var = new ew0(this, kx0Var, string, lv0Var, optString);
                        e S = LaunchActivity.S();
                        if (S != null) {
                            f6cVar = S.getResourceProvider();
                        } else {
                            f6cVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        jz0 i = le9.i(1, f6cVar, context, false);
                        LinearLayout k = le9.k(context, 1);
                        xf0 xf0Var = new xf0(context);
                        TLRPC.User X1 = ep7.s1(lv0Var.a).X1(Long.valueOf(lv0Var.b));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.q(X1);
                        xf0Var.g(X1, ld0Var);
                        k.addView(xf0Var, zdf.t(80, 80, 49, 0, 21, 0, 13));
                        int i2 = j6c.A6;
                        TextView b = ymf.b(context, 20.0f, i2, true, null);
                        b.setText(on6.M0(2131752965, null));
                        b.setGravity(17);
                        k.addView(b, zdf.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b2 = ymf.b(context, 14.0f, i2, false, null);
                        le9.r(null, null, 2131752966, new Object[]{gl3.G(null, null, X1)}, b2);
                        b2.setGravity(17);
                        k.addView(b2, zdf.t(-1, -2, 7, 32, 0, 32, 19));
                        r3c r3cVar = new r3c(context, f6cVar);
                        int i3 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        r3cVar.setBackground(new pq2(colorDrawable, j6c.V0(context, 2131231237, j6c.u0(j6c.V6, f6cVar))));
                        m7c.x(r3cVar, colorDrawable, j6c.U6, f6cVar, PorterDuff.Mode.SRC_IN);
                        r3cVar.setFixedSize(12);
                        k.addView(r3cVar, zdf.t(-1, 12, 7, 0, 0, 0, 0));
                        qq5 qq5Var = new qq5(context, f6cVar);
                        qq5Var.setText(on6.M0(2131752967, null));
                        k.addView(qq5Var, zdf.t(-1, -2, 7, 0, 0, 0, 0));
                        f71 f71Var = new f71(f6cVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i4 = 0;
                        while (i4 < h.size()) {
                            kv0 kv0Var = (kv0) h.get(i4);
                            boolean z4 = z3;
                            if (i4 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            jv0 jv0Var = new jv0(kv0Var, z2, context);
                            int i5 = j6c.c6;
                            ew0 ew0Var2 = ew0Var;
                            w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 2, i3);
                            i7c M = m7c.M(i5);
                            jv0Var.setBackground(c0);
                            m7c.j(jv0Var, c0, null, M, f6cVar);
                            int i6 = i3;
                            jv0Var.setOnClickListener(new xg(strArr, kv0Var, arrayList, f71Var, (byte) 5));
                            k.addView(jv0Var, zdf.o(i6, 56));
                            arrayList.add(jv0Var);
                            i4++;
                            ew0Var = ew0Var2;
                            i3 = i6;
                            z3 = z4;
                        }
                        ew0 ew0Var3 = ew0Var;
                        f71Var.i(on6.M0(2131752969, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        f71Var.setEnabled(z);
                        k.addView(f71Var, zdf.t(-1, 48, 7, 8, 8, 8, 4));
                        i.Q = k;
                        i.G(j6c.b5);
                        f71Var.setOnClickListener(new xg(zArr, ew0Var3, strArr, i, (byte) 6));
                        i.setOnDismissListener(new cg(zArr, ew0Var3, (byte) 6));
                        i.show();
                    } catch (Exception e) {
                        u(kx0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(kx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, lx2 lx2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new e47(this, lx2Var, strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        lx2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        ix0 ix0Var = this.a;
        if (ix0Var != null && ix0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        ix0 ix0Var2 = this.a;
        if (ix0Var2 != null && ix0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        ix0 ix0Var3 = this.a;
        if (ix0Var3 != null) {
            ix0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        gd0 gd0Var = this.s;
        if (z && ix0Var3 != null && gd0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(gd0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 26));
            animatorSet.start();
        } else {
            if (ix0Var3 != null) {
                ix0Var3.setAlpha(1.0f);
            }
            if (gd0Var != null) {
                gd0Var.setAlpha(0.0f);
                gd0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        if (lv0Var != null && this.b0 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            lv0Var.n(optString, jSONObject.optString("value"));
                            u(kx0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(kx0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void U() {
        ix0 ix0Var = this.a;
        if (ix0Var != null && this.s0) {
            ix0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!pkd.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            ix0 ix0Var2 = this.a;
            if (!ix0Var2.V) {
                mkd.a(ix0Var2, "TelegramWebviewProxyMessage", singleton, new xh0(ix0Var2, (byte) 14));
                this.a.V = true;
            }
            if (pkd.a("DOCUMENT_START_SCRIPT")) {
                ix0 ix0Var3 = this.a;
                if (ix0Var3.W == null) {
                    boolean z = mkd.a;
                    if (pkd.d.b()) {
                        ix0Var3.W = new kf8((ScriptHandlerBoundaryInterface) m01.a(ScriptHandlerBoundaryInterface.class, mkd.c(ix0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 20);
                        return;
                    }
                    nhc.i("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.ix0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx0.V(ix0, java.lang.Object):void");
    }

    public final void W(int i, ee eeVar, Runnable runnable) {
        if (eeVar != null && !k(i)) {
            eeVar.setOnDismissListener(new cg(this, runnable, (byte) 7));
            this.g0 = eeVar;
            eeVar.n0 = false;
            eeVar.show();
            if (this.P0 != i) {
                this.P0 = i;
                this.Q0 = 0;
                this.R0 = 0L;
            }
            this.Q0++;
        }
    }

    public final void Y(String str) {
        String str2;
        String M0 = on6.M0(2131743401, "UnknownError");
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
                pj4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                ix0 ix0Var = this.a;
                if (ix0Var != null) {
                    removeView(ix0Var);
                }
            }
        }
    }

    public final void b(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        if (lv0Var != null && this.b0 != null) {
            try {
                String string = new JSONObject(str).getString("req_id");
                try {
                    lv0Var.m(new JSONObject());
                    u(kx0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        tq0 tq0Var = this.n0;
        if (tq0Var == null) {
            this.n0 = tq0.b(getContext(), this.Q, this.b0.id);
        } else {
            tq0Var.f();
        }
    }

    public final kx0 d() {
        ix0 ix0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = ix0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e47 e47Var;
        Uri[] uriArr;
        if (i == v18.s4) {
            ix0 ix0Var = this.a;
            if (ix0Var != null) {
                ix0Var.setBackgroundColor(h(j6c.X5));
            }
            if (!this.u0) {
                int i3 = j6c.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                gd0 gd0Var = this.s;
                gd0Var.setColorFilter(porterDuffColorFilter);
                oyb oybVar = this.r;
                if (oybVar != null) {
                    oybVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                gd0Var.invalidate();
            }
            w();
            return;
        }
        if (i == v18.h5) {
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
        } else if (i == v18.i5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (e47Var = this.c0) != null) {
                e47Var.run();
                this.c0 = null;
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
                RectF rectF = cm.P;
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
                if (!cm.n0) {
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
        pj4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            if (ix0Var.getParent() != null) {
                removeView(this.a);
            }
            if (!this.F0) {
                this.a.destroy();
                I(this.a);
            }
            this.R = false;
            if (this.n0 != null) {
                this.n0 = null;
            }
            if (this.q0 != null) {
                this.q0 = null;
            }
            if (this.r0 != null) {
                this.r0 = null;
            }
            ss0 ss0Var = this.o0;
            if (ss0Var != null) {
                ss0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new d51(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof w42) {
            w42 w42Var = (w42) getParent();
            if (w42Var.N) {
                return (int) ((w42Var.getMeasuredHeight() - w42Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        ix0 ix0Var = this.a;
        if (ix0Var == null) {
            return null;
        }
        return i(ix0Var.getUrl());
    }

    public BotWebViewContainer$WebViewProxy getProxy() {
        return this.y0;
    }

    public String getTrustedOrigin() {
        return this.K0;
    }

    public String getUrlLoaded() {
        return this.b;
    }

    public ix0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        f6c f6cVar = this.e;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    public final void j(kx0 kx0Var, lv0 lv0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (lv0Var != null && this.b0 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("req_id");
                try {
                    String optString = jSONObject2.optString("key");
                    if (optString == null) {
                        u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = lv0Var.f(optString);
                        if (lv0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(kx0Var, str2, jSONObject);
                            return;
                        }
                        u(kx0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(kx0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(kx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
    }

    public final boolean k(int i) {
        if (this.g0 != null || (this.R0 > 0 && System.currentTimeMillis() < this.R0)) {
            return true;
        }
        if (this.P0 != i || this.Q0 <= 3) {
            return false;
        }
        this.R0 = System.currentTimeMillis() + 3000;
        this.Q0 = 0;
        return true;
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        invalidate();
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof w42)) {
            w42 w42Var = (w42) getParent();
            if (z) {
                if (w42Var.getSwipeOffsetY() == w42Var.getTopActionBarOffsetY() + (-w42Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (w42Var.getTopActionBarOffsetY() + ((w42Var.getMeasuredHeight() - w42Var.getOffsetY()) - w42Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / cm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    v18.f(this.Q).d(new gw0(this, ny6.m("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(kx0 kx0Var) {
        boolean z;
        if (kx0Var != null) {
            String str = (String) kx0Var.e;
            if (((nx0) kx0Var.c) == this && ((ix0) kx0Var.d) == this.a && kx0Var.a == this.w0 && (z = kx0Var.b) == this.x0) {
                if (z) {
                    if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.K0) && TextUtils.equals(str, getOriginHost())) {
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
        if (this.x0) {
            if (TextUtils.isEmpty(this.K0) || !TextUtils.equals(this.K0, getOriginHost())) {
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
        v18.e().b(this, v18.s4);
        v18.e().b(this, v18.h5);
        v18.e().b(this, v18.i5);
        setTag(2131296353, new iz(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        v18.e().n(this, v18.s4);
        v18.e().n(this, v18.h5);
        v18.e().n(this, v18.i5);
        setTag(2131296353, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.E0;
        if (i3 >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
        this.n.f = getMeasuredWidth();
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.e0) {
            l(true, false);
        }
    }

    public final void p(int i, long j) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
        TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
        String p = muc.p(X1);
        gd0 gd0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            gd0Var.setVisibility(0);
            gd0Var.setAlpha(1.0f);
            gd0Var.p(null, null, pyb.g(2131624006, Integer.valueOf(h(j6c.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(i).b.bots;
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
                tL_attachMenuBotIcon = l47.l0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                gd0Var.setVisibility(0);
                gd0Var.setAlpha(1.0f);
                gd0Var.m(qy5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        f6c f6cVar = this.e;
        if (Y1 != null && (botInfo = Y1.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            gd0Var.setVisibility(0);
            gd0Var.setAlpha(1.0f);
            oyb i4 = pyb.i(512, 512, Y1.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, j6c.tj, f6cVar);
            }
            gd0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = cm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        gd0Var.setVisibility(0);
        gd0Var.setAlpha(1.0f);
        oyb i5 = pyb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, j6c.tj, f6cVar);
        }
        gd0Var.p(null, null, this.r);
        setupFlickerParams(true);
    }

    public final void q(int i, String str, boolean z) {
        String str2;
        this.Q = i;
        if (this.s0) {
            this.w0++;
            this.x0 = z;
            if (z) {
                str2 = i(str);
            } else {
                str2 = null;
            }
            this.K0 = str2;
            if (this.a != null) {
                U();
            }
        }
        v18.f(i).d(new gw0(this, str, (byte) 1));
    }

    public final void s(kx0 kx0Var) {
        if (this.b0 != null) {
            c();
            tq0 tq0Var = this.n0;
            if (tq0Var == null) {
                return;
            }
            try {
                u(kx0Var, "biometry_info_received", tq0Var.e());
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(qw0 qw0Var) {
        this.c = qw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (cm.B(i) > 0.7f) {
            a = j6c.a(0.0f, -0.15f, i);
        } else {
            a = j6c.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        gd0 gd0Var = this.s;
        gd0Var.setColorFilter(porterDuffColorFilter);
        oyb oybVar = this.r;
        if (oybVar != null) {
            oybVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, j6c.tj, this.e);
        }
        this.u0 = true;
        gd0Var.invalidate();
        invalidate();
    }

    public void setForceHeight(int i) {
        if (this.E0 == i) {
            return;
        }
        this.E0 = i;
        requestLayout();
    }

    public void setIsBackButtonVisible(boolean z) {
        this.V = z;
    }

    public void setOnCloseRequestedListener(Runnable runnable) {
        this.H0 = runnable;
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(vvc vvcVar) {
        this.T0 = vvcVar;
    }

    public void setOpener(ix0 ix0Var) {
        ix0 ix0Var2;
        this.z0 = ix0Var;
        if (!this.s0 && (ix0Var2 = this.a) != null) {
            ix0Var2.f = ix0Var;
        }
    }

    public void setParentActivity(Activity activity) {
        this.d0 = activity;
    }

    public void setViewPortByMeasureSuppressed(boolean z) {
        this.e0 = z;
    }

    public void setViewPortHeightOffset(float f) {
        this.D0 = f;
    }

    public void setWasOpenedByBot(tkd tkdVar) {
        this.J0 = tkdVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(lx2 lx2Var) {
        this.x = lx2Var;
    }

    public void setWebViewScrollListener(mx0 mx0Var) {
        this.d = mx0Var;
        ix0 ix0Var = this.a;
        if (ix0Var != null) {
            ix0Var.f(this, mx0Var);
        }
    }

    public final void u(kx0 kx0Var, String str, JSONObject jSONObject) {
        if (!m(kx0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        gd0 gd0Var;
        int h;
        try {
            if (this.a != null && (h = h(j6c.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (gd0Var = this.s) != null) {
                int i = this.t0;
                int i2 = j6c.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    gd0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    oyb oybVar = this.r;
                    if (oybVar != null) {
                        oybVar.m = Integer.valueOf(this.t0);
                    }
                    gd0Var.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        v18.f(this.Q).d(new gw0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ty0.u(this.e, true);
        } catch (Exception e) {
            pj4.g(e, true);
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

    public void I(ix0 ix0Var) {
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
