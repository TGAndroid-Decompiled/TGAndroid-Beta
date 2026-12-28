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
public final class bw extends WebViewClient {
    public final byte a;
    public final Object b;

    public bw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((cxf) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    tg4.g(e, true);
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
                gz3 gz3Var = (gz3) obj;
                ImageView imageView = gz3Var.v1;
                if (!gz3Var.w1) {
                    gz3Var.q1.setVisibility(4);
                    gz3Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                xk8 xk8Var = (xk8) obj;
                a8 a8Var = xk8Var.r;
                if (!xk8Var.y) {
                    xk8Var.n.setVisibility(4);
                    xk8Var.h.setVisibility(4);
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
                cxf cxfVar = (cxf) obj;
                ry2 ry2Var = cxfVar.c;
                if (ry2Var != null && ry2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    cxfVar.b.getContentView().setVisibility(0);
                    cxfVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(cxfVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(cxfVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(cxfVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(cxfVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(cxfVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(cxfVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new igf(this, (byte) 16));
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
                    iwf iwfVar = (iwf) this.b;
                    if (webView == iwfVar.o) {
                        iwfVar.h();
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
                    iwf iwfVar = (iwf) this.b;
                    if (webView == iwfVar.o) {
                        iwfVar.h();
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
                iwf iwfVar = (iwf) this.b;
                if (webView == iwfVar.o) {
                    iwfVar.h();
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
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = ki6.M0(2131752027, null);
                        zeVar.X = nm.S2(ki6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return false;
                }
            case 1:
                gz3 gz3Var = (gz3) obj;
                try {
                    if (nm.O1(gz3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, gz3Var.K0, gz3Var.getContext());
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = ki6.M0(2131752027, null);
                        zeVar2.X = nm.S2(ki6.M0(2131752028, null), -1, 0, new wy3(this, (byte) 1), null);
                        alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                iwf iwfVar = (iwf) obj;
                if (webView == iwfVar.o) {
                    iwfVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((xk8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new o28(this, uri, webResourceRequest, (byte) 17));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                iwf iwfVar = (iwf) this.b;
                iwfVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && iwfVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(iwfVar.d))) {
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
                e21.u(hVar.y.P, str);
                return true;
            case 1:
                if (((gz3) obj).w1) {
                    e21.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((xk8) obj).y) {
                    e21.u(webView.getContext(), str);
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
                    iwf iwfVar = (iwf) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (iwfVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        iwfVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
