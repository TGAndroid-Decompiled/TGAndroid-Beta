package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import java.io.ByteArrayInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.j;
public final class ev extends WebViewClient {
    public final byte a;
    public final Object b;

    public ev(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((a6d) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onLoadResource(WebView webView, String str) {
        switch (this.a) {
            case 4:
                if (!a(str)) {
                    super.onLoadResource(webView, str);
                    return;
                }
                return;
            default:
                super.onLoadResource(webView, str);
                return;
        }
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.onPageFinished(webView, str);
                lx3 lx3Var = (lx3) obj;
                ImageView imageView = lx3Var.s1;
                if (!lx3Var.t1) {
                    lx3Var.n1.setVisibility(4);
                    lx3Var.m1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                qh8 qh8Var = (qh8) obj;
                a8 a8Var = qh8Var.r;
                if (!qh8Var.y) {
                    qh8Var.n.setVisibility(4);
                    qh8Var.h.setVisibility(4);
                    a8Var.setEnabled(true);
                    a8Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 3:
            default:
                super.onPageFinished(webView, str);
                return;
            case 4:
                super.onPageFinished(webView, str);
                a6d a6dVar = (a6d) obj;
                ty2 ty2Var = a6dVar.c;
                if (ty2Var != null && ty2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    a6dVar.b.getContentView().setVisibility(0);
                    a6dVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(a6dVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(a6dVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(a6dVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(a6dVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(a6dVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(a6dVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new eyc(this, (byte) 4));
                    animatorSet.setDuration(150L);
                    animatorSet.start();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    h5d h5dVar = (h5d) this.b;
                    if (webView == h5dVar.o) {
                        h5dVar.h();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                return;
        }
    }

    @Override
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    h5d h5dVar = (h5d) this.b;
                    if (webView == h5dVar.o) {
                        h5dVar.h();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                return;
        }
    }

    @Override
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.a) {
            case 3:
                sslErrorHandler.cancel();
                h5d h5dVar = (h5d) this.b;
                if (webView == h5dVar.o) {
                    h5dVar.h();
                    return;
                }
                return;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                return;
        }
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = pf6.M0(2131752061, null);
                        pdVar.U = ol.O2(pf6.M0(2131752062, null), -1, 0, new c1(this, (byte) 22), null);
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return false;
                }
            case 1:
                lx3 lx3Var = (lx3) obj;
                try {
                    if (ol.L1(lx3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, lx3Var.H0, lx3Var.getContext());
                        pd pdVar2 = alertDialog$Builder2.a;
                        pdVar2.S = pf6.M0(2131752061, null);
                        pdVar2.U = ol.O2(pf6.M0(2131752062, null), -1, 0, new bf3(this, (byte) 27), null);
                        alertDialog$Builder2.j(pf6.M0(2131747545, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                h5d h5dVar = (h5d) obj;
                if (webView == h5dVar.o) {
                    h5dVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((qh8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.c(new bb8(this, uri, webResourceRequest, (byte) 7));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                h5d h5dVar = (h5d) this.b;
                h5dVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && h5dVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(h5dVar.d))) {
                    return null;
                }
                return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j jVar = (j) obj;
                if (!jVar.s) {
                    return false;
                }
                k11.u(jVar.y.M, str);
                return true;
            case 1:
                if (((lx3) obj).t1) {
                    k11.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((qh8) obj).y) {
                    k11.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 3:
            default:
                return super.shouldOverrideUrlLoading(webView, str);
            case 4:
                if (!a(str) && !super.shouldOverrideUrlLoading(webView, str)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 3:
                if (webResourceRequest.isForMainFrame()) {
                    h5d h5dVar = (h5d) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (h5dVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        h5dVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
