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
public final class hw0 extends WebChromeClient {
    public pd a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final kw0 e;

    public hw0(kw0 kw0Var, Context context, boolean z, long j) {
        this.e = kw0Var;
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
        sv0 sv0Var;
        kw0 kw0Var = this.e;
        kw0Var.b("onCloseWindow " + webView);
        ow0 ow0Var = kw0Var.R;
        if (ow0Var != null && (sv0Var = ow0Var.c) != null) {
            sv0Var.z();
        } else {
            Runnable runnable = kw0Var.V;
            if (runnable != null) {
                runnable.run();
                kw0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        kw0 kw0Var = this.e;
        kw0Var.b(str);
        String url = kw0Var.getUrl();
        if (yg7.s1(xgc.t0).R2()) {
            if (kw0Var.R == null || (S = LaunchActivity.S()) == null) {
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
                        mVar.f.setOpener(kw0Var);
                    }
                    i++;
                }
            }
            kw0 kw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                kw0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                kw0Var2.E = url;
            }
            kw0Var.b("onCreateWindow: newWebView=" + kw0Var2);
            if (kw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(kw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new gw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        pd pdVar = this.a;
        kw0 kw0Var = this.e;
        if (pdVar != null) {
            kw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        kw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        kw0 kw0Var = this.e;
        ow0 ow0Var = kw0Var.R;
        if (ow0Var != null && ow0Var.a0 != null) {
            kw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = lhc.r(kw0Var.R.V);
            } else {
                K0 = ol.K0(kw0Var.getUrl(), false);
            }
            ow0 ow0Var2 = kw0Var.R;
            Activity activity = ow0Var2.a0;
            rtb rtbVar = ow0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752876;
            } else {
                i = 2131742450;
            }
            String a0 = of6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752875;
            } else {
                i2 = 2131742449;
            }
            pd W = qj.W(activity, rtbVar, strArr, 2131624122, a0, of6.a0(null, null, i2, K0), new bw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        kw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        rtb rtbVar;
        String a0;
        boolean[] zArr = {false};
        ow0 ow0Var = this.e.R;
        if (ow0Var == null) {
            rtbVar = null;
        } else {
            rtbVar = ow0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, this.b);
        if (this.c) {
            a0 = uh3.k(xgc.t0, this.d);
        } else {
            a0 = of6.a0(null, null, 2131742446, str);
        }
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = a0;
        pdVar.U = str2;
        alertDialog$Builder.j(of6.M0(2131747545, null), new dw0(zArr, jsResult, (byte) 2));
        pdVar.setOnDismissListener(new ew0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        rtb rtbVar;
        String a0;
        boolean[] zArr = {false};
        ow0 ow0Var = this.e.R;
        if (ow0Var == null) {
            rtbVar = null;
        } else {
            rtbVar = ow0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, this.b);
        if (this.c) {
            a0 = uh3.k(xgc.t0, this.d);
        } else {
            a0 = of6.a0(null, null, 2131742446, str);
        }
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = a0;
        pdVar.U = str2;
        alertDialog$Builder.g(of6.M0(2131752562, null), new dw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(of6.M0(2131747545, null), new dw0(zArr, jsResult, (byte) 1));
        pdVar.setOnDismissListener(new ew0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        rtb rtbVar;
        String a0;
        ow0 ow0Var = this.e.R;
        if (ow0Var == null) {
            rtbVar = null;
        } else {
            rtbVar = ow0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        if (this.c) {
            a0 = uh3.k(xgc.t0, this.d);
        } else {
            a0 = of6.a0(null, null, 2131742446, str);
        }
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = a0;
        pdVar.U = str2;
        zv3 zv3Var = new zv3(context, rtbVar);
        zv3Var.s0 = true;
        zv3Var.setTextSize(1, 18.0f);
        uub.X(zv3Var, wtb.j5, rtbVar);
        uub.l(zv3Var, 34, wtb.Oi, rtbVar);
        zv3Var.setFocusable(true);
        zv3Var.setInputType(147457);
        uub.F(zv3Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        zv3Var.setImeOptions(6);
        zv3Var.setBackgroundDrawable(null);
        zv3Var.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        zv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(zv3Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        pdVar.a = ol.M(292.0f);
        alertDialog$Builder.g(of6.M0(2131752562, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(of6.M0(2131747545, null), new pe(zArr, (Object) jsPromptResult, (Object) zv3Var, (byte) 6));
        alertDialog$Builder.i(new of(zArr, jsPromptResult, (byte) 8));
        pdVar.P = new cw0(zv3Var, (byte) 0);
        zv3Var.setOnEditorActionListener(new fw0(zArr, jsPromptResult, zv3Var, alertDialog$Builder.o(), (byte) 0));
        ol.d3(new ss0(zv3Var, (byte) 2));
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
        pd pdVar = this.a;
        if (pdVar != null) {
            pdVar.dismiss();
            this.a = null;
        }
        kw0 kw0Var = this.e;
        if (kw0Var.R == null) {
            kw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        kw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = lhc.r(kw0Var.R.V);
        } else {
            K0 = ol.K0(kw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            ow0 ow0Var = kw0Var.R;
            if (ow0Var.a0 == null) {
                permissionRequest.deny();
            } else if (ow0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        ow0 ow0Var2 = kw0Var.R;
                        Activity activity = ow0Var2.a0;
                        rtb rtbVar = ow0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752874;
                        } else {
                            i5 = 2131742448;
                        }
                        String a0 = of6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752873;
                        } else {
                            i6 = 2131742447;
                        }
                        pd W = qj.W(activity, rtbVar, strArr, 2131624123, a0, of6.a0(null, null, i6, K0), new zv0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                ow0 ow0Var3 = kw0Var.R;
                Activity activity2 = ow0Var3.a0;
                rtb rtbVar2 = ow0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752879;
                } else {
                    i3 = 2131742452;
                }
                String a02 = of6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752878;
                } else {
                    i4 = 2131742451;
                }
                pd W2 = qj.W(activity2, rtbVar2, strArr2, 2131624119, a02, of6.a0(null, null, i4, K0), new zv0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    ow0 ow0Var4 = kw0Var.R;
                    Activity activity3 = ow0Var4.a0;
                    rtb rtbVar3 = ow0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752881;
                    } else {
                        i = 2131742454;
                    }
                    String a03 = of6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752880;
                    } else {
                        i2 = 2131742453;
                    }
                    pd W3 = qj.W(activity3, rtbVar3, strArr3, 2131624119, a03, of6.a0(null, null, i2, K0), new aw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        pd pdVar = this.a;
        kw0 kw0Var = this.e;
        if (pdVar != null) {
            kw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        kw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        kw0 kw0Var = this.e;
        ow0 ow0Var = kw0Var.R;
        if (ow0Var != null && ow0Var.x != null) {
            kw0Var.b("onProgressChanged " + i + "%");
            kw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        kw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        kw0 kw0Var = this.e;
        HashMap hashMap = kw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        kw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(kw0Var.getUrl(), kw0Var.M) || kw0Var.P == null || bitmap.getWidth() > kw0Var.P.getWidth())) {
            kw0Var.P = bitmap;
            kw0Var.M = kw0Var.getUrl();
            kw0Var.N = true;
            kw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(kw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(kw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        kw0 kw0Var = this.e;
        kw0Var.b("onReceivedTitle title=" + str);
        if (!kw0Var.h) {
            kw0Var.K = true;
            kw0Var.L = str;
        }
        ow0 ow0Var = kw0Var.R;
        if (ow0Var != null) {
            ow0Var.F();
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
        kw0 kw0Var = this.e;
        Activity X = ol.X(kw0Var.getContext());
        boolean z = false;
        if (X == null) {
            kw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        ow0 ow0Var = kw0Var.R;
        if (ow0Var == null) {
            kw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = ow0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        kw0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        kw0Var.b("onShowFileChooser: true");
        return true;
    }
}
