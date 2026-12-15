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
public final class rw0 extends WebChromeClient {
    public de a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final uw0 e;

    public rw0(uw0 uw0Var, Context context, boolean z, long j) {
        this.e = uw0Var;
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
        cw0 cw0Var;
        uw0 uw0Var = this.e;
        uw0Var.b("onCloseWindow " + webView);
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null && (cw0Var = zw0Var.c) != null) {
            cw0Var.z();
        } else {
            Runnable runnable = uw0Var.V;
            if (runnable != null) {
                runnable.run();
                uw0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        uw0 uw0Var = this.e;
        uw0Var.b(str);
        String url = uw0Var.getUrl();
        if (oj7.s1(ilc.t0).S2()) {
            if (uw0Var.R == null || (S = LaunchActivity.S()) == null) {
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
                        mVar.f.setOpener(uw0Var);
                    }
                    i++;
                }
            }
            uw0 uw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                uw0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                uw0Var2.E = url;
            }
            uw0Var.b("onCreateWindow: newWebView=" + uw0Var2);
            if (uw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(uw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new qw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        de deVar = this.a;
        uw0 uw0Var = this.e;
        if (deVar != null) {
            uw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        uw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        uw0 uw0Var = this.e;
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null && zw0Var.a0 != null) {
            uw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = wlc.r(uw0Var.R.V);
            } else {
                K0 = bm.K0(uw0Var.getUrl(), false);
            }
            zw0 zw0Var2 = uw0Var.R;
            Activity activity = zw0Var2.a0;
            cyb cybVar = zw0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752878;
            } else {
                i = 2131742363;
            }
            String a0 = ki6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752877;
            } else {
                i2 = 2131742362;
            }
            de W = dk.W(activity, cybVar, strArr, 2131624123, a0, ki6.a0(null, null, i2, K0), new lw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        uw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        cyb cybVar;
        String a0;
        boolean[] zArr = {false};
        zw0 zw0Var = this.e.R;
        if (zw0Var == null) {
            cybVar = null;
        } else {
            cybVar = zw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, this.b);
        if (this.c) {
            a0 = si3.k(ilc.t0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742359, str);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        deVar.U = str2;
        alertDialog$Builder.j(ki6.M0(2131747473, null), new nw0(zArr, jsResult, (byte) 2));
        deVar.setOnDismissListener(new ow0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        cyb cybVar;
        String a0;
        boolean[] zArr = {false};
        zw0 zw0Var = this.e.R;
        if (zw0Var == null) {
            cybVar = null;
        } else {
            cybVar = zw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, this.b);
        if (this.c) {
            a0 = si3.k(ilc.t0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742359, str);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        deVar.U = str2;
        alertDialog$Builder.g(ki6.M0(2131752564, null), new nw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(ki6.M0(2131747473, null), new nw0(zArr, jsResult, (byte) 1));
        deVar.setOnDismissListener(new ow0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        cyb cybVar;
        String a0;
        zw0 zw0Var = this.e.R;
        if (zw0Var == null) {
            cybVar = null;
        } else {
            cybVar = zw0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        if (this.c) {
            a0 = si3.k(ilc.t0, this.d);
        } else {
            a0 = ki6.a0(null, null, 2131742359, str);
        }
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        deVar.U = str2;
        yw3 yw3Var = new yw3(context, cybVar);
        yw3Var.s0 = true;
        yw3Var.setTextSize(1, 18.0f);
        izb.X(yw3Var, gyb.d5, cybVar);
        izb.l(yw3Var, 34, gyb.Gi, cybVar);
        yw3Var.setFocusable(true);
        yw3Var.setInputType(147457);
        izb.F(yw3Var, gyb.e6, gyb.f6, gyb.j7, cybVar);
        yw3Var.setImeOptions(6);
        yw3Var.setBackgroundDrawable(null);
        yw3Var.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
        yw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(yw3Var, l3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        deVar.a = bm.M(292.0f);
        alertDialog$Builder.g(ki6.M0(2131752564, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(ki6.M0(2131747473, null), new cf(zArr, (Object) jsPromptResult, (Object) yw3Var, (byte) 6));
        alertDialog$Builder.i(new bg(zArr, jsPromptResult, (byte) 8));
        deVar.P = new mw0(yw3Var, (byte) 0);
        yw3Var.setOnEditorActionListener(new pw0(zArr, jsPromptResult, yw3Var, alertDialog$Builder.o()));
        bm.f3(new ct0(yw3Var, (byte) 3));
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
        de deVar = this.a;
        if (deVar != null) {
            deVar.dismiss();
            this.a = null;
        }
        uw0 uw0Var = this.e;
        if (uw0Var.R == null) {
            uw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        uw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = wlc.r(uw0Var.R.V);
        } else {
            K0 = bm.K0(uw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            zw0 zw0Var = uw0Var.R;
            if (zw0Var.a0 == null) {
                permissionRequest.deny();
            } else if (zw0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        zw0 zw0Var2 = uw0Var.R;
                        Activity activity = zw0Var2.a0;
                        cyb cybVar = zw0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752876;
                        } else {
                            i5 = 2131742361;
                        }
                        String a0 = ki6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752875;
                        } else {
                            i6 = 2131742360;
                        }
                        de W = dk.W(activity, cybVar, strArr, 2131624124, a0, ki6.a0(null, null, i6, K0), new jw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                zw0 zw0Var3 = uw0Var.R;
                Activity activity2 = zw0Var3.a0;
                cyb cybVar2 = zw0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752881;
                } else {
                    i3 = 2131742365;
                }
                String a02 = ki6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752880;
                } else {
                    i4 = 2131742364;
                }
                de W2 = dk.W(activity2, cybVar2, strArr2, 2131624120, a02, ki6.a0(null, null, i4, K0), new jw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    zw0 zw0Var4 = uw0Var.R;
                    Activity activity3 = zw0Var4.a0;
                    cyb cybVar3 = zw0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752883;
                    } else {
                        i = 2131742367;
                    }
                    String a03 = ki6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752882;
                    } else {
                        i2 = 2131742366;
                    }
                    de W3 = dk.W(activity3, cybVar3, strArr3, 2131624120, a03, ki6.a0(null, null, i2, K0), new kw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        de deVar = this.a;
        uw0 uw0Var = this.e;
        if (deVar != null) {
            uw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        uw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        uw0 uw0Var = this.e;
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null && zw0Var.x != null) {
            uw0Var.b("onProgressChanged " + i + "%");
            uw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        uw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        uw0 uw0Var = this.e;
        HashMap hashMap = uw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        uw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(uw0Var.getUrl(), uw0Var.M) || uw0Var.P == null || bitmap.getWidth() > uw0Var.P.getWidth())) {
            uw0Var.P = bitmap;
            uw0Var.M = uw0Var.getUrl();
            uw0Var.N = true;
            uw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(uw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(uw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        uw0 uw0Var = this.e;
        uw0Var.b("onReceivedTitle title=" + str);
        if (!uw0Var.h) {
            uw0Var.K = true;
            uw0Var.L = str;
        }
        zw0 zw0Var = uw0Var.R;
        if (zw0Var != null) {
            zw0Var.F();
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
        uw0 uw0Var = this.e;
        Activity X = bm.X(uw0Var.getContext());
        boolean z = false;
        if (X == null) {
            uw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        zw0 zw0Var = uw0Var.R;
        if (zw0Var == null) {
            uw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = zw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        uw0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        uw0Var.b("onShowFileChooser: true");
        return true;
    }
}
