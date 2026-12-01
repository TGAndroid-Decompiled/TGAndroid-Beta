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
public final class mv0 extends WebViewClient {
    public boolean a = true;
    public final lv0 b = new lv0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final yv0 e;

    public mv0(yv0 yv0Var, boolean z, Context context) {
        this.e = yv0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        z01 z01Var;
        boolean z2 = this.c;
        yv0 yv0Var = this.e;
        if (!z2 && ((z01Var = yv0Var.e) == null || !TextUtils.equals(z01Var.c, str))) {
            ?? tLObject = new TLObject();
            yv0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            yv0Var.e.b = System.currentTimeMillis();
            yv0Var.e.c = cw0.r(yv0Var.getUrl());
            yv0Var.e.d = o3d.a(yv0Var);
            xzd.c(yv0Var.e);
        }
        yv0Var.b("doUpdateVisitedHistory " + str + " " + z);
        cw0 cw0Var = yv0Var.R;
        if (cw0Var != null) {
            cw0Var.G(!yv0Var.canGoBack(), !yv0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        cw0 cw0Var;
        yv0 yv0Var = this.e;
        yv0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !t4d.a("DOCUMENT_START_SCRIPT") && (cw0Var = yv0Var.R) != null) {
            boolean z2 = cw0.R0;
            if (cw0Var.o()) {
                yv0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            yv0Var.O = true;
            String w2 = gl.w2(null, 2131624361);
            boolean z3 = r11.a;
            yv0Var.c(w2.replace("$DEBUG$", "true"));
            yv0Var.c(gl.w2(null, 2131624362));
        } else {
            yv0Var.O = true;
            String w22 = gl.w2(null, 2131624360);
            boolean z4 = r11.a;
            yv0Var.c(w22.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        cw0 cw0Var;
        yv0 yv0Var = this.e;
        yv0Var.b = true;
        yv0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !t4d.a("DOCUMENT_START_SCRIPT") && (cw0Var = yv0Var.R) != null) {
            boolean z2 = cw0.R0;
            if (cw0Var.o()) {
                yv0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        cw0 cw0Var2 = yv0Var.R;
        if (cw0Var2 != null) {
            cw0Var2.S(str, true);
        } else {
            yv0Var.b("onPageFinished: no container");
        }
        if (!z) {
            yv0Var.O = true;
            String w2 = gl.w2(null, 2131624361);
            boolean z3 = r11.a;
            yv0Var.c(w2.replace("$DEBUG$", "true"));
            yv0Var.c(gl.w2(null, 2131624362));
        } else {
            yv0Var.O = true;
            String w22 = gl.w2(null, 2131624360);
            boolean z4 = r11.a;
            yv0Var.c(w22.replace("$DEBUG$", "true"));
        }
        yv0Var.e();
        cw0 cw0Var3 = yv0Var.R;
        if (cw0Var3 != null) {
            if (!yv0Var.F) {
                yv0Var.getUrl();
            }
            cw0Var3.G(!yv0Var.canGoBack(), !yv0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        yv0 yv0Var = this.e;
        yv0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (yv0Var.R != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            gl.r(this.b);
            String str = null;
            yv0Var.r = null;
            yv0Var.s = false;
            yv0Var.w = false;
            yv0Var.N = false;
            yv0Var.K = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = yv0Var.getUrl();
            }
            yv0Var.n = url;
            cw0 cw0Var = yv0Var.R;
            yv0Var.L = null;
            cw0Var.F();
            cw0 cw0Var2 = yv0Var.R;
            yv0Var.P = null;
            cw0Var2.getClass();
            cw0 cw0Var3 = yv0Var.R;
            yv0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            cw0Var3.B(true, str);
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
        yv0 yv0Var = this.e;
        yv0Var.b(sb2);
        if (yv0Var.R != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                gl.r(this.b);
                yv0Var.r = null;
                yv0Var.s = false;
                yv0Var.w = false;
                yv0Var.N = false;
                yv0Var.K = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = yv0Var.getUrl();
                }
                yv0Var.n = url2;
                cw0 cw0Var = yv0Var.R;
                yv0Var.L = null;
                cw0Var.F();
                cw0 cw0Var2 = yv0Var.R;
                yv0Var.P = null;
                cw0Var2.getClass();
                cw0 cw0Var3 = yv0Var.R;
                yv0Var.h = true;
                webResourceResponse.getStatusCode();
                cw0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        ysb ysbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        yv0 yv0Var = this.e;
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
            yv0Var.b(sb.toString());
        } else {
            yv0Var.b("onRenderProcessGone");
        }
        try {
            if (!gl.L1(yv0Var.getContext())) {
                return true;
            }
            Context context = yv0Var.getContext();
            cw0 cw0Var = yv0Var.R;
            if (cw0Var == null) {
                ysbVar = null;
            } else {
                ysbVar = cw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = ve6.M0(2131752061, null);
            hdVar.U = gl.O2(ve6.M0(2131752062, null), -1, 0, new lv0(this, (byte) 2), null);
            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
            hdVar.setOnDismissListener(new o1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ae4.g(e, true);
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
        yv0 yv0Var = this.e;
        yv0Var.b(sb2);
        if (webResourceRequest != null && cw0.n(webResourceRequest.getUrl())) {
            yv0Var.b("proxying ton");
            this.a = false;
            return cw0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && yv0Var.f != null && this.a) {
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
                        if (!yv0Var.F && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    yv0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    yv0Var.F = true;
                                    gl.d3(new lv0(this, (byte) 1));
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
                ae4.g(e, true);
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
        gv0 gv0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            yv0 yv0Var = this.e;
            if (startsWith) {
                if (yv0Var.f != null) {
                    gv0 gv0Var2 = yv0Var.R.c;
                    if (gv0Var2 != null) {
                        gv0Var2.j();
                    } else {
                        Runnable runnable = yv0Var.V;
                        if (runnable != null) {
                            runnable.run();
                            yv0Var.V = null;
                        }
                    }
                }
                y01.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (y01.n(context, str, true)) {
                    yv0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!yv0Var.b && !yv0Var.canGoBack()) {
                        gv0 gv0Var3 = yv0Var.R.c;
                        if (gv0Var3 != null) {
                            gv0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = yv0Var.V;
                        if (runnable2 != null) {
                            runnable2.run();
                            yv0Var.V = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            yv0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    yv0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    y01.r(yv0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (yv0Var.R != null && y01.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (fg7.s1(yv0Var.R.N).K3 != null && fg7.s1(yv0Var.R.N).K3.contains(parse.getScheme())) {
                        cw0 cw0Var = yv0Var.R;
                        if (yv0Var.f != null) {
                            gv0 gv0Var4 = cw0Var.c;
                            if (gv0Var4 != null) {
                                gv0Var4.j();
                            } else {
                                Runnable runnable3 = yv0Var.V;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    yv0Var.V = null;
                                }
                            }
                            cw0 cw0Var2 = yv0Var.f.R;
                            if (cw0Var2 != null && (gv0Var = cw0Var2.c) != null) {
                                gv0Var.b();
                            }
                        }
                        cw0Var.E(parse, null, !cw0Var.p0, false, false);
                    }
                    yv0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                yv0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        yv0 yv0Var = this.e;
        yv0Var.b("shouldInterceptRequest " + str);
        boolean z = cw0.R0;
        if (str != null && cw0.n(Uri.parse(str))) {
            yv0Var.b("proxying ton");
            return cw0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
