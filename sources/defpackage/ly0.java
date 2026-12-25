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
public abstract class ly0 extends FrameLayout implements r28, w6c {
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
    public amd J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public iy0 N0;
    public String O;
    public final ww0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public zwc T0;
    public long U;
    public boolean V;
    public boolean W;
    public gy0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public ox0 c;
    public z47 c0;
    public ky0 d;
    public Activity d0;
    public final z6c e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public ef g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public jd1 k0;
    public boolean l0;
    public String m0;
    public final hh1 n;
    public sr0 n0;
    public rt0 o0;
    public ks0 p0;
    public jw0 q0;
    public jzb r;
    public jw0 r0;
    public final ge0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public my2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public gy0 z0;

    public ly0(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        hh1 hh1Var = new hh1();
        this.n = hh1Var;
        int i2 = d7c.xi;
        this.H = h(i2);
        int i3 = d7c.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = yuc.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new ww0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = z6cVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        hh1Var.k = false;
        hh1Var.b(i, 153);
        ge0 ge0Var = new ge0(this, context);
        this.s = ge0Var;
        int h = h(d7c.tj);
        this.t0 = h;
        ge0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        ge0Var.getImageReceiver().V0 = true;
        addView(ge0Var, eff.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(uo6.M0(2131752856, null));
        f8c.X(textView, d7c.s6, z6cVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = cn.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, eff.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(k31.x(Uri.parse(str2), "https", null, Q(cn.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            rk4.g(e, true);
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
        sb.append(cq7.w1(yuc.w0).r4.I2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String L0 = cn.L0(str, false);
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
            return k31.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = k09.p(scheme, "://", host);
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
        String L0 = cn.L0(str, false);
        if (L0 != null) {
            if (L0.endsWith("." + cq7.w1(yuc.w0).r4.I2.f) && (str2 = (String) W0.get(L0)) != null) {
                return k31.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        ge0 ge0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ge0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = cn.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        ge0Var.requestLayout();
    }

    private void setupWebView(gy0 gy0Var) {
        V(gy0Var, null);
    }

    public static void t(int i, gy0 gy0Var, iy0 iy0Var, String str, JSONObject jSONObject) {
        if (gy0Var == null) {
            return;
        }
        v28.f(i).d(new xl7(gy0Var, iy0Var, str, jSONObject, (byte) 15));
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

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r56, final defpackage.iy0 r57, java.lang.String r58, java.lang.String r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, iy0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            rk4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            rk4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (k31.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        k31.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(gy0 gy0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.f(null, null);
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

    public final void L(int i, gy0 gy0Var, Object obj, String str, boolean z) {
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
        V(gy0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.M0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / cn.p), "right", 0, "bottom", 0));
        this.M0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / cn.p), "top", Float.valueOf(rect.top / cn.p), "right", Float.valueOf(rect.right / cn.p), "bottom", Float.valueOf(rect.bottom / cn.p)));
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
            rk4.g(e, true);
        }
    }

    public final void P(iy0 iy0Var, jw0 jw0Var, String str) {
        z6c z6cVar;
        boolean z;
        boolean z2;
        if (jw0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = jw0Var.h(optString);
                        if (h.isEmpty()) {
                            u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        cx0 cx0Var = new cx0(this, iy0Var, string, jw0Var, optString);
                        e T = LaunchActivity.T();
                        if (T != null) {
                            z6cVar = T.getResourceProvider();
                        } else {
                            z6cVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        h01 h2 = hd9.h(1, z6cVar, context, false);
                        LinearLayout j = hd9.j(context, 1);
                        yg0 yg0Var = new yg0(context);
                        TLRPC.User b2 = cq7.w1(jw0Var.a).b2(Long.valueOf(jw0Var.b));
                        le0 le0Var = new le0((z6c) null);
                        le0Var.q(b2);
                        yg0Var.g(b2, le0Var);
                        j.addView(yg0Var, eff.t(80, 80, 49, 0, 21, 0, 13));
                        int i = d7c.A6;
                        TextView b = eof.b(context, 20.0f, i, true, null);
                        b.setText(uo6.M0(2131752933, null));
                        b.setGravity(17);
                        j.addView(b, eff.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b3 = eof.b(context, 14.0f, i, false, null);
                        hd9.q(null, null, 2131752934, new Object[]{im3.G(null, null, b2)}, b3);
                        b3.setGravity(17);
                        j.addView(b3, eff.t(-1, -2, 7, 32, 0, 32, 19));
                        m4c m4cVar = new m4c(context, z6cVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        m4cVar.setBackground(new qr2(colorDrawable, d7c.X0(context, 2131231238, d7c.u0(d7c.V6, z6cVar))));
                        f8c.x(m4cVar, colorDrawable, d7c.U6, z6cVar, PorterDuff.Mode.SRC_IN);
                        m4cVar.setFixedSize(12);
                        j.addView(m4cVar, eff.t(-1, 12, 7, 0, 0, 0, 0));
                        tr5 tr5Var = new tr5(context, z6cVar);
                        tr5Var.setText(uo6.M0(2131752935, null));
                        j.addView(tr5Var, eff.t(-1, -2, 7, 0, 0, 0, 0));
                        d81 d81Var = new d81(z6cVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            iw0 iw0Var = (iw0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            hw0 hw0Var = new hw0(iw0Var, z2, context);
                            int i4 = d7c.c6;
                            cx0 cx0Var2 = cx0Var;
                            k3a d0 = d7c.d0(d7c.u0(i4, z6cVar), 2, i2);
                            b8c M = f8c.M(i4);
                            hw0Var.setBackground(d0);
                            f8c.j(hw0Var, d0, null, M, z6cVar);
                            int i5 = i2;
                            hw0Var.setOnClickListener(new xh(strArr, iw0Var, arrayList, d81Var, (byte) 5));
                            j.addView(hw0Var, eff.o(i5, 56));
                            arrayList.add(hw0Var);
                            i3++;
                            cx0Var = cx0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        cx0 cx0Var3 = cx0Var;
                        d81Var.i(uo6.M0(2131752937, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        d81Var.setEnabled(z);
                        j.addView(d81Var, eff.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.Q = j;
                        h2.H(d7c.b5);
                        d81Var.setOnClickListener(new xh(zArr, cx0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new ch(zArr, cx0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(iy0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(iy0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, my2 my2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new z47(this, my2Var, strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        my2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        gy0 gy0Var = this.a;
        if (gy0Var != null && gy0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        gy0 gy0Var2 = this.a;
        if (gy0Var2 != null && gy0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        gy0 gy0Var3 = this.a;
        if (gy0Var3 != null) {
            gy0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        ge0 ge0Var = this.s;
        if (z && gy0Var3 != null && ge0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(ge0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 28));
            animatorSet.start();
        } else {
            if (gy0Var3 != null) {
                gy0Var3.setAlpha(1.0f);
            }
            if (ge0Var != null) {
                ge0Var.setAlpha(0.0f);
                ge0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        if (jw0Var != null && this.b0 != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            jw0Var.n(optString, jSONObject.optString("value"));
                            u(iy0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(iy0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    public final void U() {
        gy0 gy0Var = this.a;
        if (gy0Var != null && this.s0) {
            gy0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!wld.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            gy0 gy0Var2 = this.a;
            if (!gy0Var2.V) {
                tld.a(gy0Var2, "TelegramWebviewProxyMessage", singleton, new wg0(gy0Var2, (byte) 16));
                this.a.V = true;
            }
            if (wld.a("DOCUMENT_START_SCRIPT")) {
                gy0 gy0Var3 = this.a;
                if (gy0Var3.W == null) {
                    boolean z = tld.a;
                    if (wld.d.b()) {
                        gy0Var3.W = new ef9((ScriptHandlerBoundaryInterface) l11.a(ScriptHandlerBoundaryInterface.class, tld.c(gy0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 10);
                        return;
                    }
                    bid.c("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.gy0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly0.V(gy0, java.lang.Object):void");
    }

    public final void W(int i, ef efVar, Runnable runnable) {
        if (efVar != null && !k(i)) {
            efVar.setOnDismissListener(new ch(this, runnable, (byte) 7));
            this.g0 = efVar;
            efVar.n0 = false;
            efVar.show();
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
        String M0 = uo6.M0(2131743328, "UnknownError");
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
                rk4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                gy0 gy0Var = this.a;
                if (gy0Var != null) {
                    removeView(gy0Var);
                }
            }
        }
    }

    public final void b(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        if (jw0Var != null && this.b0 != null) {
            try {
                String string = new JSONObject(str).getString("req_id");
                try {
                    jw0Var.m(new JSONObject());
                    u(iy0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        sr0 sr0Var = this.n0;
        if (sr0Var == null) {
            this.n0 = sr0.b(getContext(), this.Q, this.b0.id);
        } else {
            sr0Var.f();
        }
    }

    public final iy0 d() {
        gy0 gy0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = gy0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        z47 z47Var;
        Uri[] uriArr;
        if (i == v28.w4) {
            gy0 gy0Var = this.a;
            if (gy0Var != null) {
                gy0Var.setBackgroundColor(h(d7c.X5));
            }
            if (!this.u0) {
                int i3 = d7c.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                ge0 ge0Var = this.s;
                ge0Var.setColorFilter(porterDuffColorFilter);
                jzb jzbVar = this.r;
                if (jzbVar != null) {
                    jzbVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                ge0Var.invalidate();
            }
            w();
            return;
        }
        if (i == v28.l5) {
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
        } else if (i == v28.m5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (z47Var = this.c0) != null) {
                z47Var.run();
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
                RectF rectF = cn.P;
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
                if (!cn.n0) {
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
        rk4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            if (gy0Var.getParent() != null) {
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
            rt0 rt0Var = this.o0;
            if (rt0Var != null) {
                rt0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new b61(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof r52) {
            r52 r52Var = (r52) getParent();
            if (r52Var.N) {
                return (int) ((r52Var.getMeasuredHeight() - r52Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        gy0 gy0Var = this.a;
        if (gy0Var == null) {
            return null;
        }
        return i(gy0Var.getUrl());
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

    public gy0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        z6c z6cVar = this.e;
        if (z6cVar != null) {
            return z6cVar.h(i);
        }
        return d7c.v0(null, i, false);
    }

    public final void j(iy0 iy0Var, jw0 jw0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (jw0Var != null && this.b0 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("req_id");
                try {
                    String optString = jSONObject2.optString("key");
                    if (optString == null) {
                        u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = jw0Var.f(optString);
                        if (jw0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(iy0Var, str2, jSONObject);
                            return;
                        }
                        u(iy0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(iy0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(iy0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof r52)) {
            r52 r52Var = (r52) getParent();
            if (z) {
                if (r52Var.getSwipeOffsetY() == r52Var.getTopActionBarOffsetY() + (-r52Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (r52Var.getTopActionBarOffsetY() + ((r52Var.getMeasuredHeight() - r52Var.getOffsetY()) - r52Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / cn.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    v28.f(this.Q).d(new ex0(this, jz6.n("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(iy0 iy0Var) {
        boolean z;
        if (iy0Var != null) {
            String str = (String) iy0Var.e;
            if (((ly0) iy0Var.c) == this && ((gy0) iy0Var.d) == this.a && iy0Var.a == this.w0 && (z = iy0Var.b) == this.x0) {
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
        v28.e().b(this, v28.w4);
        v28.e().b(this, v28.l5);
        v28.e().b(this, v28.m5);
        setTag(2131296353, new k00(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        v28.e().n(this, v28.w4);
        v28.e().n(this, v28.l5);
        v28.e().n(this, v28.m5);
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
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = cq7.w1(i).c2(j);
        String p = lvc.p(b2);
        ge0 ge0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            ge0Var.p(null, null, kzb.g(2131624006, Integer.valueOf(h(d7c.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(i).b.bots;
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
                tL_attachMenuBotIcon = i57.m0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                ge0Var.setVisibility(0);
                ge0Var.setAlpha(1.0f);
                ge0Var.m(tz5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        z6c z6cVar = this.e;
        if (c2 != null && (botInfo = c2.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            ge0Var.setVisibility(0);
            ge0Var.setAlpha(1.0f);
            jzb i4 = kzb.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, d7c.tj, z6cVar);
            }
            ge0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = cn.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        ge0Var.setVisibility(0);
        ge0Var.setAlpha(1.0f);
        jzb i5 = kzb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, d7c.tj, z6cVar);
        }
        ge0Var.p(null, null, this.r);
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
        v28.f(i).d(new ex0(this, str, (byte) 1));
    }

    public final void s(iy0 iy0Var) {
        if (this.b0 != null) {
            c();
            sr0 sr0Var = this.n0;
            if (sr0Var == null) {
                return;
            }
            try {
                u(iy0Var, "biometry_info_received", sr0Var.e());
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(ox0 ox0Var) {
        this.c = ox0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (cn.B(i) > 0.7f) {
            a = d7c.a(0.0f, -0.15f, i);
        } else {
            a = d7c.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        ge0 ge0Var = this.s;
        ge0Var.setColorFilter(porterDuffColorFilter);
        jzb jzbVar = this.r;
        if (jzbVar != null) {
            jzbVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, d7c.tj, this.e);
        }
        this.u0 = true;
        ge0Var.invalidate();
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
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(zwc zwcVar) {
        this.T0 = zwcVar;
    }

    public void setOpener(gy0 gy0Var) {
        gy0 gy0Var2;
        this.z0 = gy0Var;
        if (!this.s0 && (gy0Var2 = this.a) != null) {
            gy0Var2.f = gy0Var;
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

    public void setWasOpenedByBot(amd amdVar) {
        this.J0 = amdVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(my2 my2Var) {
        this.x = my2Var;
    }

    public void setWebViewScrollListener(ky0 ky0Var) {
        this.d = ky0Var;
        gy0 gy0Var = this.a;
        if (gy0Var != null) {
            gy0Var.f(this, ky0Var);
        }
    }

    public final void u(iy0 iy0Var, String str, JSONObject jSONObject) {
        if (!m(iy0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        ge0 ge0Var;
        int h;
        try {
            if (this.a != null && (h = h(d7c.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (ge0Var = this.s) != null) {
                int i = this.t0;
                int i2 = d7c.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    ge0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    jzb jzbVar = this.r;
                    if (jzbVar != null) {
                        jzbVar.m = Integer.valueOf(this.t0);
                    }
                    ge0Var.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        v28.f(this.Q).d(new ex0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = rz0.u(this.e, true);
        } catch (Exception e) {
            rk4.g(e, true);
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

    public void I(gy0 gy0Var) {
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
