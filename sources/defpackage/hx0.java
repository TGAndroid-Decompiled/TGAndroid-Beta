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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public abstract class hx0 extends FrameLayout implements uv7, tie {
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
    public zwf J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public ex0 N0;
    public String O;
    public final sv0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public a8f T0;
    public long U;
    public boolean V;
    public boolean W;
    public cx0 a;
    public boolean a0;
    public String b;
    public qzc b0;
    public kw0 c;
    public jy6 c0;
    public gx0 d;
    public Activity d0;
    public final wie e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ze g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public xb1 k0;
    public boolean l0;
    public String m0;
    public final uf1 n;
    public qq0 n0;
    public ps0 o0;
    public ir0 p0;
    public fv0 q0;
    public lob r;
    public fv0 r0;
    public final od0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public ov2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public cx0 z0;

    public hx0(int i, wie wieVar, Context context, boolean z) {
        super(context);
        uf1 uf1Var = new uf1();
        this.n = uf1Var;
        int i2 = aje.xi;
        this.H = h(i2);
        int i3 = aje.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = b6f.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new sv0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = wieVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        uf1Var.k = false;
        uf1Var.b(i, 153);
        od0 od0Var = new od0(this, context);
        this.s = od0Var;
        int h = h(aje.tj);
        this.t0 = h;
        od0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        od0Var.getImageReceiver().V0 = true;
        addView(od0Var, nqh.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(ki6.M0(2131752856, null));
        cke.X(textView, aje.s6, wieVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = nm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, nqh.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(e21.x(Uri.parse(str2), "https", null, Q(nm.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            tg4.g(e, true);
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
        sb.append((String) gj7.w1(b6f.w0).r4.J2.g);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String L0 = nm.L0(str, false);
            try {
                L0 = IDN.toASCII(L0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(L0);
            HashMap hashMap = W0;
            if (hashMap == null) {
                hashMap = new HashMap();
                W0 = hashMap;
            }
            hashMap.put(Q, L0);
            return e21.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = vs8.p(scheme, "://", host);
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
        String L0 = nm.L0(str, false);
        if (L0 != null) {
            if (L0.endsWith("." + ((String) gj7.w1(b6f.w0).r4.J2.g)) && (str2 = (String) W0.get(L0)) != null) {
                return e21.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        od0 od0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = nm.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        od0Var.requestLayout();
    }

    private void setupWebView(cx0 cx0Var) {
        V(cx0Var, null);
    }

    public static void t(int i, cx0 cx0Var, ex0 ex0Var, String str, JSONObject jSONObject) {
        if (cx0Var == null) {
            return;
        }
        yv7.f(i).d(new cf7(cx0Var, ex0Var, str, jSONObject, (byte) 15));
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

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r55, final defpackage.ex0 r56, java.lang.String r57, java.lang.String r58) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, ex0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            tg4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            tg4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (e21.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        e21.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(cx0 cx0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        cx0 cx0Var = this.a;
        if (cx0Var != null) {
            cx0Var.f(null, null);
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

    public final void L(int i, cx0 cx0Var, Object obj, String str, boolean z) {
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
        V(cx0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.M0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / nm.p), "right", 0, "bottom", 0));
        this.M0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / nm.p), "top", Float.valueOf(rect.top / nm.p), "right", Float.valueOf(rect.right / nm.p), "bottom", Float.valueOf(rect.bottom / nm.p)));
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
            tg4.g(e, true);
        }
    }

    public final void P(ex0 ex0Var, fv0 fv0Var, String str) {
        wie wieVar;
        boolean z;
        boolean z2;
        if (fv0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject c = twh.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ex0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = fv0Var.h(optString);
                        if (h.isEmpty()) {
                            u(ex0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        yv0 yv0Var = new yv0(this, ex0Var, string, fv0Var, optString);
                        e T = LaunchActivity.T();
                        if (T != null) {
                            wieVar = T.getResourceProvider();
                        } else {
                            wieVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        dz0 h2 = g59.h(1, wieVar, context, false);
                        LinearLayout j = g59.j(context, 1);
                        cg0 cg0Var = new cg0(context);
                        qzc b2 = gj7.w1(fv0Var.a).b2(Long.valueOf(fv0Var.b));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(b2);
                        cg0Var.g(b2, sd0Var);
                        j.addView(cg0Var, nqh.t(80, 80, 49, 0, 21, 0, 13));
                        int i = aje.A6;
                        TextView b = c0i.b(context, 20.0f, i, true, null);
                        b.setText(ki6.M0(2131752933, null));
                        b.setGravity(17);
                        j.addView(b, nqh.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b3 = c0i.b(context, 14.0f, i, false, null);
                        g59.q(null, null, 2131752934, new Object[]{fj3.G(null, null, b2)}, b3);
                        b3.setGravity(17);
                        j.addView(b3, nqh.t(-1, -2, 7, 32, 0, 32, 19));
                        jge jgeVar = new jge(context, wieVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        jgeVar.setBackground(new vo2(colorDrawable, aje.X0(context, 2131231238, aje.u0(aje.V6, wieVar))));
                        cke.x(jgeVar, colorDrawable, aje.U6, wieVar, PorterDuff.Mode.SRC_IN);
                        jgeVar.setFixedSize(12);
                        j.addView(jgeVar, nqh.t(-1, 12, 7, 0, 0, 0, 0));
                        zl5 zl5Var = new zl5(context, wieVar);
                        zl5Var.setText(ki6.M0(2131752935, null));
                        j.addView(zl5Var, nqh.t(-1, -2, 7, 0, 0, 0, 0));
                        v61 v61Var = new v61(wieVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            ev0 ev0Var = (ev0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            dv0 dv0Var = new dv0(ev0Var, z2, context);
                            int i4 = aje.c6;
                            yv0 yv0Var2 = yv0Var;
                            wu9 d0 = aje.d0(aje.u0(i4, wieVar), 2, i2);
                            yje M = cke.M(i4);
                            dv0Var.setBackground(d0);
                            cke.j(dv0Var, d0, null, M, wieVar);
                            int i5 = i2;
                            dv0Var.setOnClickListener(new th(strArr, ev0Var, arrayList, v61Var, (byte) 5));
                            j.addView(dv0Var, nqh.o(i5, 56));
                            arrayList.add(dv0Var);
                            i3++;
                            yv0Var = yv0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        yv0 yv0Var3 = yv0Var;
                        v61Var.i(ki6.M0(2131752937, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        v61Var.setEnabled(z);
                        j.addView(v61Var, nqh.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.Q = j;
                        h2.F(aje.b5);
                        v61Var.setOnClickListener(new th(zArr, yv0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new yg(zArr, yv0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(ex0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(ex0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, ov2 ov2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new jy6(this, ov2Var, strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        ov2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        cx0 cx0Var = this.a;
        if (cx0Var != null && cx0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        cx0 cx0Var2 = this.a;
        if (cx0Var2 != null && cx0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        cx0 cx0Var3 = this.a;
        if (cx0Var3 != null) {
            cx0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        od0 od0Var = this.s;
        if (z && cx0Var3 != null && od0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(od0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 27));
            animatorSet.start();
        } else {
            if (cx0Var3 != null) {
                cx0Var3.setAlpha(1.0f);
            }
            if (od0Var != null) {
                od0Var.setAlpha(0.0f);
                od0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(ex0 ex0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var != null && this.b0 != null) {
            try {
                JSONObject c = twh.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ex0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            fv0Var.n(optString, c.optString("value"));
                            u(ex0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(ex0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(ex0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(ex0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void U() {
        cx0 cx0Var = this.a;
        if (cx0Var != null && this.s0) {
            cx0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!vwf.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            cx0 cx0Var2 = this.a;
            if (!cx0Var2.V) {
                swf.a(cx0Var2, "TelegramWebviewProxyMessage", singleton, new ag0(cx0Var2, (byte) 16));
                this.a.V = true;
            }
            if (vwf.a("DOCUMENT_START_SCRIPT")) {
                cx0 cx0Var3 = this.a;
                if (cx0Var3.W == null) {
                    boolean z = swf.a;
                    if (vwf.d.b()) {
                        cx0Var3.W = new p77((ScriptHandlerBoundaryInterface) f01.a(ScriptHandlerBoundaryInterface.class, swf.c(cx0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 22);
                        return;
                    }
                    qwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.cx0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx0.V(cx0, java.lang.Object):void");
    }

    public final void W(int i, ze zeVar, Runnable runnable) {
        if (zeVar != null && !k(i)) {
            zeVar.setOnDismissListener(new yg(this, runnable, (byte) 7));
            this.g0 = zeVar;
            zeVar.n0 = false;
            zeVar.show();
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
        String M0 = ki6.M0(2131743328, "UnknownError");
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
                tg4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                cx0 cx0Var = this.a;
                if (cx0Var != null) {
                    removeView(cx0Var);
                }
            }
        }
    }

    public final void b(ex0 ex0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var != null && this.b0 != null) {
            try {
                String string = twh.c(str).getString("req_id");
                try {
                    fv0Var.m(new JSONObject());
                    u(ex0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(ex0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        qq0 qq0Var = this.n0;
        if (qq0Var == null) {
            this.n0 = qq0.b(getContext(), this.Q, this.b0.id);
        } else {
            qq0Var.f();
        }
    }

    public final ex0 d() {
        cx0 cx0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = cx0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jy6 jy6Var;
        Uri[] uriArr;
        if (i == yv7.w4) {
            cx0 cx0Var = this.a;
            if (cx0Var != null) {
                cx0Var.setBackgroundColor(h(aje.X5));
            }
            if (!this.u0) {
                int i3 = aje.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                od0 od0Var = this.s;
                od0Var.setColorFilter(porterDuffColorFilter);
                lob lobVar = this.r;
                if (lobVar != null) {
                    lobVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                od0Var.invalidate();
            }
            w();
            return;
        }
        if (i == yv7.l5) {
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
        } else if (i == yv7.m5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (jy6Var = this.c0) != null) {
                jy6Var.run();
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
                RectF rectF = nm.P;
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
                if (!nm.n0) {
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
        tg4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        cx0 cx0Var = this.a;
        if (cx0Var != null) {
            if (cx0Var.getParent() != null) {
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
            ps0 ps0Var = this.o0;
            if (ps0Var != null) {
                ps0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new u41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof o32) {
            o32 o32Var = (o32) getParent();
            if (o32Var.N) {
                return (int) ((o32Var.getMeasuredHeight() - o32Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        cx0 cx0Var = this.a;
        if (cx0Var == null) {
            return null;
        }
        return i(cx0Var.getUrl());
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

    public cx0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        wie wieVar = this.e;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    public final void j(ex0 ex0Var, fv0 fv0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (fv0Var != null && this.b0 != null) {
            try {
                JSONObject c = twh.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ex0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = fv0Var.f(optString);
                        if (fv0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(ex0Var, str2, jSONObject);
                            return;
                        }
                        u(ex0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(ex0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(ex0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof o32)) {
            o32 o32Var = (o32) getParent();
            if (z) {
                if (o32Var.getSwipeOffsetY() == o32Var.getTopActionBarOffsetY() + (-o32Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (o32Var.getTopActionBarOffsetY() + ((o32Var.getMeasuredHeight() - o32Var.getOffsetY()) - o32Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / nm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    yv7.f(this.Q).d(new aw0(this, ss6.o("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(ex0 ex0Var) {
        boolean z;
        if (ex0Var != null) {
            String str = (String) ex0Var.e;
            if (((hx0) ex0Var.c) == this && ((cx0) ex0Var.d) == this.a && ex0Var.a == this.w0 && (z = ex0Var.b) == this.x0) {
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
        yv7.e().b(this, yv7.w4);
        yv7.e().b(this, yv7.l5);
        yv7.e().b(this, yv7.m5);
        setTag(2131296353, new tz(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        yv7.e().n(this, yv7.w4);
        yv7.e().n(this, yv7.l5);
        yv7.e().n(this, yv7.m5);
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
        ppb ppbVar;
        oqb oqbVar;
        TL_bots.botAppSettings botappsettings;
        qpb qpbVar;
        qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
        rzc c2 = gj7.w1(i).c2(j);
        String p = n6f.p(b2);
        od0 od0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            od0Var.p(null, null, mob.g(2131624006, Integer.valueOf(h(aje.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<ppb> arrayList = sy6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                ppb ppbVar2 = arrayList.get(i2);
                i2++;
                ppbVar = ppbVar2;
                if (ppbVar.bot_id == j) {
                    break;
                }
            } else {
                ppbVar = null;
                break;
            }
        }
        boolean z = true;
        if (ppbVar != null) {
            ArrayList<qpb> arrayList2 = ppbVar.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    qpb qpbVar2 = arrayList2.get(i3);
                    i3++;
                    qpbVar = qpbVar2;
                    if (qpbVar.name.equals("placeholder_static")) {
                        break;
                    }
                } else {
                    qpbVar = null;
                    break;
                }
            }
            if (qpbVar == null) {
                qpbVar = sy6.m0(ppbVar);
            } else {
                z = false;
            }
            if (qpbVar != null) {
                od0Var.setVisibility(0);
                od0Var.setAlpha(1.0f);
                od0Var.m(yt5.b(qpbVar.icon), null, null, ppbVar);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        wie wieVar = this.e;
        if (c2 != null && (oqbVar = c2.bot_info) != null && (botappsettings = oqbVar.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            lob i4 = mob.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, aje.tj, wieVar);
            }
            od0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = nm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        od0Var.setVisibility(0);
        od0Var.setAlpha(1.0f);
        lob i5 = mob.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, aje.tj, wieVar);
        }
        od0Var.p(null, null, this.r);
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
        yv7.f(i).d(new aw0(this, str, (byte) 1));
    }

    public final void s(ex0 ex0Var) {
        if (this.b0 != null) {
            c();
            qq0 qq0Var = this.n0;
            if (qq0Var == null) {
                return;
            }
            try {
                u(ex0Var, "biometry_info_received", qq0Var.e());
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public void setBotUser(qzc qzcVar) {
        this.b0 = qzcVar;
    }

    public void setDelegate(kw0 kw0Var) {
        this.c = kw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (nm.B(i) > 0.7f) {
            a = aje.a(0.0f, -0.15f, i);
        } else {
            a = aje.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        od0 od0Var = this.s;
        od0Var.setColorFilter(porterDuffColorFilter);
        lob lobVar = this.r;
        if (lobVar != null) {
            lobVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, aje.tj, this.e);
        }
        this.u0 = true;
        od0Var.invalidate();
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
        cx0 cx0Var = this.a;
        if (cx0Var != null) {
            cx0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(a8f a8fVar) {
        this.T0 = a8fVar;
    }

    public void setOpener(cx0 cx0Var) {
        cx0 cx0Var2;
        this.z0 = cx0Var;
        if (!this.s0 && (cx0Var2 = this.a) != null) {
            cx0Var2.f = cx0Var;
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

    public void setWasOpenedByBot(zwf zwfVar) {
        this.J0 = zwfVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(ov2 ov2Var) {
        this.x = ov2Var;
    }

    public void setWebViewScrollListener(gx0 gx0Var) {
        this.d = gx0Var;
        cx0 cx0Var = this.a;
        if (cx0Var != null) {
            cx0Var.f(this, gx0Var);
        }
    }

    public final void u(ex0 ex0Var, String str, JSONObject jSONObject) {
        if (!m(ex0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        od0 od0Var;
        int h;
        try {
            if (this.a != null && (h = h(aje.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (od0Var = this.s) != null) {
                int i = this.t0;
                int i2 = aje.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    od0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    lob lobVar = this.r;
                    if (lobVar != null) {
                        lobVar.m = Integer.valueOf(this.t0);
                    }
                    od0Var.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        yv7.f(this.Q).d(new aw0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ny0.u(this.e, true);
        } catch (Exception e) {
            tg4.g(e, true);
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

    public void I(cx0 cx0Var) {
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
