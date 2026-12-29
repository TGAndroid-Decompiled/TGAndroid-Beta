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
public abstract class hx0 extends FrameLayout implements ax7, rle {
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
    public t0g J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public fx0 N0;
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
    public rbf T0;
    public long U;
    public boolean V;
    public boolean W;
    public dx0 a;
    public boolean a0;
    public String b;
    public k2d b0;
    public lw0 c;
    public qz6 c0;
    public gx0 d;
    public Activity d0;
    public final ule e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ze g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public yb1 k0;
    public boolean l0;
    public String m0;
    public final vf1 n;
    public qq0 n0;
    public ps0 o0;
    public ir0 p0;
    public fv0 q0;
    public tqb r;
    public fv0 r0;
    public final od0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public pv2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public dx0 z0;

    public hx0(int i, ule uleVar, Context context, boolean z) {
        super(context);
        vf1 vf1Var = new vf1();
        this.n = vf1Var;
        int i2 = yle.xi;
        this.H = h(i2);
        int i3 = yle.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = t9f.w0;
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
        this.e = uleVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        vf1Var.k = false;
        vf1Var.b(i, 153);
        od0 od0Var = new od0(this, context);
        this.s = od0Var;
        int h = h(yle.tj);
        this.t0 = h;
        od0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        od0Var.getImageReceiver().V0 = true;
        addView(od0Var, euh.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(fj6.M0(2131752856, null));
        ane.X(textView, yle.s6, uleVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = nm.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, euh.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(f21.x(Uri.parse(str2), "https", null, Q(nm.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            ug4.g(e, true);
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
        sb.append((String) mk7.w1(t9f.w0).r4.L2.g);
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
            return f21.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = nu8.p(scheme, "://", host);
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
            if (L0.endsWith("." + ((String) mk7.w1(t9f.w0).r4.L2.g)) && (str2 = (String) W0.get(L0)) != null) {
                return f21.x(Uri.parse(str), "tonsite", null, str2, null);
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

    private void setupWebView(dx0 dx0Var) {
        V(dx0Var, null);
    }

    public static void t(int i, dx0 dx0Var, fx0 fx0Var, String str, JSONObject jSONObject) {
        if (dx0Var == null) {
            return;
        }
        ex7.f(i).d(new jg7(dx0Var, fx0Var, str, jSONObject, (byte) 15));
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

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r55, final defpackage.fx0 r56, java.lang.String r57, java.lang.String r58) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, fx0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            ug4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            ug4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (f21.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        f21.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(dx0 dx0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.f(null, null);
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

    public final void L(int i, dx0 dx0Var, Object obj, String str, boolean z) {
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
        V(dx0Var, obj);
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
            ug4.g(e, true);
        }
    }

    public final void P(fx0 fx0Var, fv0 fv0Var, String str) {
        ule uleVar;
        boolean z;
        boolean z2;
        if (fv0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject c = j0i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = fv0Var.h(optString);
                        if (h.isEmpty()) {
                            u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        yv0 yv0Var = new yv0(this, fx0Var, string, fv0Var, optString);
                        e T = LaunchActivity.T();
                        if (T != null) {
                            uleVar = T.getResourceProvider();
                        } else {
                            uleVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        dz0 h2 = y69.h(1, uleVar, context, false);
                        LinearLayout j = y69.j(context, 1);
                        cg0 cg0Var = new cg0(context);
                        k2d b2 = mk7.w1(fv0Var.a).b2(Long.valueOf(fv0Var.b));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(b2);
                        cg0Var.g(b2, sd0Var);
                        j.addView(cg0Var, euh.t(80, 80, 49, 0, 21, 0, 13));
                        int i = yle.A6;
                        TextView b = s3i.b(context, 20.0f, i, true, null);
                        b.setText(fj6.M0(2131752933, null));
                        b.setGravity(17);
                        j.addView(b, euh.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b3 = s3i.b(context, 14.0f, i, false, null);
                        y69.q(null, null, 2131752934, new Object[]{gj3.G(null, null, b2)}, b3);
                        b3.setGravity(17);
                        j.addView(b3, euh.t(-1, -2, 7, 32, 0, 32, 19));
                        fje fjeVar = new fje(context, uleVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        fjeVar.setBackground(new wo2(colorDrawable, yle.X0(context, 2131231238, yle.u0(yle.V6, uleVar))));
                        ane.x(fjeVar, colorDrawable, yle.U6, uleVar, PorterDuff.Mode.SRC_IN);
                        fjeVar.setFixedSize(12);
                        j.addView(fjeVar, euh.t(-1, 12, 7, 0, 0, 0, 0));
                        bm5 bm5Var = new bm5(context, uleVar);
                        bm5Var.setText(fj6.M0(2131752935, null));
                        j.addView(bm5Var, euh.t(-1, -2, 7, 0, 0, 0, 0));
                        w61 w61Var = new w61(uleVar, context, true);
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
                            int i4 = yle.c6;
                            yv0 yv0Var2 = yv0Var;
                            qw9 d0 = yle.d0(yle.u0(i4, uleVar), 2, i2);
                            wme M = ane.M(i4);
                            dv0Var.setBackground(d0);
                            ane.j(dv0Var, d0, null, M, uleVar);
                            int i5 = i2;
                            dv0Var.setOnClickListener(new th(strArr, ev0Var, arrayList, w61Var, (byte) 5));
                            j.addView(dv0Var, euh.o(i5, 56));
                            arrayList.add(dv0Var);
                            i3++;
                            yv0Var = yv0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        yv0 yv0Var3 = yv0Var;
                        w61Var.i(fj6.M0(2131752937, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        w61Var.setEnabled(z);
                        j.addView(w61Var, euh.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.Q = j;
                        h2.F(yle.b5);
                        w61Var.setOnClickListener(new th(zArr, yv0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new yg(zArr, yv0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(fx0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(fx0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, pv2 pv2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new qz6(this, pv2Var, strArr, (byte) 29);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        pv2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        dx0 dx0Var = this.a;
        if (dx0Var != null && dx0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        dx0 dx0Var2 = this.a;
        if (dx0Var2 != null && dx0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        dx0 dx0Var3 = this.a;
        if (dx0Var3 != null) {
            dx0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        od0 od0Var = this.s;
        if (z && dx0Var3 != null && od0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(od0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 27));
            animatorSet.start();
        } else {
            if (dx0Var3 != null) {
                dx0Var3.setAlpha(1.0f);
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

    public final void T(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var != null && this.b0 != null) {
            try {
                JSONObject c = j0i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            fv0Var.n(optString, c.optString("value"));
                            u(fx0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(fx0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }

    public final void U() {
        dx0 dx0Var = this.a;
        if (dx0Var != null && this.s0) {
            dx0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!p0g.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            dx0 dx0Var2 = this.a;
            if (!dx0Var2.V) {
                m0g.a(dx0Var2, "TelegramWebviewProxyMessage", singleton, new ag0(dx0Var2, (byte) 16));
                this.a.V = true;
            }
            if (p0g.a("DOCUMENT_START_SCRIPT")) {
                dx0 dx0Var3 = this.a;
                if (dx0Var3.W == null) {
                    boolean z = m0g.a;
                    if (p0g.d.b()) {
                        dx0Var3.W = new v87((ScriptHandlerBoundaryInterface) f01.a(ScriptHandlerBoundaryInterface.class, m0g.c(dx0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 22);
                        return;
                    }
                    xwf.c("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.dx0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hx0.V(dx0, java.lang.Object):void");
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
        String M0 = fj6.M0(2131743294, "UnknownError");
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
                ug4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                dx0 dx0Var = this.a;
                if (dx0Var != null) {
                    removeView(dx0Var);
                }
            }
        }
    }

    public final void b(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        if (fv0Var != null && this.b0 != null) {
            try {
                String string = j0i.c(str).getString("req_id");
                try {
                    fv0Var.m(new JSONObject());
                    u(fx0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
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

    public final fx0 d() {
        dx0 dx0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = dx0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qz6 qz6Var;
        Uri[] uriArr;
        if (i == ex7.w4) {
            dx0 dx0Var = this.a;
            if (dx0Var != null) {
                dx0Var.setBackgroundColor(h(yle.X5));
            }
            if (!this.u0) {
                int i3 = yle.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                od0 od0Var = this.s;
                od0Var.setColorFilter(porterDuffColorFilter);
                tqb tqbVar = this.r;
                if (tqbVar != null) {
                    tqbVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                od0Var.invalidate();
            }
            w();
            return;
        }
        if (i == ex7.l5) {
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
        } else if (i == ex7.m5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (qz6Var = this.c0) != null) {
                qz6Var.run();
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
        ug4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            if (dx0Var.getParent() != null) {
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
        new v41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof p32) {
            p32 p32Var = (p32) getParent();
            if (p32Var.N) {
                return (int) ((p32Var.getMeasuredHeight() - p32Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        dx0 dx0Var = this.a;
        if (dx0Var == null) {
            return null;
        }
        return i(dx0Var.getUrl());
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

    public dx0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        ule uleVar = this.e;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    public final void j(fx0 fx0Var, fv0 fv0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (fv0Var != null && this.b0 != null) {
            try {
                JSONObject c = j0i.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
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
                            u(fx0Var, str2, jSONObject);
                            return;
                        }
                        u(fx0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(fx0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(fx0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof p32)) {
            p32 p32Var = (p32) getParent();
            if (z) {
                if (p32Var.getSwipeOffsetY() == p32Var.getTopActionBarOffsetY() + (-p32Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (p32Var.getTopActionBarOffsetY() + ((p32Var.getMeasuredHeight() - p32Var.getOffsetY()) - p32Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / nm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    ex7.f(this.Q).d(new aw0(this, zt6.o("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(fx0 fx0Var) {
        boolean z;
        if (fx0Var != null) {
            String str = (String) fx0Var.e;
            if (((hx0) fx0Var.c) == this && ((dx0) fx0Var.d) == this.a && fx0Var.a == this.w0 && (z = fx0Var.b) == this.x0) {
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
        ex7.e().b(this, ex7.w4);
        ex7.e().b(this, ex7.l5);
        ex7.e().b(this, ex7.m5);
        setTag(2131296353, new tz(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        ex7.e().n(this, ex7.w4);
        ex7.e().n(this, ex7.l5);
        ex7.e().n(this, ex7.m5);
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
        wrb wrbVar;
        wsb wsbVar;
        TL_bots.botAppSettings botappsettings;
        yrb yrbVar;
        k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
        l2d c2 = mk7.w1(i).c2(j);
        String p = faf.p(b2);
        od0 od0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            od0Var.p(null, null, uqb.g(2131624006, Integer.valueOf(h(yle.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<wrb> arrayList = zz6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                wrb wrbVar2 = arrayList.get(i2);
                i2++;
                wrbVar = wrbVar2;
                if (wrbVar.bot_id == j) {
                    break;
                }
            } else {
                wrbVar = null;
                break;
            }
        }
        boolean z = true;
        if (wrbVar != null) {
            ArrayList<yrb> arrayList2 = wrbVar.icons;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    yrb yrbVar2 = arrayList2.get(i3);
                    i3++;
                    yrbVar = yrbVar2;
                    if (yrbVar.name.equals("placeholder_static")) {
                        break;
                    }
                } else {
                    yrbVar = null;
                    break;
                }
            }
            if (yrbVar == null) {
                yrbVar = zz6.m0(wrbVar);
            } else {
                z = false;
            }
            if (yrbVar != null) {
                od0Var.setVisibility(0);
                od0Var.setAlpha(1.0f);
                od0Var.m(au5.b(yrbVar.icon), null, null, wrbVar);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        ule uleVar = this.e;
        if (c2 != null && (wsbVar = c2.bot_info) != null && (botappsettings = wsbVar.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            od0Var.setVisibility(0);
            od0Var.setAlpha(1.0f);
            tqb i4 = uqb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, yle.tj, uleVar);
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
        tqb i5 = uqb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, yle.tj, uleVar);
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
        ex7.f(i).d(new aw0(this, str, (byte) 1));
    }

    public final void s(fx0 fx0Var) {
        if (this.b0 != null) {
            c();
            qq0 qq0Var = this.n0;
            if (qq0Var == null) {
                return;
            }
            try {
                u(fx0Var, "biometry_info_received", qq0Var.e());
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public void setBotUser(k2d k2dVar) {
        this.b0 = k2dVar;
    }

    public void setDelegate(lw0 lw0Var) {
        this.c = lw0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (nm.B(i) > 0.7f) {
            a = yle.a(0.0f, -0.15f, i);
        } else {
            a = yle.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        od0 od0Var = this.s;
        od0Var.setColorFilter(porterDuffColorFilter);
        tqb tqbVar = this.r;
        if (tqbVar != null) {
            tqbVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, yle.tj, this.e);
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
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(rbf rbfVar) {
        this.T0 = rbfVar;
    }

    public void setOpener(dx0 dx0Var) {
        dx0 dx0Var2;
        this.z0 = dx0Var;
        if (!this.s0 && (dx0Var2 = this.a) != null) {
            dx0Var2.f = dx0Var;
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

    public void setWasOpenedByBot(t0g t0gVar) {
        this.J0 = t0gVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(pv2 pv2Var) {
        this.x = pv2Var;
    }

    public void setWebViewScrollListener(gx0 gx0Var) {
        this.d = gx0Var;
        dx0 dx0Var = this.a;
        if (dx0Var != null) {
            dx0Var.f(this, gx0Var);
        }
    }

    public final void u(fx0 fx0Var, String str, JSONObject jSONObject) {
        if (!m(fx0Var)) {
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
            if (this.a != null && (h = h(yle.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (od0Var = this.s) != null) {
                int i = this.t0;
                int i2 = yle.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    od0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    tqb tqbVar = this.r;
                    if (tqbVar != null) {
                        tqbVar.m = Integer.valueOf(this.t0);
                    }
                    od0Var.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        ex7.f(this.Q).d(new aw0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = ny0.u(this.e, true);
        } catch (Exception e) {
            ug4.g(e, true);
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

    public void I(dx0 dx0Var) {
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
