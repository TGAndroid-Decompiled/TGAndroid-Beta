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
                ((w0g) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    ug4.g(e, true);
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
                hz3 hz3Var = (hz3) obj;
                ImageView imageView = hz3Var.v1;
                if (!hz3Var.w1) {
                    hz3Var.q1.setVisibility(4);
                    hz3Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                pm8 pm8Var = (pm8) obj;
                a8 a8Var = pm8Var.r;
                if (!pm8Var.y) {
                    pm8Var.n.setVisibility(4);
                    pm8Var.h.setVisibility(4);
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
                w0g w0gVar = (w0g) obj;
                ty2 ty2Var = w0gVar.c;
                if (ty2Var != null && ty2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    w0gVar.b.getContentView().setVisibility(0);
                    w0gVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(w0gVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(w0gVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(w0gVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(w0gVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(w0gVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(w0gVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new fkf(this, (byte) 16));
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
                    d0g d0gVar = (d0g) this.b;
                    if (webView == d0gVar.o) {
                        d0gVar.h();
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
                    d0g d0gVar = (d0g) this.b;
                    if (webView == d0gVar.o) {
                        d0gVar.h();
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
                d0g d0gVar = (d0g) this.b;
                if (webView == d0gVar.o) {
                    d0gVar.h();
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
                        zeVar.V = fj6.M0(2131752027, null);
                        zeVar.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new b1(this, (byte) 25), null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return false;
                }
            case 1:
                hz3 hz3Var = (hz3) obj;
                try {
                    if (nm.O1(hz3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, hz3Var.K0, hz3Var.getContext());
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = fj6.M0(2131752027, null);
                        zeVar2.X = nm.S2(fj6.M0(2131752028, null), -1, 0, new xy3(this, (byte) 1), null);
                        alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                d0g d0gVar = (d0g) obj;
                if (webView == d0gVar.o) {
                    d0gVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((pm8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new s28(this, uri, webResourceRequest, (byte) 20));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                d0g d0gVar = (d0g) this.b;
                d0gVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && d0gVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(d0gVar.d))) {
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
                f21.u(hVar.y.P, str);
                return true;
            case 1:
                if (((hz3) obj).w1) {
                    f21.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((pm8) obj).y) {
                    f21.u(webView.getContext(), str);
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
                    d0g d0gVar = (d0g) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (d0gVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        d0gVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
