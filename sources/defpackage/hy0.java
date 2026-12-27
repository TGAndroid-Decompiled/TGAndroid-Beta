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
public abstract class hy0 extends FrameLayout implements a38, hrd {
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
    public o6f J0;
    public String K;
    public String K0;
    public int L;
    public final Rect L0;
    public int M;
    public int M0;
    public String N;
    public ey0 N0;
    public String O;
    public final sw0 O0;
    public String P;
    public int P0;
    public int Q;
    public int Q0;
    public boolean R;
    public long R0;
    public boolean S;
    public final int S0;
    public long T;
    public nhe T0;
    public long U;
    public boolean V;
    public boolean W;
    public cy0 a;
    public boolean a0;
    public String b;
    public TLRPC.User b0;
    public kx0 c;
    public h57 c0;
    public gy0 d;
    public Activity d0;
    public final krd e;
    public boolean e0;
    public final TextView f;
    public String f0;
    public df g0;
    public boolean h;
    public int h0;
    public long i0;
    public long j0;
    public fd1 k0;
    public boolean l0;
    public String m0;
    public final dh1 n;
    public or0 n0;
    public nt0 o0;
    public gs0 p0;
    public fw0 q0;
    public j0c r;
    public fw0 r0;
    public final ee0 s;
    public final boolean s0;
    public int t0;
    public boolean u0;
    public BotWebViewContainer$BotWebViewProxy v0;
    public boolean w;
    public long w0;
    public gy2 x;
    public boolean x0;
    public ValueCallback y;
    public BotWebViewContainer$WebViewProxy y0;
    public cy0 z0;

    public hy0(int i, krd krdVar, Context context, boolean z) {
        super(context);
        dh1 dh1Var = new dh1();
        this.n = dh1Var;
        int i2 = ord.xi;
        this.H = h(i2);
        int i3 = ord.Bi;
        this.I = h(i3);
        this.J = "";
        this.L = h(i2);
        this.M = h(i3);
        this.N = "";
        this.O = "";
        this.Q = mfe.w0;
        this.E0 = -1;
        this.L0 = new Rect(0, 0, 0, 0);
        this.M0 = 0;
        this.O0 = new sw0(this, (byte) 2);
        this.P0 = -1;
        this.Q0 = 0;
        int i4 = V0;
        V0 = i4 + 1;
        this.S0 = i4;
        this.s0 = z;
        this.e = krdVar;
        e("created new webview container");
        if (context instanceof Activity) {
            this.d0 = (Activity) context;
        }
        dh1Var.k = false;
        dh1Var.b(i, 153);
        ee0 ee0Var = new ee0(this, context);
        this.s = ee0Var;
        int h = h(ord.tj);
        this.t0 = h;
        ee0Var.setColorFilter(new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN));
        ee0Var.getImageReceiver().V0 = true;
        addView(ee0Var, tzg.e(-1, -2, 48));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setText(qo6.M0(2131752856, null));
        qsd.X(textView, ord.s6, krdVar);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        int M = an.M(16.0f);
        textView.setPadding(M, M, M, M);
        addView(textView, tzg.e(-1, -2, 17));
        setFocusable(false);
    }

    public static WebResourceResponse K(String str, String str2, Map map) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(g31.x(Uri.parse(str2), "https", null, Q(an.L0(str2, false)), null)).openConnection();
            httpURLConnection.setRequestMethod(str);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            httpURLConnection.connect();
            return new WebResourceResponse(httpURLConnection.getContentType().split(";", 2)[0], httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static String Q(String str) {
        try {
            str = IDN.toASCII(str, 1);
        } catch (Exception e) {
            mk4.g(e, true);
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
        sb.append(kq7.w1(mfe.w0).r4.K2.f);
        return sb.toString();
    }

    public static String X(String str) {
        if (str == null) {
            return str;
        }
        if (n(Uri.parse(str))) {
            String L0 = an.L0(str, false);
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
            return g31.x(Uri.parse(str), "https", null, Q, null);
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
                StringBuilder p = g19.p(scheme, "://", host);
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
        String L0 = an.L0(str, false);
        if (L0 != null) {
            if (L0.endsWith("." + kq7.w1(mfe.w0).r4.K2.f) && (str2 = (String) W0.get(L0)) != null) {
                return g31.x(Uri.parse(str), "tonsite", null, str2, null);
            }
            return str;
        }
        return str;
    }

    private void setupFlickerParams(boolean z) {
        int i;
        this.w = z;
        ee0 ee0Var = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ee0Var.getLayoutParams();
        if (z) {
            i = 17;
        } else {
            i = 48;
        }
        layoutParams.gravity = i;
        if (z) {
            int M = an.M(100.0f);
            layoutParams.height = M;
            layoutParams.width = M;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        ee0Var.requestLayout();
    }

    private void setupWebView(cy0 cy0Var) {
        V(cy0Var, null);
    }

    public static void t(int i, cy0 cy0Var, ey0 ey0Var, String str, JSONObject jSONObject) {
        if (cy0Var == null) {
            return;
        }
        e38.f(i).d(new dm7(cy0Var, ey0Var, str, jSONObject, (byte) 15));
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

    public final void C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy r54, final defpackage.ey0 r55, java.lang.String r56, java.lang.String r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy0.C(org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy, ey0, java.lang.String, java.lang.String):void");
    }

    public final void D(String str, String str2, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("slug", str);
            jSONObject.put("status", str2);
            v("invoice_closed", jSONObject);
            mk4.b("invoice_closed " + jSONObject);
            if (!z && Objects.equals(this.f0, str)) {
                this.f0 = null;
            }
        } catch (JSONException e) {
            mk4.g(e, true);
        }
    }

    public final void E(Uri uri, String str, boolean z, boolean z2, boolean z3) {
        if (System.currentTimeMillis() - this.T > 10000 && z2) {
            return;
        }
        this.T = 0L;
        boolean[] zArr = {false};
        if (g31.g(uri, false, zArr) && !zArr[0] && this.c != null) {
            setKeyboardFocusable(false);
        }
        g31.t(getContext(), uri, true, z, false, null, str, false, true, z3, false);
    }

    public abstract void H(cy0 cy0Var);

    public final void J() {
        e("preserveWebView");
        this.F0 = true;
        if (this.s0) {
            v("visibility_changed", x(Boolean.FALSE, "is_visible"));
            this.w0++;
        }
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.f(null, null);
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

    public final void L(int i, cy0 cy0Var, Object obj, String str, boolean z) {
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
        V(cy0Var, obj);
        if (z2) {
            v("visibility_changed", x(Boolean.TRUE, "is_visible"));
        }
    }

    public final void M(int i, boolean z) {
        if (!z && i == this.M0) {
            return;
        }
        v("content_safe_area_changed", z("left", 0, "top", Float.valueOf(i / an.p), "right", 0, "bottom", 0));
        this.M0 = i;
    }

    public final void N(Rect rect, boolean z) {
        if (rect != null) {
            Rect rect2 = this.L0;
            if (z || !rect2.equals(rect)) {
                v("safe_area_changed", z("left", Float.valueOf(rect.left / an.p), "top", Float.valueOf(rect.top / an.p), "right", Float.valueOf(rect.right / an.p), "bottom", Float.valueOf(rect.bottom / an.p)));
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
            mk4.g(e, true);
        }
    }

    public final void P(ey0 ey0Var, fw0 fw0Var, String str) {
        krd krdVar;
        boolean z;
        boolean z2;
        if (fw0Var != null && this.b0 != null) {
            boolean z3 = true;
            try {
                JSONObject c = d6h.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        ArrayList h = fw0Var.h(optString);
                        if (h.isEmpty()) {
                            u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "RESTORE_UNAVAILABLE"));
                            return;
                        }
                        Context context = getContext();
                        yw0 yw0Var = new yw0(this, ey0Var, string, fw0Var, optString);
                        e T = LaunchActivity.T();
                        if (T != null) {
                            krdVar = T.getResourceProvider();
                        } else {
                            krdVar = null;
                        }
                        String[] strArr = new String[1];
                        boolean[] zArr = new boolean[1];
                        d01 h2 = de9.h(1, krdVar, context, false);
                        LinearLayout j = de9.j(context, 1);
                        vg0 vg0Var = new vg0(context);
                        TLRPC.User b2 = kq7.w1(fw0Var.a).b2(Long.valueOf(fw0Var.b));
                        je0 je0Var = new je0((krd) null);
                        je0Var.q(b2);
                        vg0Var.g(b2, je0Var);
                        j.addView(vg0Var, tzg.t(80, 80, 49, 0, 21, 0, 13));
                        int i = ord.A6;
                        TextView b = c9h.b(context, 20.0f, i, true, null);
                        b.setText(qo6.M0(2131752933, null));
                        b.setGravity(17);
                        j.addView(b, tzg.t(-1, -2, 7, 32, 0, 32, 10));
                        TextView b3 = c9h.b(context, 14.0f, i, false, null);
                        de9.q(null, null, 2131752934, new Object[]{dm3.G(null, null, b2)}, b3);
                        b3.setGravity(17);
                        j.addView(b3, tzg.t(-1, -2, 7, 32, 0, 32, 19));
                        xod xodVar = new xod(context, krdVar);
                        int i2 = -1;
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        xodVar.setBackground(new kr2(colorDrawable, ord.X0(context, 2131231238, ord.u0(ord.V6, krdVar))));
                        qsd.x(xodVar, colorDrawable, ord.U6, krdVar, PorterDuff.Mode.SRC_IN);
                        xodVar.setFixedSize(12);
                        j.addView(xodVar, tzg.t(-1, 12, 7, 0, 0, 0, 0));
                        or5 or5Var = new or5(context, krdVar);
                        or5Var.setText(qo6.M0(2131752935, null));
                        j.addView(or5Var, tzg.t(-1, -2, 7, 0, 0, 0, 0));
                        z71 z71Var = new z71(krdVar, context, true);
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        while (i3 < h.size()) {
                            ew0 ew0Var = (ew0) h.get(i3);
                            boolean z4 = z3;
                            if (i3 < h.size() - 1) {
                                z2 = z4;
                            } else {
                                z2 = false;
                            }
                            dw0 dw0Var = new dw0(ew0Var, z2, context);
                            int i4 = ord.c6;
                            yw0 yw0Var2 = yw0Var;
                            e4a d0 = ord.d0(ord.u0(i4, krdVar), 2, i2);
                            msd M = qsd.M(i4);
                            dw0Var.setBackground(d0);
                            qsd.j(dw0Var, d0, null, M, krdVar);
                            int i5 = i2;
                            dw0Var.setOnClickListener(new wh(strArr, ew0Var, arrayList, z71Var, (byte) 5));
                            j.addView(dw0Var, tzg.o(i5, 56));
                            arrayList.add(dw0Var);
                            i3++;
                            yw0Var = yw0Var2;
                            i2 = i5;
                            z3 = z4;
                        }
                        yw0 yw0Var3 = yw0Var;
                        z71Var.i(qo6.M0(2131752937, null), false, z3);
                        if (strArr[0] != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z71Var.setEnabled(z);
                        j.addView(z71Var, tzg.t(-1, 48, 7, 8, 8, 8, 4));
                        h2.Q = j;
                        h2.G(ord.b5);
                        z71Var.setOnClickListener(new wh(zArr, yw0Var3, strArr, h2, (byte) 6));
                        h2.setOnDismissListener(new bh(zArr, yw0Var3, (byte) 6));
                        h2.show();
                    } catch (Exception e) {
                        u(ey0Var, "secure_storage_failed", y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused) {
                    u(ey0Var, "secure_storage_failed", y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }

    public final void R(String[] strArr, gy2 gy2Var) {
        for (String str : strArr) {
            if (getContext().checkSelfPermission(str) != 0) {
                this.c0 = new h57(this, gy2Var, strArr, (byte) 28);
                Activity activity = this.d0;
                if (activity != null) {
                    activity.requestPermissions(strArr, 4000);
                    return;
                }
                return;
            }
        }
        gy2Var.accept(Boolean.TRUE);
    }

    public void S(String str, boolean z) {
        boolean z2;
        boolean z3;
        cy0 cy0Var = this.a;
        if (cy0Var != null && cy0Var.canGoBack()) {
            z2 = false;
        } else {
            z2 = true;
        }
        cy0 cy0Var2 = this.a;
        if (cy0Var2 != null && cy0Var2.canGoForward()) {
            z3 = false;
        } else {
            z3 = true;
        }
        G(z2, z3);
        cy0 cy0Var3 = this.a;
        if (cy0Var3 != null) {
            cy0Var3.b = true;
        }
        if (this.R) {
            e("setPageLoaded: already loaded");
            return;
        }
        ee0 ee0Var = this.s;
        if (z && cy0Var3 != null && ee0Var != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.a, property, 1.0f), ObjectAnimator.ofFloat(ee0Var, property, 0.0f));
            animatorSet.addListener(new g0(this, (byte) 28));
            animatorSet.start();
        } else {
            if (cy0Var3 != null) {
                cy0Var3.setAlpha(1.0f);
            }
            if (ee0Var != null) {
                ee0Var.setAlpha(0.0f);
                ee0Var.setVisibility(8);
            }
        }
        this.b = str;
        e("setPageLoaded: isPageLoaded = true!");
        this.R = true;
        this.c.getClass();
    }

    public final void T(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        if (fw0Var != null && this.b0 != null) {
            try {
                JSONObject c = d6h.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        try {
                            fw0Var.n(optString, c.optString("value"));
                            u(ey0Var, str2, x(string, "req_id"));
                        } catch (RuntimeException e) {
                            u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
                        }
                    } catch (Exception unused) {
                        u(ey0Var, str3, y("req_id", string, "error", "VALUE_INVALID"));
                    }
                } catch (Exception unused2) {
                    u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }

    public final void U() {
        cy0 cy0Var = this.a;
        if (cy0Var != null && this.s0) {
            cy0Var.removeJavascriptInterface("TelegramWebviewProxy");
            if (!k6f.a("WEB_MESSAGE_LISTENER")) {
                e("Bot WebMessageListener is unsupported; native bridge disabled");
                return;
            }
            Set singleton = Collections.singleton("*");
            cy0 cy0Var2 = this.a;
            if (!cy0Var2.V) {
                h6f.a(cy0Var2, "TelegramWebviewProxyMessage", singleton, new tg0(cy0Var2, (byte) 16));
                this.a.V = true;
            }
            if (k6f.a("DOCUMENT_START_SCRIPT")) {
                cy0 cy0Var3 = this.a;
                if (cy0Var3.W == null) {
                    boolean z = h6f.a;
                    if (k6f.d.b()) {
                        cy0Var3.W = new g9a((ScriptHandlerBoundaryInterface) g11.a(ScriptHandlerBoundaryInterface.class, h6f.c(cy0Var3).a.addDocumentStartJavaScript("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};", (String[]) singleton.toArray(new String[0]))), (byte) 1);
                        return;
                    }
                    y5f.c("This method is not supported by the current version of the framework and the current WebView APK");
                }
            }
        }
    }

    public final void V(defpackage.cy0 r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy0.V(cy0, java.lang.Object):void");
    }

    public final void W(int i, df dfVar, Runnable runnable) {
        if (dfVar != null && !k(i)) {
            dfVar.setOnDismissListener(new bh(this, runnable, (byte) 7));
            this.g0 = dfVar;
            dfVar.n0 = false;
            dfVar.show();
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
        String M0 = qo6.M0(2131743328, "UnknownError");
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
                mk4.g(th, true);
                this.s.setVisibility(8);
                this.h = true;
                this.f.setVisibility(0);
                cy0 cy0Var = this.a;
                if (cy0Var != null) {
                    removeView(cy0Var);
                }
            }
        }
    }

    public final void b(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        if (fw0Var != null && this.b0 != null) {
            try {
                String string = d6h.c(str).getString("req_id");
                try {
                    fw0Var.m(new JSONObject());
                    u(ey0Var, str2, x(string, "req_id"));
                } catch (RuntimeException e) {
                    u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
    }

    public final void c() {
        if (this.b0 == null) {
            return;
        }
        or0 or0Var = this.n0;
        if (or0Var == null) {
            this.n0 = or0.b(getContext(), this.Q, this.b0.id);
        } else {
            or0Var.f();
        }
    }

    public final ey0 d() {
        cy0 cy0Var = this.a;
        long j = this.w0;
        boolean z = this.x0;
        String str = this.K0;
        ?? obj = new Object();
        obj.c = this;
        obj.d = cy0Var;
        obj.a = j;
        obj.b = z;
        obj.e = str;
        return obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h57 h57Var;
        Uri[] uriArr;
        if (i == e38.w4) {
            cy0 cy0Var = this.a;
            if (cy0Var != null) {
                cy0Var.setBackgroundColor(h(ord.X5));
            }
            if (!this.u0) {
                int i3 = ord.tj;
                int h = h(i3);
                this.t0 = h;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(h, PorterDuff.Mode.SRC_IN);
                ee0 ee0Var = this.s;
                ee0Var.setColorFilter(porterDuffColorFilter);
                j0c j0cVar = this.r;
                if (j0cVar != null) {
                    j0cVar.m = Integer.valueOf(this.t0);
                    this.r.d(1.0f, i3, this.e);
                }
                ee0Var.invalidate();
            }
            w();
            return;
        }
        if (i == e38.l5) {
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
        } else if (i == e38.m5) {
            int intValue3 = ((Integer) objArr[0]).intValue();
            String[] strArr = (String[]) objArr[1];
            int[] iArr = (int[]) objArr[2];
            if (intValue3 == 4000 && (h57Var = this.c0) != null) {
                h57Var.run();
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
                RectF rectF = an.P;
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
                if (!an.n0) {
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
        mk4.b("[webviewcontainer] #" + this.S0 + " " + str);
    }

    public final void f() {
        e("destroyWebView preserving=" + this.F0);
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            if (cy0Var.getParent() != null) {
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
            nt0 nt0Var = this.o0;
            if (nt0Var != null) {
                nt0Var.f.remove(this.O0);
                this.o0 = null;
                this.N0 = null;
            }
        }
    }

    public final void g(String str) {
        new x51(this, this.e).Q(2131624012, 36, str).j();
    }

    public BotWebViewContainer$BotWebViewProxy getBotProxy() {
        return this.v0;
    }

    public int getMinHeight() {
        if (getParent() instanceof m52) {
            m52 m52Var = (m52) getParent();
            if (m52Var.N) {
                return (int) ((m52Var.getMeasuredHeight() - m52Var.getOffsetY()) + this.D0);
            }
            return 0;
        }
        return 0;
    }

    public String getOriginHost() {
        cy0 cy0Var = this.a;
        if (cy0Var == null) {
            return null;
        }
        return i(cy0Var.getUrl());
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

    public cy0 getWebView() {
        return this.a;
    }

    public final int h(int i) {
        krd krdVar = this.e;
        if (krdVar != null) {
            return krdVar.h(i);
        }
        return ord.v0(null, i, false);
    }

    public final void j(ey0 ey0Var, fw0 fw0Var, String str, String str2, String str3) {
        Object obj;
        JSONObject jSONObject;
        if (fw0Var != null && this.b0 != null) {
            try {
                JSONObject c = d6h.c(str);
                String string = c.getString("req_id");
                try {
                    String optString = c.optString("key");
                    if (optString == null) {
                        u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                        return;
                    }
                    try {
                        Pair f = fw0Var.f(optString);
                        if (fw0Var.d && (obj = f.first) == null) {
                            Object obj2 = f.second;
                            try {
                                jSONObject = new JSONObject();
                                jSONObject.put("req_id", string);
                                jSONObject.put("value", obj);
                                jSONObject.put("can_restore", obj2);
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            u(ey0Var, str2, jSONObject);
                            return;
                        }
                        u(ey0Var, str2, y("req_id", string, "value", f.first));
                    } catch (RuntimeException e) {
                        u(ey0Var, str3, y("req_id", string, "error", e.getMessage()));
                    }
                } catch (Exception unused2) {
                    u(ey0Var, str3, y("req_id", string, "error", "KEY_INVALID"));
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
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
        if ((this.R || z2) && (z3 = this.s0) && (getParent() instanceof m52)) {
            m52 m52Var = (m52) getParent();
            if (z) {
                if (m52Var.getSwipeOffsetY() == m52Var.getTopActionBarOffsetY() + (-m52Var.getOffsetY())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.S = z4;
            }
            int max = Math.max(getMinHeight(), (int) (m52Var.getTopActionBarOffsetY() + ((m52Var.getMeasuredHeight() - m52Var.getOffsetY()) - m52Var.getSwipeOffsetY()) + this.D0));
            if (z2 || max != this.A0 || this.B0 != z || this.C0 != this.S) {
                this.A0 = max;
                this.B0 = z;
                this.C0 = this.S;
                String str = "{height:" + (max / an.p) + ",is_state_stable:" + z + ",is_expanded:" + this.S + "}";
                if (z3 && !o()) {
                    e("notifyEvent viewport_changed dropped for untrusted document");
                } else {
                    e38.f(this.Q).d(new ax0(this, qz6.n("window.Telegram.WebView.receiveEvent('viewport_changed', ", str, ");"), (byte) 0));
                }
            }
        }
    }

    public final boolean m(ey0 ey0Var) {
        boolean z;
        if (ey0Var != null) {
            String str = (String) ey0Var.e;
            if (((hy0) ey0Var.c) == this && ((cy0) ey0Var.d) == this.a && ey0Var.a == this.w0 && (z = ey0Var.b) == this.x0) {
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
        e38.e().b(this, e38.w4);
        e38.e().b(this, e38.l5);
        e38.e().b(this, e38.m5);
        setTag(2131296353, new i00(this, (byte) 2));
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e("detached");
        e38.e().n(this, e38.w4);
        e38.e().n(this, e38.l5);
        e38.e().n(this, e38.m5);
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
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
        TLRPC.UserFull c2 = kq7.w1(i).c2(j);
        String p = zfe.p(b2);
        ee0 ee0Var = this.s;
        if (p != null && p.equals("DurgerKingBot")) {
            ee0Var.setVisibility(0);
            ee0Var.setAlpha(1.0f);
            ee0Var.p(null, null, k0c.g(2131624006, Integer.valueOf(h(ord.U6))));
            setupFlickerParams(false);
            return;
        }
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(i).b.bots;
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
                tL_attachMenuBotIcon = q57.m0(tL_attachMenuBot);
            } else {
                z = false;
            }
            if (tL_attachMenuBotIcon != null) {
                ee0Var.setVisibility(0);
                ee0Var.setAlpha(1.0f);
                ee0Var.m(oz5.b(tL_attachMenuBotIcon.icon), null, null, tL_attachMenuBot);
                setupFlickerParams(z);
                return;
            }
            return;
        }
        krd krdVar = this.e;
        if (c2 != null && (botInfo = c2.bot_info) != null && (botappsettings = botInfo.app_settings) != null && botappsettings.placeholder_svg_path != null) {
            ee0Var.setVisibility(0);
            ee0Var.setAlpha(1.0f);
            j0c i4 = k0c.i(512, 512, c2.bot_info.app_settings.placeholder_svg_path);
            this.r = i4;
            if (i4 != null) {
                i4.m = Integer.valueOf(this.t0);
                this.r.d(1.0f, ord.tj, krdVar);
            }
            ee0Var.p(null, null, this.r);
            setupFlickerParams(true);
            return;
        }
        Path path = new Path();
        RectF rectF = an.P;
        rectF.set(106.66499f, 106.66499f, 240.355f, 240.355f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 106.66499f, 405.335f, 240.355f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(106.66499f, 271.645f, 240.355f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        rectF.set(271.645f, 271.645f, 405.335f, 405.335f);
        path.addRoundRect(rectF, 18.0f, 18.0f, direction);
        ee0Var.setVisibility(0);
        ee0Var.setAlpha(1.0f);
        j0c i5 = k0c.i(512, 512, path);
        this.r = i5;
        if (i5 != null) {
            i5.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ord.tj, krdVar);
        }
        ee0Var.p(null, null, this.r);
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
        e38.f(i).d(new ax0(this, str, (byte) 1));
    }

    public final void s(ey0 ey0Var) {
        if (this.b0 != null) {
            c();
            or0 or0Var = this.n0;
            if (or0Var == null) {
                return;
            }
            try {
                u(ey0Var, "biometry_info_received", or0Var.e());
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public void setBotUser(TLRPC.User user) {
        this.b0 = user;
    }

    public void setDelegate(kx0 kx0Var) {
        this.c = kx0Var;
    }

    public void setFlickerViewColor(int i) {
        int a;
        if (an.B(i) > 0.7f) {
            a = ord.a(0.0f, -0.15f, i);
        } else {
            a = ord.a(0.025f, 0.15f, i);
        }
        if (this.t0 == a) {
            return;
        }
        this.t0 = a;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
        ee0 ee0Var = this.s;
        ee0Var.setColorFilter(porterDuffColorFilter);
        j0c j0cVar = this.r;
        if (j0cVar != null) {
            j0cVar.m = Integer.valueOf(this.t0);
            this.r.d(1.0f, ord.tj, this.e);
        }
        this.u0 = true;
        ee0Var.invalidate();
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
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.setCloseListener(runnable);
        }
    }

    public void setOnVerifiedAge(nhe nheVar) {
        this.T0 = nheVar;
    }

    public void setOpener(cy0 cy0Var) {
        cy0 cy0Var2;
        this.z0 = cy0Var;
        if (!this.s0 && (cy0Var2 = this.a) != null) {
            cy0Var2.f = cy0Var;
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

    public void setWasOpenedByBot(o6f o6fVar) {
        this.J0 = o6fVar;
    }

    public void setWasOpenedByLinkIntent(boolean z) {
        this.I0 = z;
    }

    public void setWebViewProgressListener(gy2 gy2Var) {
        this.x = gy2Var;
    }

    public void setWebViewScrollListener(gy0 gy0Var) {
        this.d = gy0Var;
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            cy0Var.f(this, gy0Var);
        }
    }

    public final void u(ey0 ey0Var, String str, JSONObject jSONObject) {
        if (!m(ey0Var)) {
            e("notifyEvent " + str + " dropped after document change");
            return;
        }
        v(str, jSONObject);
    }

    @Override
    public final void updateColors() {
        ee0 ee0Var;
        int h;
        try {
            if (this.a != null && (h = h(ord.X5)) != this.G0) {
                this.G0 = h;
                this.a.setBackgroundColor(h);
            }
            if (!this.u0 && (ee0Var = this.s) != null) {
                int i = this.t0;
                int i2 = ord.tj;
                if (i != h(i2)) {
                    int h2 = h(i2);
                    this.t0 = h2;
                    ee0Var.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                    j0c j0cVar = this.r;
                    if (j0cVar != null) {
                        j0cVar.m = Integer.valueOf(this.t0);
                    }
                    ee0Var.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void v(String str, JSONObject jSONObject) {
        if (this.s0 && !o()) {
            e("notifyEvent " + str + " dropped for untrusted document");
            return;
        }
        e("notifyEvent " + str);
        e38.f(this.Q).d(new ax0(this, "window.Telegram.WebView.receiveEvent('" + str + "', " + jSONObject + ");", (byte) 0));
    }

    public final void w() {
        JSONObject jSONObject;
        JSONObject u;
        try {
            u = nz0.u(this.e, true);
        } catch (Exception e) {
            mk4.g(e, true);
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

    public void I(cy0 cy0Var) {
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
