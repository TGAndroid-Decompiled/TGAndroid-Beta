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
public final class ru extends WebViewClient {
    public final byte a;
    public final Object b;

    public ru(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((x4d) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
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
                rw3 rw3Var = (rw3) obj;
                ImageView imageView = rw3Var.s1;
                if (!rw3Var.t1) {
                    rw3Var.n1.setVisibility(4);
                    rw3Var.m1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                wg8 wg8Var = (wg8) obj;
                a8 a8Var = wg8Var.r;
                if (!wg8Var.y) {
                    wg8Var.n.setVisibility(4);
                    wg8Var.h.setVisibility(4);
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
                x4d x4dVar = (x4d) obj;
                ay2 ay2Var = x4dVar.c;
                if (ay2Var != null && ay2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    x4dVar.b.getContentView().setVisibility(0);
                    x4dVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(x4dVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(x4dVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(x4dVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(x4dVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(x4dVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(x4dVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new exc(this, (byte) 4));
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
                    e4d e4dVar = (e4d) this.b;
                    if (webView == e4dVar.o) {
                        e4dVar.h();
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
                    e4d e4dVar = (e4d) this.b;
                    if (webView == e4dVar.o) {
                        e4dVar.h();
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
                e4d e4dVar = (e4d) this.b;
                if (webView == e4dVar.o) {
                    e4dVar.h();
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
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = ue6.M0(2131752061, null);
                        hdVar.U = gl.O2(ue6.M0(2131752062, null), -1, 0, new c1(this, (byte) 22), null);
                        alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return false;
                }
            case 1:
                rw3 rw3Var = (rw3) obj;
                try {
                    if (gl.L1(rw3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rw3Var.H0, rw3Var.getContext());
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = ue6.M0(2131752061, null);
                        hdVar2.U = gl.O2(ue6.M0(2131752062, null), -1, 0, new ie3(this, (byte) 28), null);
                        alertDialog$Builder2.j(ue6.M0(2131747550, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                e4d e4dVar = (e4d) obj;
                if (webView == e4dVar.o) {
                    e4dVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((wg8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.c(new ma8(this, uri, webResourceRequest, (byte) 6));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                e4d e4dVar = (e4d) this.b;
                e4dVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && e4dVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(e4dVar.d))) {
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
                y01.u(jVar.y.M, str);
                return true;
            case 1:
                if (((rw3) obj).t1) {
                    y01.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((wg8) obj).y) {
                    y01.u(webView.getContext(), str);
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
                    e4d e4dVar = (e4d) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (e4dVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        e4dVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
