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
import org.telegram.ui.h;
public final class aw extends WebViewClient {
    public final byte a;
    public final Object b;

    public aw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((o8g) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    qe4.g(e, true);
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
                px3 px3Var = (px3) obj;
                ImageView imageView = px3Var.v1;
                if (!px3Var.w1) {
                    px3Var.q1.setVisibility(4);
                    px3Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                uh8 uh8Var = (uh8) obj;
                c8 c8Var = uh8Var.r;
                if (!uh8Var.y) {
                    uh8Var.n.setVisibility(4);
                    uh8Var.h.setVisibility(4);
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
                o8g o8gVar = (o8g) obj;
                ex2 ex2Var = o8gVar.c;
                if (ex2Var != null && ex2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    o8gVar.b.getContentView().setVisibility(0);
                    o8gVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(o8gVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(o8gVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(o8gVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(o8gVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(o8gVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(o8gVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new jsf(this, (byte) 16));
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
                    v7g v7gVar = (v7g) this.b;
                    if (webView == v7gVar.o) {
                        v7gVar.h();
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
                    v7g v7gVar = (v7g) this.b;
                    if (webView == v7gVar.o) {
                        v7gVar.h();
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
                v7g v7gVar = (v7g) this.b;
                if (webView == v7gVar.o) {
                    v7gVar.h();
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
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((h) obj).getContext());
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = rf6.M0(2131752027, null);
                        bfVar.X = pm.S2(rf6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return false;
                }
            case 1:
                px3 px3Var = (px3) obj;
                try {
                    if (pm.O1(px3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, px3Var.K0, px3Var.getContext());
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = rf6.M0(2131752027, null);
                        bfVar2.X = pm.S2(rf6.M0(2131752028, null), -1, 0, new qb3(this, (byte) 28), null);
                        alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                v7g v7gVar = (v7g) obj;
                if (webView == v7gVar.o) {
                    v7gVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((uh8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new ky7(this, uri, webResourceRequest, (byte) 20));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                v7g v7gVar = (v7g) this.b;
                v7gVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && v7gVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(v7gVar.d))) {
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
                h hVar = (h) obj;
                if (!hVar.s) {
                    return false;
                }
                j4h.u(hVar.y.P, str);
                return true;
            case 1:
                if (((px3) obj).w1) {
                    j4h.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((uh8) obj).y) {
                    j4h.u(webView.getContext(), str);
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
                    v7g v7gVar = (v7g) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (v7gVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        v7gVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
