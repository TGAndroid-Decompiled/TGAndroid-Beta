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
public final class iw0 extends WebViewClient {
    public boolean a = true;
    public final hw0 b = new hw0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final uw0 e;

    public iw0(uw0 uw0Var, boolean z, Context context) {
        this.e = uw0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        w11 w11Var;
        boolean z2 = this.c;
        uw0 uw0Var = this.e;
        if (!z2 && ((w11Var = uw0Var.e) == null || !TextUtils.equals(w11Var.c, str))) {
            ?? tLObject = new TLObject();
            uw0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            uw0Var.e.b = System.currentTimeMillis();
            uw0Var.e.c = zw0.r(uw0Var.getUrl());
            uw0Var.e.d = v6d.a(uw0Var);
            e3e.c(uw0Var.e);
        }
        uw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null) {
            zw0Var.G(!uw0Var.canGoBack(), !uw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        zw0 zw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !a8d.a("DOCUMENT_START_SCRIPT") && (zw0Var = uw0Var.R) != null) {
            boolean z2 = zw0.R0;
            if (zw0Var.o()) {
                uw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            uw0Var.O = true;
            String y2 = am.y2(null, 2131624360);
            boolean z3 = o21.a;
            uw0Var.c(y2.replace("$DEBUG$", "true"));
            uw0Var.c(am.y2(null, 2131624361));
        } else {
            uw0Var.O = true;
            String y22 = am.y2(null, 2131624359);
            boolean z4 = o21.a;
            uw0Var.c(y22.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        zw0 zw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b = true;
        uw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !a8d.a("DOCUMENT_START_SCRIPT") && (zw0Var = uw0Var.R) != null) {
            boolean z2 = zw0.R0;
            if (zw0Var.o()) {
                uw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        zw0 zw0Var2 = uw0Var.R;
        if (zw0Var2 != null) {
            zw0Var2.S(str, true);
        } else {
            uw0Var.b("onPageFinished: no container");
        }
        if (!z) {
            uw0Var.O = true;
            String y2 = am.y2(null, 2131624360);
            boolean z3 = o21.a;
            uw0Var.c(y2.replace("$DEBUG$", "true"));
            uw0Var.c(am.y2(null, 2131624361));
        } else {
            uw0Var.O = true;
            String y22 = am.y2(null, 2131624359);
            boolean z4 = o21.a;
            uw0Var.c(y22.replace("$DEBUG$", "true"));
        }
        uw0Var.e();
        zw0 zw0Var3 = uw0Var.R;
        if (zw0Var3 != null) {
            if (!uw0Var.F) {
                uw0Var.getUrl();
            }
            zw0Var3.G(!uw0Var.canGoBack(), !uw0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        uw0 uw0Var = this.e;
        uw0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (uw0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            am.r(this.b);
            String str = null;
            uw0Var.r = null;
            uw0Var.s = false;
            uw0Var.w = false;
            uw0Var.N = false;
            uw0Var.K = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = uw0Var.getUrl();
            }
            uw0Var.n = url;
            zw0 zw0Var = uw0Var.R;
            uw0Var.L = null;
            zw0Var.F();
            zw0 zw0Var2 = uw0Var.R;
            uw0Var.P = null;
            zw0Var2.getClass();
            zw0 zw0Var3 = uw0Var.R;
            uw0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            zw0Var3.B(true, str);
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
        uw0 uw0Var = this.e;
        uw0Var.b(sb2);
        if (uw0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                am.r(this.b);
                uw0Var.r = null;
                uw0Var.s = false;
                uw0Var.w = false;
                uw0Var.N = false;
                uw0Var.K = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = uw0Var.getUrl();
                }
                uw0Var.n = url2;
                zw0 zw0Var = uw0Var.R;
                uw0Var.L = null;
                zw0Var.F();
                zw0 zw0Var2 = uw0Var.R;
                uw0Var.P = null;
                zw0Var2.getClass();
                zw0 zw0Var3 = uw0Var.R;
                uw0Var.h = true;
                webResourceResponse.getStatusCode();
                zw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        ewb ewbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        uw0 uw0Var = this.e;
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
            uw0Var.b(sb.toString());
        } else {
            uw0Var.b("onRenderProcessGone");
        }
        try {
            if (!am.N1(uw0Var.getContext())) {
                return true;
            }
            Context context = uw0Var.getContext();
            zw0 zw0Var = uw0Var.R;
            if (zw0Var == null) {
                ewbVar = null;
            } else {
                ewbVar = zw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = jh6.M0(2131752063, null);
            ceVar.U = am.Q2(jh6.M0(2131752064, null), -1, 0, new hw0(this, (byte) 2), null);
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            ceVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            lf4.g(e, true);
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
        uw0 uw0Var = this.e;
        uw0Var.b(sb2);
        if (webResourceRequest != null && zw0.n(webResourceRequest.getUrl())) {
            uw0Var.b("proxying ton");
            this.a = false;
            return zw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && uw0Var.f != null && this.a) {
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
                        if (!uw0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    uw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    uw0Var.F = true;
                                    am.f3(new hw0(this, (byte) 1));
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
                lf4.g(e, true);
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
        cw0 cw0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            uw0 uw0Var = this.e;
            if (startsWith) {
                if (uw0Var.f != null) {
                    cw0 cw0Var2 = uw0Var.R.c;
                    if (cw0Var2 != null) {
                        cw0Var2.j();
                    } else {
                        Runnable runnable = uw0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            uw0Var.V = null;
                        }
                    }
                }
                v11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (v11.n(context, str, true)) {
                    uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!uw0Var.b && !uw0Var.canGoBack()) {
                        cw0 cw0Var3 = uw0Var.R.c;
                        if (cw0Var3 != null) {
                            cw0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = uw0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            uw0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            uw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    v11.r(uw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (uw0Var.R != null && v11.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (li7.s1(uw0Var.R.N).M3 != null && li7.s1(uw0Var.R.N).M3.contains(parse.getScheme())) {
                        zw0 zw0Var = uw0Var.R;
                        if (uw0Var.f != null) {
                            cw0 cw0Var4 = zw0Var.c;
                            if (cw0Var4 != null) {
                                cw0Var4.j();
                            } else {
                                Runnable runnable3 = uw0Var.V;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    uw0Var.V = null;
                                }
                            }
                            zw0 zw0Var2 = uw0Var.f.R;
                            if (zw0Var2 != null && (cw0Var = zw0Var2.c) != null) {
                                cw0Var.b();
                            }
                        }
                        zw0Var.E(parse, null, !zw0Var.p0, false, false);
                    }
                    uw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                uw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        uw0 uw0Var = this.e;
        uw0Var.b("shouldInterceptRequest " + str);
        boolean z = zw0.R0;
        if (str != null && zw0.n(Uri.parse(str))) {
            uw0Var.b("proxying ton");
            return zw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
