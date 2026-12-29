package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rw0 extends WebViewClient {
    public boolean a = true;
    public final qw0 b = new qw0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final dx0 e;

    public rw0(dx0 dx0Var, boolean z, Context context) {
        this.e = dx0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        g21 g21Var;
        boolean z2 = this.c;
        dx0 dx0Var = this.e;
        if (!z2 && ((g21Var = dx0Var.e) == null || !TextUtils.equals(g21Var.c, str))) {
            ?? tLObject = new TLObject();
            dx0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            dx0Var.e.b = System.currentTimeMillis();
            dx0Var.e.c = hx0.r(dx0Var.getUrl());
            dx0Var.e.d = kzf.a(dx0Var);
            kwg.c(dx0Var.e);
        }
        dx0Var.b("doUpdateVisitedHistory " + str + " " + z);
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null) {
            hx0Var.G(!dx0Var.canGoBack(), !dx0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        hx0 hx0Var;
        dx0 dx0Var = this.e;
        dx0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !p0g.a("DOCUMENT_START_SCRIPT") && (hx0Var = dx0Var.U) != null) {
            boolean z2 = hx0.U0;
            if (hx0Var.o()) {
                dx0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            dx0Var.R = true;
            String z22 = nm.z2(null, 2131624377);
            boolean z3 = z21.a;
            dx0Var.c(z22.replace("$DEBUG$", "true"));
            dx0Var.c(nm.z2(null, 2131624378));
        } else {
            dx0Var.R = true;
            String z23 = nm.z2(null, 2131624376);
            boolean z4 = z21.a;
            dx0Var.c(z23.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        hx0 hx0Var;
        dx0 dx0Var = this.e;
        dx0Var.b = true;
        dx0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !p0g.a("DOCUMENT_START_SCRIPT") && (hx0Var = dx0Var.U) != null) {
            boolean z2 = hx0.U0;
            if (hx0Var.o()) {
                dx0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        hx0 hx0Var2 = dx0Var.U;
        if (hx0Var2 != null) {
            hx0Var2.S(str, true);
        } else {
            dx0Var.b("onPageFinished: no container");
        }
        if (!z) {
            dx0Var.R = true;
            String z22 = nm.z2(null, 2131624377);
            boolean z3 = z21.a;
            dx0Var.c(z22.replace("$DEBUG$", "true"));
            dx0Var.c(nm.z2(null, 2131624378));
        } else {
            dx0Var.R = true;
            String z23 = nm.z2(null, 2131624376);
            boolean z4 = z21.a;
            dx0Var.c(z23.replace("$DEBUG$", "true"));
        }
        dx0Var.e();
        hx0 hx0Var3 = dx0Var.U;
        if (hx0Var3 != null) {
            if (!dx0Var.I) {
                dx0Var.getUrl();
            }
            hx0Var3.G(!dx0Var.canGoBack(), !dx0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        dx0 dx0Var = this.e;
        dx0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (dx0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            nm.r(this.b);
            String str = null;
            dx0Var.r = null;
            dx0Var.s = false;
            dx0Var.w = false;
            dx0Var.Q = false;
            dx0Var.N = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = dx0Var.getUrl();
            }
            dx0Var.n = url;
            hx0 hx0Var = dx0Var.U;
            dx0Var.O = null;
            hx0Var.F();
            hx0 hx0Var2 = dx0Var.U;
            dx0Var.S = null;
            hx0Var2.getClass();
            hx0 hx0Var3 = dx0Var.U;
            dx0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            hx0Var3.B(true, str);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Integer valueOf;
        Uri url;
        String url2;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        StringBuilder sb = new StringBuilder("onReceivedHttpError: statusCode=");
        if (webResourceResponse == null) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(webResourceResponse.getStatusCode());
        }
        sb.append(valueOf);
        sb.append(" request=");
        if (webResourceRequest == null) {
            url = null;
        } else {
            url = webResourceRequest.getUrl();
        }
        sb.append(url);
        String sb2 = sb.toString();
        dx0 dx0Var = this.e;
        dx0Var.b(sb2);
        if (dx0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                nm.r(this.b);
                dx0Var.r = null;
                dx0Var.s = false;
                dx0Var.w = false;
                dx0Var.Q = false;
                dx0Var.N = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = dx0Var.getUrl();
                }
                dx0Var.n = url2;
                hx0 hx0Var = dx0Var.U;
                dx0Var.O = null;
                hx0Var.F();
                hx0 hx0Var2 = dx0Var.U;
                dx0Var.S = null;
                hx0Var2.getClass();
                hx0 hx0Var3 = dx0Var.U;
                dx0Var.h = true;
                webResourceResponse.getStatusCode();
                hx0Var3.B(true, webResourceResponse.getReasonPhrase());
            }
        }
    }

    @Override
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url;
        StringBuilder sb = new StringBuilder("onReceivedSslError: error=");
        sb.append(sslError);
        sb.append(" url=");
        if (sslError == null) {
            url = null;
        } else {
            url = sslError.getUrl();
        }
        sb.append(url);
        this.e.b(sb.toString());
        sslErrorHandler.cancel();
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ule uleVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        dx0 dx0Var = this.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("onRenderProcessGone priority=");
            if (renderProcessGoneDetail == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit());
            }
            sb.append(valueOf);
            sb.append(" didCrash=");
            if (renderProcessGoneDetail == null) {
                valueOf2 = null;
            } else {
                valueOf2 = Boolean.valueOf(renderProcessGoneDetail.didCrash());
            }
            sb.append(valueOf2);
            dx0Var.b(sb.toString());
        } else {
            dx0Var.b("onRenderProcessGone");
        }
        try {
            if (!nm.O1(dx0Var.getContext())) {
                return true;
            }
            Context context = dx0Var.getContext();
            hx0 hx0Var = dx0Var.U;
            if (hx0Var == null) {
                uleVar = null;
            } else {
                uleVar = hx0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = fj6.M0(2131752027, null);
            zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new qw0(this, (byte) 2), null);
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            zeVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ug4.g(e, true);
            return false;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        HttpURLConnection httpURLConnection;
        StringBuilder sb = new StringBuilder("shouldInterceptRequest ");
        HttpURLConnection httpURLConnection2 = null;
        if (webResourceRequest == null) {
            url = null;
        } else {
            url = webResourceRequest.getUrl();
        }
        sb.append(url);
        String sb2 = sb.toString();
        dx0 dx0Var = this.e;
        dx0Var.b(sb2);
        if (webResourceRequest != null && hx0.n(webResourceRequest.getUrl())) {
            dx0Var.b("proxying ton");
            this.a = false;
            return hx0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && dx0Var.f != null && this.a) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(webResourceRequest.getUrl().toString()).openConnection();
            } catch (Exception e) {
                e = e;
            }
            try {
                httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
                if (webResourceRequest.getRequestHeaders() != null) {
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, List<String>> entry2 : httpURLConnection.getHeaderFields().entrySet()) {
                    String key = entry2.getKey();
                    if (key != null) {
                        hashMap.put(key, TextUtils.join(", ", entry2.getValue()));
                        if (!dx0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    dx0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    dx0Var.I = true;
                                    nm.h3(new qw0(this, (byte) 1));
                                    break;
                                }
                            }
                        }
                    }
                }
                String contentType = httpURLConnection.getContentType();
                String contentEncoding = httpURLConnection.getContentEncoding();
                if (contentType.indexOf("; ") >= 0) {
                    String[] split = contentType.split("; ");
                    if (!TextUtils.isEmpty(split[0])) {
                        contentType = split[0];
                    }
                    for (int i = 1; i < split.length; i++) {
                        if (split[i].startsWith("charset=")) {
                            contentEncoding = split[i].substring(8);
                        }
                    }
                }
                this.a = false;
                return new WebResourceResponse(contentType, contentEncoding, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage(), hashMap, httpURLConnection.getInputStream());
            } catch (Exception e2) {
                e = e2;
                httpURLConnection2 = httpURLConnection;
                ug4.g(e, true);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                this.a = false;
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
        this.a = false;
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        lw0 lw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            dx0 dx0Var = this.e;
            if (startsWith) {
                if (dx0Var.f != null) {
                    lw0 lw0Var2 = dx0Var.U.c;
                    if (lw0Var2 != null) {
                        lw0Var2.H();
                    } else {
                        Runnable runnable = dx0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            dx0Var.b0 = null;
                        }
                    }
                }
                f21.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (f21.n(context, str, true)) {
                    dx0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!dx0Var.b && !dx0Var.canGoBack()) {
                        lw0 lw0Var3 = dx0Var.U.c;
                        if (lw0Var3 != null) {
                            lw0Var3.H();
                            return true;
                        }
                        Runnable runnable2 = dx0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            dx0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            dx0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    dx0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    f21.r(dx0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (dx0Var.U != null && f21.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (mk7.w1(dx0Var.U.Q).P3 != null && mk7.w1(dx0Var.U.Q).P3.contains(parse.getScheme())) {
                        hx0 hx0Var = dx0Var.U;
                        if (dx0Var.f != null) {
                            lw0 lw0Var4 = hx0Var.c;
                            if (lw0Var4 != null) {
                                lw0Var4.H();
                            } else {
                                Runnable runnable3 = dx0Var.b0;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    dx0Var.b0 = null;
                                }
                            }
                            hx0 hx0Var2 = dx0Var.f.U;
                            if (hx0Var2 != null && (lw0Var = hx0Var2.c) != null) {
                                lw0Var.j();
                            }
                        }
                        hx0Var.E(parse, null, !hx0Var.s0, false, false);
                    }
                    dx0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                dx0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
                return false;
            }
        }
        return false;
    }

    @Override
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.e.b("onReceivedError: " + i + " " + str + " url=" + str2);
        super.onReceivedError(webView, i, str, str2);
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        dx0 dx0Var = this.e;
        dx0Var.b("shouldInterceptRequest " + str);
        boolean z = hx0.U0;
        if (str != null && hx0.n(Uri.parse(str))) {
            dx0Var.b("proxying ton");
            return hx0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
