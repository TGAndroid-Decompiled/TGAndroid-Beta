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
public final class pv extends WebViewClient {
    public final byte a;
    public final Object b;

    public pv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            Uri parse = Uri.parse(str);
            if ("tg".equals(parse.getScheme())) {
                ((nad) this.b).finishFragment(false);
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", parse);
                    intent.setComponent(new ComponentName(a.b.getPackageName(), LaunchActivity.class.getName()));
                    intent.putExtra("com.android.browser.application_id", a.b.getPackageName());
                    a.b.startActivity(intent);
                    return true;
                } catch (Exception e) {
                    cg4.g(e, true);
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
                ky3 ky3Var = (ky3) obj;
                ImageView imageView = ky3Var.s1;
                if (!ky3Var.t1) {
                    ky3Var.n1.setVisibility(4);
                    ky3Var.m1.setVisibility(4);
                    imageView.setEnabled(true);
                    imageView.setAlpha(1.0f);
                    return;
                }
                return;
            case 2:
                super.onPageFinished(webView, str);
                gl8 gl8Var = (gl8) obj;
                c8 c8Var = gl8Var.r;
                if (!gl8Var.y) {
                    gl8Var.n.setVisibility(4);
                    gl8Var.h.setVisibility(4);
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
                nad nadVar = (nad) obj;
                nz2 nz2Var = nadVar.c;
                if (nz2Var != null && nz2Var.getVisibility() == 0) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    nadVar.b.getContentView().setVisibility(0);
                    nadVar.b.setEnabled(true);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(nadVar.c, "scaleX", 1.0f, 0.1f), ObjectAnimator.ofFloat(nadVar.c, "scaleY", 1.0f, 0.1f), ObjectAnimator.ofFloat(nadVar.c, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(nadVar.b.getContentView(), "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(nadVar.b.getContentView(), "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(nadVar.b.getContentView(), "alpha", 0.0f, 1.0f));
                    animatorSet.addListener(new cxc(this, (byte) 11));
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
                    u9d u9dVar = (u9d) this.b;
                    if (webView == u9dVar.o) {
                        u9dVar.h();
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
                    u9d u9dVar = (u9d) this.b;
                    if (webView == u9dVar.o) {
                        u9dVar.h();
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
                u9d u9dVar = (u9d) this.b;
                if (webView == u9dVar.o) {
                    u9dVar.h();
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
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || !launchActivity.isFinishing()) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, ((j) obj).getContext());
                        de deVar = alertDialog$Builder.a;
                        deVar.S = ii6.M0(2131752063, null);
                        deVar.U = bm.Q2(ii6.M0(2131752064, null), -1, 0, new c1(this, (byte) 23), null);
                        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                        alertDialog$Builder.o();
                    }
                    return true;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return false;
                }
            case 1:
                ky3 ky3Var = (ky3) obj;
                try {
                    if (bm.N1(ky3Var.getContext())) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ky3Var.H0, ky3Var.getContext());
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = ii6.M0(2131752063, null);
                        deVar2.U = bm.Q2(ii6.M0(2131752064, null), -1, 0, new xf3(this, (byte) 27), null);
                        alertDialog$Builder2.j(ii6.M0(2131747473, null), null);
                        alertDialog$Builder2.o();
                    }
                    return true;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return false;
                }
            case 2:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 3:
                u9d u9dVar = (u9d) obj;
                if (webView == u9dVar.o) {
                    u9dVar.h();
                }
                return true;
        }
    }

    @Override
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        switch (this.a) {
            case 2:
                String uri = webResourceRequest.getUrl().toString();
                if (((gl8) this.b).y && uri.startsWith("https://www.youtube.com/youtubei/v1/player?key=")) {
                    Utilities.j.b(new va8(this, uri, webResourceRequest, (byte) 11));
                }
                return null;
            case 3:
                Uri url = webResourceRequest.getUrl();
                if (!"http".equalsIgnoreCase(url.getScheme()) && !"https".equalsIgnoreCase(url.getScheme())) {
                    return null;
                }
                u9d u9dVar = (u9d) this.b;
                u9dVar.getClass();
                String path = url.getPath();
                if ("https".equalsIgnoreCase(url.getScheme()) && u9dVar.c.equalsIgnoreCase(url.getHost()) && url.getUserInfo() == null && ((url.getPort() == -1 || url.getPort() == 443) && path != null && path.startsWith(u9dVar.d))) {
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
                v11.u(jVar.y.M, str);
                return true;
            case 1:
                if (((ky3) obj).t1) {
                    v11.u(webView.getContext(), str);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            case 2:
                if (((gl8) obj).y) {
                    v11.u(webView.getContext(), str);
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
                    u9d u9dVar = (u9d) this.b;
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        if (u9dVar.g.equals(url.toString())) {
                            return false;
                        }
                    } else {
                        u9dVar.getClass();
                    }
                }
                return true;
            default:
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }
}
