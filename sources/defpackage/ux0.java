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
public final class ux0 extends WebViewClient {
    public boolean a = true;
    public final tx0 b = new tx0(this, (byte) 0);
    public final boolean c;
    public final Context d;
    public final gy0 e;

    public ux0(gy0 gy0Var, boolean z, Context context) {
        this.e = gy0Var;
        this.c = z;
        this.d = context;
    }

    @Override
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        l31 l31Var;
        boolean z2 = this.c;
        gy0 gy0Var = this.e;
        if (!z2 && ((l31Var = gy0Var.e) == null || !TextUtils.equals(l31Var.c, str))) {
            ?? tLObject = new TLObject();
            gy0Var.e = tLObject;
            tLObject.a = Utilities.c.nextLong();
            gy0Var.e.b = System.currentTimeMillis();
            gy0Var.e.c = ly0.r(gy0Var.getUrl());
            gy0Var.e.d = qkd.a(gy0Var);
            ohe.c(gy0Var.e);
        }
        gy0Var.b("doUpdateVisitedHistory " + str + " " + z);
        ly0 ly0Var = gy0Var.U;
        if (ly0Var != null) {
            ly0Var.G(!gy0Var.canGoBack(), !gy0Var.canGoForward());
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override
    public final void onPageCommitVisible(WebView webView, String str) {
        ly0 ly0Var;
        gy0 gy0Var = this.e;
        gy0Var.b("onPageCommitVisible " + str);
        boolean z = this.c;
        if (z && !wld.a("DOCUMENT_START_SCRIPT") && (ly0Var = gy0Var.U) != null) {
            boolean z2 = ly0.U0;
            if (ly0Var.o()) {
                gy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        if (!z) {
            gy0Var.R = true;
            String z22 = cn.z2(null, 2131624377);
            boolean z3 = e41.a;
            gy0Var.c(z22.replace("$DEBUG$", "true"));
            gy0Var.c(cn.z2(null, 2131624378));
        } else {
            gy0Var.R = true;
            String z23 = cn.z2(null, 2131624376);
            boolean z4 = e41.a;
            gy0Var.c(z23.replace("$DEBUG$", "true"));
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        ly0 ly0Var;
        gy0 gy0Var = this.e;
        gy0Var.b = true;
        gy0Var.b("onPageFinished");
        boolean z = this.c;
        if (z && !wld.a("DOCUMENT_START_SCRIPT") && (ly0Var = gy0Var.U) != null) {
            boolean z2 = ly0.U0;
            if (ly0Var.o()) {
                gy0Var.c("window.TelegramWebviewProxy={postEvent:function(eventType,eventData){window.TelegramWebviewProxyMessage.postMessage(JSON.stringify({eventType:eventType,eventData:eventData}));}};");
            }
        }
        ly0 ly0Var2 = gy0Var.U;
        if (ly0Var2 != null) {
            ly0Var2.S(str, true);
        } else {
            gy0Var.b("onPageFinished: no container");
        }
        if (!z) {
            gy0Var.R = true;
            String z22 = cn.z2(null, 2131624377);
            boolean z3 = e41.a;
            gy0Var.c(z22.replace("$DEBUG$", "true"));
            gy0Var.c(cn.z2(null, 2131624378));
        } else {
            gy0Var.R = true;
            String z23 = cn.z2(null, 2131624376);
            boolean z4 = e41.a;
            gy0Var.c(z23.replace("$DEBUG$", "true"));
        }
        gy0Var.e();
        ly0 ly0Var3 = gy0Var.U;
        if (ly0Var3 != null) {
            if (!gy0Var.I) {
                gy0Var.getUrl();
            }
            ly0Var3.G(!gy0Var.canGoBack(), !gy0Var.canGoForward());
        }
    }

    @Override
    public final void onPageStarted(android.webkit.WebView r7, java.lang.String r8, android.graphics.Bitmap r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux0.onPageStarted(android.webkit.WebView, java.lang.String, android.graphics.Bitmap):void");
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url;
        gy0 gy0Var = this.e;
        gy0Var.b("onReceivedError: " + webResourceError.getErrorCode() + " " + ((Object) webResourceError.getDescription()));
        if (gy0Var.U != null && (webResourceRequest == null || webResourceRequest.isForMainFrame())) {
            cn.r(this.b);
            String str = null;
            gy0Var.r = null;
            gy0Var.s = false;
            gy0Var.w = false;
            gy0Var.Q = false;
            gy0Var.N = false;
            if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                url = webResourceRequest.getUrl().toString();
            } else {
                url = gy0Var.getUrl();
            }
            gy0Var.n = url;
            ly0 ly0Var = gy0Var.U;
            gy0Var.O = null;
            ly0Var.F();
            ly0 ly0Var2 = gy0Var.U;
            gy0Var.S = null;
            ly0Var2.getClass();
            ly0 ly0Var3 = gy0Var.U;
            gy0Var.h = true;
            webResourceError.getErrorCode();
            if (webResourceError.getDescription() != null) {
                str = webResourceError.getDescription().toString();
            }
            ly0Var3.B(true, str);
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
        gy0 gy0Var = this.e;
        gy0Var.b(sb2);
        if (gy0Var.U != null) {
            if ((webResourceRequest == null || webResourceRequest.isForMainFrame()) && webResourceResponse != null && TextUtils.isEmpty(webResourceResponse.getMimeType())) {
                cn.r(this.b);
                gy0Var.r = null;
                gy0Var.s = false;
                gy0Var.w = false;
                gy0Var.Q = false;
                gy0Var.N = false;
                if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
                    url2 = webResourceRequest.getUrl().toString();
                } else {
                    url2 = gy0Var.getUrl();
                }
                gy0Var.n = url2;
                ly0 ly0Var = gy0Var.U;
                gy0Var.O = null;
                ly0Var.F();
                ly0 ly0Var2 = gy0Var.U;
                gy0Var.S = null;
                ly0Var2.getClass();
                ly0 ly0Var3 = gy0Var.U;
                gy0Var.h = true;
                webResourceResponse.getStatusCode();
                ly0Var3.B(true, webResourceResponse.getReasonPhrase());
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
        z6c z6cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        gy0 gy0Var = this.e;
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
            gy0Var.b(sb.toString());
        } else {
            gy0Var.b("onRenderProcessGone");
        }
        try {
            if (!cn.O1(gy0Var.getContext())) {
                return true;
            }
            Context context = gy0Var.getContext();
            ly0 ly0Var = gy0Var.U;
            if (ly0Var == null) {
                z6cVar = null;
            } else {
                z6cVar = ly0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            ef efVar = alertDialog$Builder.a;
            efVar.V = uo6.M0(2131752027, null);
            efVar.X = cn.R2(uo6.M0(2131752028, null), -1, 0, new tx0(this, (byte) 2), null);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            efVar.setOnDismissListener(new n1(this, (byte) 7));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            rk4.g(e, true);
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
        gy0 gy0Var = this.e;
        gy0Var.b(sb2);
        if (webResourceRequest != null && ly0.n(webResourceRequest.getUrl())) {
            gy0Var.b("proxying ton");
            this.a = false;
            return ly0.K(webResourceRequest.getMethod(), webResourceRequest.getUrl().toString(), webResourceRequest.getRequestHeaders());
        }
        if (!this.c && gy0Var.f != null && this.a) {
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
                        if (!gy0Var.I && ("cross-origin-resource-policy".equals(key.toLowerCase()) || "cross-origin-embedder-policy".equals(key.toLowerCase()))) {
                            Iterator<String> it = entry2.getValue().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (next != null && !"unsafe-none".equals(next.toLowerCase()) && !"same-site".equals(next.toLowerCase())) {
                                    gy0Var.b("<!> dangerous header CORS policy: " + key + ": " + next + " from " + webResourceRequest.getMethod() + " " + webResourceRequest.getUrl());
                                    gy0Var.I = true;
                                    cn.g3(new tx0(this, (byte) 1));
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
                rk4.g(e, true);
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
        ox0 ox0Var;
        if (str != null && !str.trim().startsWith("sms:")) {
            boolean startsWith = str.trim().startsWith("tel:");
            Context context = this.d;
            gy0 gy0Var = this.e;
            if (startsWith) {
                if (gy0Var.f != null) {
                    ox0 ox0Var2 = gy0Var.U.c;
                    if (ox0Var2 != null) {
                        ox0Var2.j();
                    } else {
                        Runnable runnable = gy0Var.b0;
                        if (runnable != null) {
                            runnable.run();
                            gy0Var.b0 = null;
                        }
                    }
                }
                k31.u(context, str);
                return true;
            }
            Uri parse = Uri.parse(str);
            boolean z = this.c;
            if (!z) {
                if (k31.n(context, str, true)) {
                    gy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (openInExternalBrowser)");
                    if (!gy0Var.b && !gy0Var.canGoBack()) {
                        ox0 ox0Var3 = gy0Var.U.c;
                        if (ox0Var3 != null) {
                            ox0Var3.j();
                            return true;
                        }
                        Runnable runnable2 = gy0Var.b0;
                        if (runnable2 != null) {
                            runnable2.run();
                            gy0Var.b0 = null;
                        }
                    }
                    return true;
                }
                if (str.startsWith("intent://") || (parse != null && parse.getScheme() != null && parse.getScheme().equalsIgnoreCase("intent"))) {
                    try {
                        String stringExtra = Intent.parseUri(parse.toString(), 1).getStringExtra("browser_fallback_url");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            gy0Var.loadUrl(stringExtra);
                            return true;
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                if (parse != null && parse.getScheme() != null && !"https".equals(parse.getScheme()) && !"http".equals(parse.getScheme()) && !"tonsite".equals(parse.getScheme())) {
                    gy0Var.b("shouldOverrideUrlLoading(" + str + ") = true (browser open)");
                    k31.r(gy0Var.getContext(), parse, true, true);
                    return true;
                }
            }
            if (gy0Var.U != null && k31.g(parse, false, null)) {
                if (z || !"1".equals(parse.getQueryParameter("embed")) || !"t.me".equals(parse.getAuthority())) {
                    if (cq7.w1(gy0Var.U.Q).P3 != null && cq7.w1(gy0Var.U.Q).P3.contains(parse.getScheme())) {
                        ly0 ly0Var = gy0Var.U;
                        if (gy0Var.f != null) {
                            ox0 ox0Var4 = ly0Var.c;
                            if (ox0Var4 != null) {
                                ox0Var4.j();
                            } else {
                                Runnable runnable3 = gy0Var.b0;
                                if (runnable3 != null) {
                                    runnable3.run();
                                    gy0Var.b0 = null;
                                }
                            }
                            ly0 ly0Var2 = gy0Var.f.U;
                            if (ly0Var2 != null && (ox0Var = ly0Var2.c) != null) {
                                ox0Var.b();
                            }
                        }
                        ly0Var.E(parse, null, !ly0Var.s0, false, false);
                    }
                    gy0Var.b("shouldOverrideUrlLoading(" + str + ") = true");
                    return true;
                }
            } else {
                if (parse != null) {
                    parse.toString();
                }
                gy0Var.b("shouldOverrideUrlLoading(" + str + ") = false");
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
        gy0 gy0Var = this.e;
        gy0Var.b("shouldInterceptRequest " + str);
        boolean z = ly0.U0;
        if (str != null && ly0.n(Uri.parse(str))) {
            gy0Var.b("proxying ton");
            return ly0.K("GET", str, null);
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
