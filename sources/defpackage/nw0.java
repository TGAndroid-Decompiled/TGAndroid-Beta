package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.LinearLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class nw0 extends WebChromeClient {
    public wd a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final qw0 e;

    public nw0(qw0 qw0Var, Context context, boolean z, long j) {
        this.e = qw0Var;
        this.b = context;
        this.c = z;
        this.d = j;
    }

    @Override
    public final Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override
    public final void onCloseWindow(WebView webView) {
        yv0 yv0Var;
        qw0 qw0Var = this.e;
        qw0Var.b("onCloseWindow " + webView);
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null && (yv0Var = uw0Var.c) != null) {
            yv0Var.z();
        } else {
            Runnable runnable = qw0Var.V;
            if (runnable != null) {
                runnable.run();
                qw0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        qw0 qw0Var = this.e;
        qw0Var.b(str);
        String url = qw0Var.getUrl();
        if (qh7.s1(uic.t0).S2()) {
            if (qw0Var.R == null || (S = LaunchActivity.S()) == null) {
                return false;
            }
            if (S.getParentLayout() instanceof ActionBarLayout) {
                S = ((ActionBarLayout) S.getParentLayout()).getSheetFragment();
            }
            o createArticleViewer = S.createArticleViewer(true);
            if (createArticleViewer.v0 != null) {
                int i = 0;
                while (true) {
                    m[] mVarArr = createArticleViewer.v0;
                    if (i >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i];
                    if (mVar != null) {
                        mVar.f.setOpener(qw0Var);
                    }
                    i++;
                }
            }
            qw0 qw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                qw0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                qw0Var2.E = url;
            }
            qw0Var.b("onCreateWindow: newWebView=" + qw0Var2);
            if (qw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(qw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new mw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        wd wdVar = this.a;
        qw0 qw0Var = this.e;
        if (wdVar != null) {
            qw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        qw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        qw0 qw0Var = this.e;
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null && uw0Var.a0 != null) {
            qw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = ijc.r(qw0Var.R.V);
            } else {
                K0 = ul.K0(qw0Var.getUrl(), false);
            }
            uw0 uw0Var2 = qw0Var.R;
            Activity activity = uw0Var2.a0;
            nvb nvbVar = uw0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752877;
            } else {
                i = 2131742406;
            }
            String a0 = fg6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752876;
            } else {
                i2 = 2131742405;
            }
            wd W = xj.W(activity, nvbVar, strArr, 2131624123, a0, fg6.a0(null, null, i2, K0), new hw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        qw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        nvb nvbVar;
        String a0;
        boolean[] zArr = {false};
        uw0 uw0Var = this.e.R;
        if (uw0Var == null) {
            nvbVar = null;
        } else {
            nvbVar = uw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, this.b);
        if (this.c) {
            a0 = ai3.k(uic.t0, this.d);
        } else {
            a0 = fg6.a0(null, null, 2131742402, str);
        }
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = a0;
        wdVar.U = str2;
        alertDialog$Builder.j(fg6.M0(2131747506, null), new jw0(zArr, jsResult, (byte) 2));
        wdVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        nvb nvbVar;
        String a0;
        boolean[] zArr = {false};
        uw0 uw0Var = this.e.R;
        if (uw0Var == null) {
            nvbVar = null;
        } else {
            nvbVar = uw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, this.b);
        if (this.c) {
            a0 = ai3.k(uic.t0, this.d);
        } else {
            a0 = fg6.a0(null, null, 2131742402, str);
        }
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = a0;
        wdVar.U = str2;
        alertDialog$Builder.g(fg6.M0(2131752563, null), new jw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(fg6.M0(2131747506, null), new jw0(zArr, jsResult, (byte) 1));
        wdVar.setOnDismissListener(new kw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        nvb nvbVar;
        String a0;
        uw0 uw0Var = this.e.R;
        if (uw0Var == null) {
            nvbVar = null;
        } else {
            nvbVar = uw0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        if (this.c) {
            a0 = ai3.k(uic.t0, this.d);
        } else {
            a0 = fg6.a0(null, null, 2131742402, str);
        }
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = a0;
        wdVar.U = str2;
        fw3 fw3Var = new fw3(context, nvbVar);
        fw3Var.s0 = true;
        fw3Var.setTextSize(1, 18.0f);
        qwb.X(fw3Var, svb.j5, nvbVar);
        qwb.l(fw3Var, 34, svb.Mi, nvbVar);
        fw3Var.setFocusable(true);
        fw3Var.setInputType(147457);
        qwb.F(fw3Var, svb.k6, svb.l6, svb.p7, nvbVar);
        fw3Var.setImeOptions(6);
        fw3Var.setBackgroundDrawable(null);
        fw3Var.setPadding(0, ul.M(6.0f), 0, ul.M(6.0f));
        fw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(fw3Var, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        wdVar.a = ul.M(292.0f);
        alertDialog$Builder.g(fg6.M0(2131752563, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(fg6.M0(2131747506, null), new we(zArr, (Object) jsPromptResult, (Object) fw3Var, (byte) 6));
        alertDialog$Builder.i(new vf(zArr, jsPromptResult, (byte) 8));
        wdVar.P = new iw0(fw3Var, (byte) 0);
        fw3Var.setOnEditorActionListener(new lw0(zArr, jsPromptResult, fw3Var, alertDialog$Builder.o()));
        ul.e3(new ys0(fw3Var, (byte) 2));
        return true;
    }

    @Override
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        String K0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        wd wdVar = this.a;
        if (wdVar != null) {
            wdVar.dismiss();
            this.a = null;
        }
        qw0 qw0Var = this.e;
        if (qw0Var.R == null) {
            qw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        qw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = ijc.r(qw0Var.R.V);
        } else {
            K0 = ul.K0(qw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            uw0 uw0Var = qw0Var.R;
            if (uw0Var.a0 == null) {
                permissionRequest.deny();
            } else if (uw0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        uw0 uw0Var2 = qw0Var.R;
                        Activity activity = uw0Var2.a0;
                        nvb nvbVar = uw0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752875;
                        } else {
                            i5 = 2131742404;
                        }
                        String a0 = fg6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752874;
                        } else {
                            i6 = 2131742403;
                        }
                        wd W = xj.W(activity, nvbVar, strArr, 2131624124, a0, fg6.a0(null, null, i6, K0), new fw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                uw0 uw0Var3 = qw0Var.R;
                Activity activity2 = uw0Var3.a0;
                nvb nvbVar2 = uw0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752880;
                } else {
                    i3 = 2131742408;
                }
                String a02 = fg6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752879;
                } else {
                    i4 = 2131742407;
                }
                wd W2 = xj.W(activity2, nvbVar2, strArr2, 2131624120, a02, fg6.a0(null, null, i4, K0), new fw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    uw0 uw0Var4 = qw0Var.R;
                    Activity activity3 = uw0Var4.a0;
                    nvb nvbVar3 = uw0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752882;
                    } else {
                        i = 2131742410;
                    }
                    String a03 = fg6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752881;
                    } else {
                        i2 = 2131742409;
                    }
                    wd W3 = xj.W(activity3, nvbVar3, strArr3, 2131624120, a03, fg6.a0(null, null, i2, K0), new gw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        wd wdVar = this.a;
        qw0 qw0Var = this.e;
        if (wdVar != null) {
            qw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        qw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        qw0 qw0Var = this.e;
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null && uw0Var.x != null) {
            qw0Var.b("onProgressChanged " + i + "%");
            qw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        qw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        qw0 qw0Var = this.e;
        HashMap hashMap = qw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        qw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(qw0Var.getUrl(), qw0Var.M) || qw0Var.P == null || bitmap.getWidth() > qw0Var.P.getWidth())) {
            qw0Var.P = bitmap;
            qw0Var.M = qw0Var.getUrl();
            qw0Var.N = true;
            qw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(qw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(qw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        qw0 qw0Var = this.e;
        qw0Var.b("onReceivedTitle title=" + str);
        if (!qw0Var.h) {
            qw0Var.K = true;
            qw0Var.L = str;
        }
        uw0 uw0Var = qw0Var.R;
        if (uw0Var != null) {
            uw0Var.F();
        }
        super.onReceivedTitle(webView, str);
    }

    @Override
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        this.e.b("onReceivedTouchIconUrl url=" + str + " precomposed=" + z);
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        qw0 qw0Var = this.e;
        Activity X = ul.X(qw0Var.getContext());
        boolean z = false;
        if (X == null) {
            qw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        uw0 uw0Var = qw0Var.R;
        if (uw0Var == null) {
            qw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = uw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        qw0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        qw0Var.b("onShowFileChooser: true");
        return true;
    }
}
