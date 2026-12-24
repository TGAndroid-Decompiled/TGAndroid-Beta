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
public final class ew0 extends WebViewClient {
    public boolean a = true;
    public final dw0 b = new dw0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final qw0 e;

    public ew0(qw0 qw0Var, boolean z, Context context) {
        this.e = qw0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        t11 t11Var;
        boolean z2 = this.c;
        qw0 qw0Var = this.e;
        if (!z2 && ((t11Var = qw0Var.e) == null || !TextUtils.equals(t11Var.c, str))) {
            ?? tLObject = new TLObject();
            qw0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            qw0Var.e.b = System.currentTimeMillis();
            qw0Var.e.c = vw0.r(qw0Var.getUrl());
            qw0Var.e.d = icd.a(qw0Var);
            g8e.c(qw0Var.e);
        }
        qw0Var.b("doUpdateVisitedHistory " + str + " " + z);
        vw0 vw0Var = qw0Var.R;
        if (vw0Var != null) {
            vw0Var.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        vw0 vw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !ndd.a("DOCUMENT_START_SCRIPT") && (vw0Var = qw0Var.R) != null) {
            boolean z2 = vw0.R0;
            if (vw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            qw0Var.O = true;
            String z22 = bm.z2(null, 2131624361);
            boolean z3 = l21.a;
            qw0Var.c(z22.replace("$DEBUG$", "true"));
            qw0Var.c(bm.z2(null, 2131624362));
        } else {
            qw0Var.O = true;
            String z23 = bm.z2(null, 2131624360);
            boolean z4 = l21.a;
            qw0Var.c(z23.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        vw0 vw0Var;
        qw0 qw0Var = this.e;
        qw0Var.b = true;
        qw0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !ndd.a("DOCUMENT_START_SCRIPT") && (vw0Var = qw0Var.R) != null) {
            boolean z2 = vw0.R0;
            if (vw0Var.o()) {
                qw0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        vw0 vw0Var2 = qw0Var.R;
        if (vw0Var2 != null) {
            vw0Var2.S(str, true);
        } else {
            qw0Var.b("onPageFinished: no container");
        }
        if (!z) {
            qw0Var.O = true;
            String z22 = bm.z2(null, 2131624361);
            boolean z3 = l21.a;
            qw0Var.c(z22.replace("$DEBUG$", "true"));
            qw0Var.c(bm.z2(null, 2131624362));
        } else {
            qw0Var.O = true;
            String z23 = bm.z2(null, 2131624360);
            boolean z4 = l21.a;
            qw0Var.c(z23.replace("$DEBUG$", "true"));
        }
        qw0Var.e();
        vw0 vw0Var3 = qw0Var.R;
        if (vw0Var3 != null) {
            if (!qw0Var.F) {
                qw0Var.getUrl();
            }
            vw0Var3.G(!qw0Var.canGoBack(), !qw0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        qw0 qw0Var = this.e;
        qw0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (qw0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            bm.r(this.b);
            String str = null;
            qw0Var.r = null;
            qw0Var.s = false;
            qw0Var.w = false;
            qw0Var.N = false;
            qw0Var.K = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = qw0Var.getUrl();
            }
            qw0Var.n = url;
            vw0 vw0Var = qw0Var.R;
            qw0Var.L = null;
            vw0Var.F();
            vw0 vw0Var2 = qw0Var.R;
            qw0Var.P = null;
            vw0Var2.getClass();
            vw0 vw0Var3 = qw0Var.R;
            qw0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            vw0Var3.B(true, str);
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
        qw0 qw0Var = this.e;
        qw0Var.b(sb2);
        if (qw0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                bm.r(this.b);
                qw0Var.r = null;
                qw0Var.s = false;
                qw0Var.w = false;
                qw0Var.N = false;
                qw0Var.K = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = qw0Var.getUrl();
                }
                qw0Var.n = url2;
                vw0 vw0Var = qw0Var.R;
                qw0Var.L = null;
                vw0Var.F();
                vw0 vw0Var2 = qw0Var.R;
                qw0Var.P = null;
                vw0Var2.getClass();
                vw0 vw0Var3 = qw0Var.R;
                qw0Var.h = true;
                webResourceResponse.getStatusCode();
                vw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        k0c k0cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        qw0 qw0Var = this.e;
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
            qw0Var.b(sb.toString());
        } else {
            qw0Var.b("onRenderProcessGone");
        }
        try {
            if (!bm.O1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            vw0 vw0Var = qw0Var.R;
            if (vw0Var == null) {
                k0cVar = null;
            } else {
                k0cVar = vw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = wi6.M0(2131752060, null);
            deVar.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new dw0(this, (byte) 2), null);
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            zf4.g(e, true);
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
        qw0 qw0Var = this.e;
        qw0Var.b(sb2);
        if (webResourceRequest != null && vw0.n(webResourceRequest.getUrl())) {
            qw0Var.b("proxying ton");
            this.a = false;
            return vw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && qw0Var.f != null && this.a) {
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
                        if (!qw0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    qw0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    qw0Var.F = true;
                                    bm.g3(new dw0(this, (byte) 1));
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
                zf4.g(e, true);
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
        yv0 yv0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            qw0 qw0Var = this.e;
            if (startsWith) {
                if (qw0Var.f != null) {
                    yv0 yv0Var2 = qw0Var.R.c;
                    if (yv0Var2 != null) {
                        yv0Var2.j();
                    } else {
                        Runnable runnable = qw0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            qw0Var.V = null;
                        }
                    }
                }
                s11.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (s11.n(context, str, true)) {
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!qw0Var.b && !qw0Var.canGoBack()) {
                        yv0 yv0Var3 = qw0Var.R.c;
                        if (yv0Var3 != null) {
                            yv0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = qw0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            qw0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            qw0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    s11.r(qw0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (qw0Var.R != null && s11.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (pk7.u1(qw0Var.R.N).M3 != null && pk7.u1(qw0Var.R.N).M3.contains(parse.getScheme())) {
                        vw0 vw0Var = qw0Var.R;
                        if (qw0Var.f != null) {
                            yv0 yv0Var4 = vw0Var.c;
                            if (yv0Var4 != null) {
                                yv0Var4.j();
                            } else {
                                Runnable runnable3 = qw0Var.V;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    qw0Var.V = null;
                                }
                            }
                            vw0 vw0Var2 = qw0Var.f.R;
                            if (vw0Var2 != null && (yv0Var = vw0Var2.c) != null) {
                                yv0Var.b();
                            }
                        }
                        vw0Var.E(parse, null, !vw0Var.p0, false, false);
                    }
                    qw0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                qw0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        qw0 qw0Var = this.e;
        qw0Var.b("shouldInterceptRequest " + str);
        boolean z = vw0.R0;
        if (str != null && vw0.n(Uri.parse(str))) {
            qw0Var.b("proxying ton");
            return vw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
