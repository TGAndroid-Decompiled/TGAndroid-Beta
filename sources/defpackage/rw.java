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
public final class rw extends WebViewClient {
    public final byte a;
    public final Object b;

    public rw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((dmd) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    rk4.g(e, true);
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
                l24 l24Var = (l24) obj;
                ImageView imageView = l24Var.v1;
                if (!l24Var.w1) {
                    l24Var.q1.setVisibility(4);
                    l24Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                ls8 ls8Var = (ls8) obj;
                c8 c8Var = ls8Var.r;
                if (!ls8Var.y) {
                    ls8Var.n.setVisibility(4);
                    ls8Var.h.setVisibility(4);
                    c8Var.setEnabled(true);
                    c8Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 3:
            default:
                super.onPageFinished(webView, str);
                return;
            case 4:
                super.onPageFinished(webView, str);
                dmd dmdVar = (dmd) obj;
                s13 s13Var = dmdVar.c;
                if (s13Var != null && s13Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    dmdVar.b.getContentView().setVisibility(0);
                    dmdVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(dmdVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(dmdVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(dmdVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(dmdVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(dmdVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(dmdVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new e8d(this, (byte) 13));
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
                    kld kldVar = (kld) this.b;
                    if (webView == kldVar.o) {
                        kldVar.h();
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
                    kld kldVar = (kld) this.b;
                    if (webView == kldVar.o) {
                        kldVar.h();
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
                kld kldVar = (kld) this.b;
                if (webView == kldVar.o) {
                    kldVar.h();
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
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = uo6.M0(2131752027, null);
                        efVar.X = cn.R2(uo6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return false;
                }
            case 1:
                l24 l24Var = (l24) obj;
                try {
                    if (cn.O1(l24Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, l24Var.K0, l24Var.getContext());
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = uo6.M0(2131752027, null);
                        efVar2.X = cn.R2(uo6.M0(2131752028, null), -1, 0, new b24(this, (byte) 1), null);
                        alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                kld kldVar = (kld) obj;
                if (webView == kldVar.o) {
                    kldVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((ls8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new m98(this, uri, webResourceRequest, (byte) 17));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                kld kldVar = (kld) this.b;
                kldVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && kldVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(kldVar.d))) {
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
                k31.u(jVar.y.P, str);
                return true;
            case 1:
                if (((l24) obj).w1) {
                    k31.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((ls8) obj).y) {
                    k31.u(webView.getContext(), str);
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
                    kld kldVar = (kld) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (kldVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        kldVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
