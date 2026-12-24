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
                ((lnd) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    tk4.g(e, true);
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
                n24 n24Var = (n24) obj;
                ImageView imageView = n24Var.v1;
                if (!n24Var.w1) {
                    n24Var.q1.setVisibility(4);
                    n24Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                lt8 lt8Var = (lt8) obj;
                c8 c8Var = lt8Var.r;
                if (!lt8Var.y) {
                    lt8Var.n.setVisibility(4);
                    lt8Var.h.setVisibility(4);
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
                lnd lndVar = (lnd) obj;
                u13 u13Var = lndVar.c;
                if (u13Var != null && u13Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    lndVar.b.getContentView().setVisibility(0);
                    lndVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(lndVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(lndVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(lndVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(lndVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(lndVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(lndVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new q9d(this, (byte) 13));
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
                    smd smdVar = (smd) this.b;
                    if (webView == smdVar.o) {
                        smdVar.h();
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
                    smd smdVar = (smd) this.b;
                    if (webView == smdVar.o) {
                        smdVar.h();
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
                smd smdVar = (smd) this.b;
                if (webView == smdVar.o) {
                    smdVar.h();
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
                    LaunchActivity launchActivity = LaunchActivity.O1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = xo6.M0(2131752027, null);
                        efVar.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return false;
                }
            case 1:
                n24 n24Var = (n24) obj;
                try {
                    if (cn.O1(n24Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, n24Var.K0, n24Var.getContext());
                        ef efVar2 = alertDialog$Builder2.a;
                        efVar2.V = xo6.M0(2131752027, null);
                        efVar2.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new j24(this, (byte) 0), null);
                        alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                smd smdVar = (smd) obj;
                if (webView == smdVar.o) {
                    smdVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((lt8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new r98((byte) 18, this, webResourceRequest, uri));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                smd smdVar = (smd) this.b;
                smdVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && smdVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(smdVar.d))) {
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
                m31.u(jVar.y.P, str);
                return true;
            case 1:
                if (((n24) obj).w1) {
                    m31.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((lt8) obj).y) {
                    m31.u(webView.getContext(), str);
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
                    smd smdVar = (smd) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (smdVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        smdVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
