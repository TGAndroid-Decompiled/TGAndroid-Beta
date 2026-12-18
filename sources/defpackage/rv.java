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
public final class rv extends WebViewClient {
    public final byte a;
    public final Object b;

    public rv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((wkd) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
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
                f14 f14Var = (f14) obj;
                ImageView imageView = f14Var.v1;
                if (!f14Var.w1) {
                    f14Var.q1.setVisibility(4);
                    f14Var.p1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                yr8 yr8Var = (yr8) obj;
                c8 c8Var = yr8Var.r;
                if (!yr8Var.y) {
                    yr8Var.n.setVisibility(4);
                    yr8Var.h.setVisibility(4);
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
                wkd wkdVar = (wkd) obj;
                s03 s03Var = wkdVar.c;
                if (s03Var != null && s03Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    wkdVar.b.getContentView().setVisibility(0);
                    wkdVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(wkdVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(wkdVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(wkdVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(wkdVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(wkdVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(wkdVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new n7d(this, (byte) 11));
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
                    dkd dkdVar = (dkd) this.b;
                    if (webView == dkdVar.o) {
                        dkdVar.h();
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
                    dkd dkdVar = (dkd) this.b;
                    if (webView == dkdVar.o) {
                        dkdVar.h();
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
                dkd dkdVar = (dkd) this.b;
                if (webView == dkdVar.o) {
                    dkdVar.h();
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
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = on6.M0(2131752063, null);
                        eeVar.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new b1(this, (byte) 23), null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return false;
                }
            case 1:
                f14 f14Var = (f14) obj;
                try {
                    if (cm.N1(f14Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f14Var.K0, f14Var.getContext());
                        ee eeVar2 = alertDialog$Builder2.a;
                        eeVar2.V = on6.M0(2131752063, null);
                        eeVar2.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new pi3(this, (byte) 26), null);
                        alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                dkd dkdVar = (dkd) obj;
                if (webView == dkdVar.o) {
                    dkdVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((yr8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new yf8(this, uri, webResourceRequest, false, (byte) 13));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                dkd dkdVar = (dkd) this.b;
                dkdVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && dkdVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(dkdVar.d))) {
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
                l21.u(jVar.y.P, str);
                return true;
            case 1:
                if (((f14) obj).w1) {
                    l21.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((yr8) obj).y) {
                    l21.u(webView.getContext(), str);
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
                    dkd dkdVar = (dkd) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (dkdVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        dkdVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
