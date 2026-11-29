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
public abstract class qw0 extends FrameLayout implements kp7, tqb {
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
    public n2d G0;
    public String H;
    public String H0;
    public int I;
    public final Rect I0;
    public int J;
    public int J0;
    public String K;
    public ow0 K0;
    public String L;
    public final bv0 L0;
    public String M;
    public int M0;
    public int N;
    public int N0;
    public boolean O;
    public long O0;
    public boolean P;
    public final int P0;
    public long Q;
    public ofc Q0;
    public long R;
    public boolean S;
    public boolean T;
    public boolean U;
    public TLRPC.User V;
    public bu6 W;
    public mw0 a;
    public Activity a0;
    public String b;
    public boolean b0;
    public uv0 c;
    public String c0;
    public pw0 d;
    public ie d0;
    public final wqb e;
    public int e0;
    public final TextView f;
    public long f0;
    public long g0;
    public boolean h;
    public jb1 h0;
    public boolean i0;
    public String j0;
    public up0 k0;
    public tr0 l0;
    public mq0 m0;
    public final ff1 n;
    public ou0 n0;
    public ou0 o0;
    public final boolean p0;
    public int q0;
    public gjb r;
    public boolean r0;
    public final mc0 s;
    public BotWebViewContainer$BotWebViewProxy s0;
    public long t0;
    public boolean u0;
    public BotWebViewContainer$WebViewProxy v0;
    public boolean w;
    public mw0 w0;
    public uu2 x;
    public int x0;
    public ValueCallback y;
    public boolean y0;
    public boolean z0;

    public qw0(int i, wqb wqbVar, Context context, boolean z) {
        super(context);
        ff1 ff1Var = new ff1();
        this.n = ff1Var;
        int i2 = brb.Fi;
        this.E = h(i2);
        int i3 = brb.Ji;
        this.F = h(i3);
        this.G = "";
        this.I = h(i2);
        this.J = h(i3);
        this.K = "";
        this.L = "";
        this.N = aec.t0;
        this.B0 = -1;
        this.I0 = new Rect(0, 0, 0, 0);
        this.J0 = 0;
        this.L0 = new bv0(this, (byte) 2);
        this.M0 = -1;
        this.N0 = 0;
        int i4 = S0;
        S0 = i4 + 1;
        this.P0 = i4;
        this.p0 = z;
        this.e = wqbVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.a0 = (Activity) context;
        }
        ff1Var.k = false;
        ff1Var.b(i, 153);
        mc0 mc0Var = new mc0(this, context);
        this.s = mc0Var;
        int h = h(brb.Bj);
        this.q0 = h;
        mc0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        mc0Var.getImageReceiver().S0 = true;
        addView(mc0Var, dve.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(nd6.M0(2131752862, null));
        asb.X(textView, brb.y6, wqbVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int L = hm.L(16.0f);
        textView.setPadding(L, L, L, L);
        addView(textView, dve.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(m11.x(Uri.parse(str2), "https", null, Q(hm.J0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            fd4.g(e, true);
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
        sb.append(ye7.t1(aec.t0).m4.B2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String J0 = hm.J0(str, false);
            try {
                J0 = IDN.toASCII(J0, 1);
            } catch (Exception unused) {
            }
            String Q = Q(J0);
            HashMap hashMap = T0;
            if (hashMap == null) {
                hashMap = new HashMap();
                T0 = hashMap;
            }
            hashMap.put(Q, J0);
            return m11.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = um8.p(scheme, "://", host);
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
        String J0 = hm.J0(str, false);
        if (J0 != null) {
            if (J0.endsWith("." + ye7.t1(aec.t0).m4.B2.f) && (str2 = (String) T0.get(J0)) != null) {
                return m11.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        mc0 mc0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mc0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int L = hm.L(100.0f);
            layoutParams.height = L;
            layoutParams.width = L;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        mc0Var.requestLayout();
    }

    private void setupWebView(mw0 mw0Var) {
        V(mw0Var, null);
    }

    public static void t(int i, mw0 mw0Var, ow0 ow0Var, String str, JSONObject jSONObject) {
        if (mw0Var == null) {
            return;
        }
        op7.f(i).d(new rb7(mw0Var, ow0Var, str, jSONObject, (byte) 15));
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

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r57, final defpackage.ow0 r58, java.lang.String r59, java.lang.String r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, ow0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            fd4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.c0, str)) {
                this.c0 = null;
            }
        } catch (JSONException e) {
            fd4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.Q > 10000 && z2) {
            return;
        }
        this.Q = 0L;
        boolean[] zArr = {false};
        if (m11.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        m11.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(mw0 mw0Var);

    public final void J() {
        e("preserveWebView");
        this.C0 = true;
        if (this.p0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.t0++;
        }
        mw0 mw0Var = this.a;
        if (mw0Var != null) {
            mw0Var.f(null, null);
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

    public final void L(int i, mw0 mw0Var, Object obj, String str, boolean z) {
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
        V(mw0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.J0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / hm.p), "right", 0, "bottom", 0));
        this.J0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.I0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / hm.p), "top", Float.valueOf(rect.top / hm.p), "right", Float.valueOf(rect.right / hm.p), "bottom", Float.valueOf(rect.bottom / hm.p)));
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
            fd4.g(e, true);
        }
    }

    public final void P(ow0 ow0Var, ou0 ou0Var, String str) {
        wqb wqbVar;
        boolean z;
        boolean z2;
        if (ou0Var != null && this.V != null) {
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(ow0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = ou0Var.h(optString);
                        if (h.isEmpty()) {
                            u(ow0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        hv0 hv0Var = new hv0(this, ow0Var, string, ou0Var, optString);
                        e S = LaunchActivity.S();
                        if (S != null) {
                            wqbVar = S.getResourceProvider();
                        } else {
                            wqbVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        my0 h2 = mk9.h(1, wqbVar, context, false);
                        LinearLayout j = mk9.j(context, 1);
                        df0 df0Var = new df0(context);
                        TLRPC.User Y1 = ye7.t1(ou0Var.a).Y1(Long.valueOf(ou0Var.b));
                        rc0 rc0Var = new rc0((wqb) null);
                        rc0Var.q(Y1);
                        df0Var.g(Y1, rc0Var);
                        j.addView(df0Var, dve.t(80, 80, 49, 0, 21, 0, 13));
                        int i = brb.G6;
                        TextView b = k3f.b(context, 20.0f, i, true, null);
                        b.setText(nd6.M0(2131752939, null));
                        b.setGravity(17);
                        j.addView(b, dve.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b2 = k3f.b(context, 14.0f, i, false, null);
                        mk9.r(null, null, 2131752940, new Object[]{fh3.G(null, null, Y1)}, b2);
                        b2.setGravity(17);
                        j.addView(b2, dve.t(-1, -2, 7, 32, 0, 32, 19));
                        job jobVar = new job(context, wqbVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        jobVar.setBackground(new go2(colorDrawable, brb.V0(context, 2131231233, brb.v0(brb.b7, wqbVar))));
                        asb.x(jobVar, colorDrawable, brb.a7, wqbVar, PorterDuff.Mode.SRC_IN);
                        jobVar.setFixedSize(12);
                        j.addView(jobVar, dve.t(-1, 12, 7, 0, 0, 0, 0));
                        fh5 fh5Var = new fh5(context, wqbVar);
                        fh5Var.setText(nd6.M0(2131752941, null));
                        j.addView(fh5Var, dve.t(-1, -2, 7, 0, 0, 0, 0));
                        c61 c61Var = new c61(wqbVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            nu0 nu0Var = (nu0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            mu0 mu0Var = new mu0(nu0Var, z2, context);
                            int i4 = brb.i6;
                            hv0 hv0Var2 = hv0Var;
                            hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 2, i2);
                            wrb M = asb.M(i4);
                            mu0Var.setBackground(f0);
                            asb.j(mu0Var, f0, null, M, wqbVar);
                            int i5 = i2;
                            mu0Var.setOnClickListener(new ch(strArr, nu0Var, arrayList, c61Var, (byte) 5));
                            j.addView(mu0Var, dve.o(i5, 56));
                            arrayList.add(mu0Var);
                            i3++;
                            hv0Var = hv0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        hv0 hv0Var3 = hv0Var;
                        c61Var.i(nd6.M0(2131752943, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c61Var.setEnabled(z);
                        j.addView(c61Var, dve.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.O = j;
                        h2.L(brb.h5);
                        c61Var.setOnClickListener(new ch(zArr, hv0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new hg(zArr, hv0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(ow0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(ow0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, uu2 uu2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.W = new bu6(this, uu2Var, strArr, (byte) 29);
                Activity activity = this.a0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        uu2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        mw0 mw0Var = this.a;
        if (mw0Var != null && mw0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        mw0 mw0Var2 = this.a;
        if (mw0Var2 != null && mw0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        mw0 mw0Var3 = this.a;
        if (mw0Var3 != null) {
            mw0Var3.b = true;
        }
        if (this.O) {
            e("setPageLoaded: already loaded");
            return;
        }
        mc0 mc0Var = this.s;
        if (z && mw0Var3 != null && mc0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(mc0Var, property, 0.0f));
            animatorSet.addListener(new h0(this, (byte) 26));
            animatorSet.start();
        } else {
            if (mw0Var3 != null) {
                mw0Var3.setAlpha(1.0f);
            }
            if (mc0Var != null) {
                mc0Var.setAlpha(0.0f);
                mc0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.O = true;
        this.c.getClass();
    }

    public final void T(ow0 ow0Var, ou0 ou0Var, String str, String str2, String str3) {
        if (ou0Var != null && this.V != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("req_id");
                try {
                    String optString = jSONObject.optString("key");
                    if (optString == null) {
                        u(ow0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            ou0Var.n(optString, jSONObject.optString("value"));
                            u(ow0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(ow0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(ow0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(ow0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
    }

    public final void U() {
        mw0 mw0Var = this.a;
        if (mw0Var != null && this.p0) {
            mw0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!j2d.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            mw0 mw0Var2 = this.a;
            if (!mw0Var2.S) {
                g2d.a(mw0Var2, "TelegramWebviewProxyMessage", singleton, new zg0(mw0Var2, (byte) 15));
                this.a.S = true;
            }
            if (j2d.a("DOCUMENT_START_SCRIPT")) {
                mw0 mw0Var3 = this.a;
                if (mw0Var3.T == null) {
                    boolean z = g2d.a;
                    if (j2d.d.b()) {
                        mw0Var3.T = new ha9((ScriptHandlerBoundaryInterface) pz0.a(ScriptHandlerBoundaryInterface.class, g2d.c(mw0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 7);
                        return;
                    }
                    xjc.f("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.mw0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw0.V(mw0, java.lang.Object):void");
    }

    public final void W(int i, ie ieVar, Runnable runnable) {
        if (ieVar != null && !k(i)) {
            ieVar.setOnDismissListener(new hg(this, runnable, (byte) 7));
            this.d0 = ieVar;
            ieVar.k0 = false;
            ieVar.show();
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
        String M0 = nd6.M0(2131743502, "UnknownError");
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
                fd4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                mw0 mw0Var = this.a;
                if (mw0Var != null) {
                    removeView(mw0Var);
                }
            }
        }
    }

    public final void b(ow0 ow0Var, ou0 ou0Var, String str, String str2, String str3) {
        if (ou0Var != null && this.V != null) {
            try {
                String string = new JSONObject(str).getString("req_id");
                try {
                    ou0Var.m(new JSONObject());
                    u(ow0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(ow0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.V == null) {
            return;
        }
        up0 up0Var = this.k0;
        if (up0Var == null) {
            this.k0 = up0.b(getContext(), this.N, this.V.id);
        } else {
            up0Var.f();
        }
    }

    public final ow0 d() {
        mw0 mw0Var = this.a;
        long j = this.t0;
        boolean z = this.u0;
        String str = this.H0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = mw0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bu6 bu6Var;
        Uri[] uriArr;
        if (i == op7.q4) {
            mw0 mw0Var = this.a;
            if (mw0Var != null) {
                mw0Var.setBackgroundColor(h(brb.d6));
            }
            if (!this.r0) {
                int i3 = brb.Bj;
                int h = h(i3);
                this.q0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                mc0 mc0Var = this.s;
                mc0Var.setColorFilter(porterDuffColorFilter);
                gjb gjbVar = this.r;
                if (gjbVar != null) {
                    gjbVar.n = Integer.valueOf(this.q0);
                    this.r.e(i3, this.e, 1.0f, false);
                }
                mc0Var.invalidate();
            }
            w();
        } else if (i == op7.f5) {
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
        } else if (i == op7.g5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (bu6Var = this.W) != null) {
                bu6Var.run();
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
                RectF rectF = hm.P;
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
                if (!hm.m0) {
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
        fd4.b("[webviewcontainer] #" + this.P0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.C0);
        mw0 mw0Var = this.a;
        if (mw0Var != null) {
            if (mw0Var.getParent() != null) {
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
            tr0 tr0Var = this.l0;
            if (tr0Var != null) {
                tr0Var.f.remove(this.L0);
                this.l0 = null;
                this.K0 = null;
            }
        }
    }

    public final void g(String str) {
        new d41(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.s0;
    }

    public int getMinHeight() {
        if (getParent() instanceof j32) {
            j32 j32Var = (j32) getParent();
            if (j32Var.K) {
                return (int) ((j32Var.getMeasuredHeight() - j32Var.getOffsetY()) + this.A0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        mw0 mw0Var = this.a;
        if (mw0Var == null) {
            return null;
        }
        return i(mw0Var.getUrl());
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

    public mw0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        wqb wqbVar = this.e;
        if (wqbVar != null) {
            return wqbVar.h(i);
        }
        return brb.w0(null, i, false);
    }

    public final void j(ow0 ow0Var, ou0 ou0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (ou0Var != null && this.V != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                String string = jSONObject2.getString("req_id");
                try {
                    String optString = jSONObject2.optString("key");
                    if (optString == null) {
                        u(ow0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = ou0Var.f(optString);
                        if (ou0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(ow0Var, str2, jSONObject);
                            return;
                        }
                        u(ow0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(ow0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(ow0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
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
        if ((this.O || z2) && (z3 = this.p0) && (getParent() instanceof j32)) {
            j32 j32Var = (j32) getParent();
            if (z) {
                if (j32Var.getSwipeOffsetY() == j32Var.getTopActionBarOffsetY() + (-j32Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.P = z4;
            }
            int max = Math.max(getMinHeight(), (int) (j32Var.getTopActionBarOffsetY() + ((j32Var.getMeasuredHeight() - j32Var.getOffsetY()) - j32Var.getSwipeOffsetY()) + this.A0));
            if (z2 || max != this.x0 || this.y0 != z || this.z0 != this.P) {
                this.x0 = max;
                this.y0 = z;
                this.z0 = this.P;
                String str = "{height:" + (max / hm.p) + ",is_state_stable:" + z + ",is_expanded:" + this.P + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    op7.f(this.N).d(new jv0(this, te4.y("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(ow0 ow0Var) {
        boolean z;
        if (ow0Var != null) {
            String str = (String) ow0Var.e;
            if (((qw0) ow0Var.c) == this && ((mw0) ow0Var.d) == this.a && ow0Var.a == this.t0 && (z = ow0Var.b) == this.u0) {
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
        op7.e().b(this, op7.q4);
        op7.e().b(this, op7.f5);
        op7.e().b(this, op7.g5);
        setTag(2131296353, new s20(this, (byte) 1));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        op7.e().n(this, op7.q4);
        op7.e().n(this, op7.f5);
        op7.e().n(this, op7.g5);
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
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
        TLRPC.UserFull Z1 = ye7.t1(i).Z1(j);
        String p = nec.p(Y1);
        mc0 mc0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            mc0Var.setVisibility(0);
            mc0Var.setAlpha(1.0f);
            mc0Var.p(null, null, hjb.g(2131624006, Integer.valueOf(h(brb.a7))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(i).b.bots;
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
                tL_attachMenuBotIcon = iu6.l0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                mc0Var.setVisibility(0);
                mc0Var.setAlpha(1.0f);
                mc0Var.n(ep5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        wqb wqbVar = this.e;
        if (Z1 != null && (botInfo = Z1.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            mc0Var.setVisibility(0);
            mc0Var.setAlpha(1.0f);
            gjb i4 = hjb.i(512, 512, Z1.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.n = Integer.valueOf(this.q0);
                this.r.e(brb.Bj, wqbVar, 1.0f, false);
            }
            mc0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = hm.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        mc0Var.setVisibility(0);
        mc0Var.setAlpha(1.0f);
        gjb i5 = hjb.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.n = Integer.valueOf(this.q0);
            this.r.e(brb.Bj, wqbVar, 1.0f, false);
        }
        mc0Var.p(null, null, this.r);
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
        op7.f(i).d(new jv0(this, str, (byte) 1));
    }

    public final void s(ow0 ow0Var) {
        if (this.V != null) {
            c();
            up0 up0Var = this.k0;
            if (up0Var == null) {
                return;
            }
            try {
                u(ow0Var, "biometry_info_received", up0Var.e());
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.V = user;
    }

    public void setDelegate(uv0 uv0Var) {
        this.c = uv0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (hm.B(i) > 0.7f) {
            a = brb.a(0.0f, -0.15f, i);
        } else {
            a = brb.a(0.025f, 0.15f, i);
        }
        if (this.q0 == a) {
            return;
        }
        this.q0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        mc0 mc0Var = this.s;
        mc0Var.setColorFilter(porterDuffColorFilter);
        gjb gjbVar = this.r;
        if (gjbVar != null) {
            gjbVar.n = Integer.valueOf(this.q0);
            this.r.e(brb.Bj, this.e, 1.0f, false);
        }
        this.r0 = true;
        mc0Var.invalidate();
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
        mw0 mw0Var = this.a;
        if (mw0Var != null) {
            mw0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(ofc ofcVar) {
        this.Q0 = ofcVar;
    }

    public void setOpener(mw0 mw0Var) {
        mw0 mw0Var2;
        this.w0 = mw0Var;
        if (!this.p0 && (mw0Var2 = this.a) != null) {
            mw0Var2.f = mw0Var;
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

    public void setWasOpenedByBot(n2d n2dVar) {
        this.G0 = n2dVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.F0 = z;
    }

    public void setWebViewProgressListener(uu2 uu2Var) {
        this.x = uu2Var;
    }

    public void setWebViewScrollListener(pw0 pw0Var) {
        this.d = pw0Var;
        mw0 mw0Var = this.a;
        if (mw0Var != null) {
            mw0Var.f(this, pw0Var);
        }
    }

    public final void u(ow0 ow0Var, String str, JSONObject jSONObject) {
        if (!m(ow0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        mc0 mc0Var;
        int h;
        try {
            if (this.a != null && (h = h(brb.d6)) != this.D0) {
                this.D0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.r0 && (mc0Var = this.s) != null) {
                int i = this.q0;
                int i2 = brb.Bj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.q0 = h2;
                    mc0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    gjb gjbVar = this.r;
                    if (gjbVar != null) {
                        gjbVar.n = Integer.valueOf(this.q0);
                    }
                    mc0Var.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.p0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        op7.f(this.N).d(new jv0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = wx0.u(this.e, true);
        } catch (Exception e) {
            fd4.g(e, true);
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

    public void I(mw0 mw0Var) {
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
