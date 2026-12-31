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
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class pw0 extends WebChromeClient {
    public bf a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final sw0 e;

    public pw0(sw0 sw0Var, Context context, boolean z, long j) {
        this.e = sw0Var;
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
        aw0 aw0Var;
        sw0 sw0Var = this.e;
        sw0Var.b("onCloseWindow " + webView);
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null && (aw0Var = ww0Var.c) != null) {
            aw0Var.Y();
        } else {
            Runnable runnable = sw0Var.b0;
            if (runnable != null) {
                runnable.run();
                sw0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        sw0 sw0Var = this.e;
        sw0Var.b(str);
        String url = sw0Var.getUrl();
        if (gg7.w1(zhf.w0).U2()) {
            if (sw0Var.U == null || (T = LaunchActivity.T()) == null) {
                return false;
            }
            if (T.getParentLayout() instanceof ActionBarLayout) {
                T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
            }
            l createArticleViewer = T.createArticleViewer(true);
            if (createArticleViewer.y0 != null) {
                int i = 0;
                while (true) {
                    k[] kVarArr = createArticleViewer.y0;
                    if (i >= kVarArr.length) {
                        break;
                    }
                    k kVar = kVarArr[i];
                    if (kVar != null) {
                        kVar.f.setOpener(sw0Var);
                    }
                    i++;
                }
            }
            sw0 sw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            k kVar2 = createArticleViewer.y0[0];
            if (kVar2 != null && kVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                sw0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                sw0Var2.H = url;
            }
            sw0Var.b("onCreateWindow: newWebView=" + sw0Var2);
            if (sw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(sw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new ow0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        bf bfVar = this.a;
        sw0 sw0Var = this.e;
        if (bfVar != null) {
            sw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        sw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String L0;
        int i;
        int i2;
        sw0 sw0Var = this.e;
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null && ww0Var.d0 != null) {
            sw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                L0 = iif.r(sw0Var.U.b0);
            } else {
                L0 = pm.L0(sw0Var.getUrl(), false);
            }
            ww0 ww0Var2 = sw0Var.U;
            Activity activity = ww0Var2.d0;
            wue wueVar = ww0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752846;
            } else {
                i = 2131742215;
            }
            String a0 = rf6.a0(null, null, i, L0);
            if (z) {
                i2 = 2131752845;
            } else {
                i2 = 2131742214;
            }
            bf W = sk.W(activity, wueVar, strArr, 2131624140, a0, rf6.a0(null, null, i2, L0), new jw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        sw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wue wueVar;
        String a0;
        boolean[] zArr = {false};
        ww0 ww0Var = this.e.U;
        if (ww0Var == null) {
            wueVar = null;
        } else {
            wueVar = ww0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, this.b);
        if (this.c) {
            a0 = nth.k(zhf.w0, this.d);
        } else {
            a0 = rf6.a0(null, null, 2131742211, str);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a0;
        bfVar.X = str2;
        alertDialog$Builder.j(rf6.M0(2131747363, null), new lw0(zArr, jsResult, (byte) 2));
        bfVar.setOnDismissListener(new mw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wue wueVar;
        String a0;
        boolean[] zArr = {false};
        ww0 ww0Var = this.e.U;
        if (ww0Var == null) {
            wueVar = null;
        } else {
            wueVar = ww0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, this.b);
        if (this.c) {
            a0 = nth.k(zhf.w0, this.d);
        } else {
            a0 = rf6.a0(null, null, 2131742211, str);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a0;
        bfVar.X = str2;
        alertDialog$Builder.g(rf6.M0(2131752532, null), new lw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(rf6.M0(2131747363, null), new lw0(zArr, jsResult, (byte) 1));
        bfVar.setOnDismissListener(new mw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wue wueVar;
        String a0;
        ww0 ww0Var = this.e.U;
        if (ww0Var == null) {
            wueVar = null;
        } else {
            wueVar = ww0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        if (this.c) {
            a0 = nth.k(zhf.w0, this.d);
        } else {
            a0 = rf6.a0(null, null, 2131742211, str);
        }
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = a0;
        bfVar.X = str2;
        xv3 xv3Var = new xv3(context, wueVar);
        xv3Var.v0 = true;
        xv3Var.setTextSize(1, 18.0f);
        bwe.X(xv3Var, ave.d5, wueVar);
        bwe.l(xv3Var, 34, ave.Gi, wueVar);
        xv3Var.setFocusable(true);
        xv3Var.setInputType(147457);
        bwe.F(xv3Var, ave.e6, ave.f6, ave.j7, wueVar);
        xv3Var.setImeOptions(6);
        xv3Var.setBackgroundDrawable(null);
        xv3Var.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        xv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(xv3Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        bfVar.a = pm.M(292.0f);
        alertDialog$Builder.g(rf6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(rf6.M0(2131747363, null), new cg(zArr, (Object) jsPromptResult, (Object) xv3Var, (byte) 6));
        alertDialog$Builder.i(new ah(zArr, jsPromptResult, (byte) 8));
        bfVar.S = new kw0(xv3Var, (byte) 0);
        xv3Var.setOnEditorActionListener(new nw0(zArr, jsPromptResult, xv3Var, alertDialog$Builder.o()));
        pm.h3(new ct0(xv3Var, (byte) 4));
        return true;
    }

    @Override
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        String L0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        bf bfVar = this.a;
        if (bfVar != null) {
            bfVar.dismiss();
            this.a = null;
        }
        sw0 sw0Var = this.e;
        if (sw0Var.U == null) {
            sw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        sw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            L0 = iif.r(sw0Var.U.b0);
        } else {
            L0 = pm.L0(sw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            ww0 ww0Var = sw0Var.U;
            if (ww0Var.d0 == null) {
                permissionRequest.deny();
            } else if (ww0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        ww0 ww0Var2 = sw0Var.U;
                        Activity activity = ww0Var2.d0;
                        wue wueVar = ww0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752844;
                        } else {
                            i5 = 2131742213;
                        }
                        String a0 = rf6.a0(null, null, i5, L0);
                        if (z) {
                            i6 = 2131752843;
                        } else {
                            i6 = 2131742212;
                        }
                        bf W = sk.W(activity, wueVar, strArr, 2131624141, a0, rf6.a0(null, null, i6, L0), new hw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                ww0 ww0Var3 = sw0Var.U;
                Activity activity2 = ww0Var3.d0;
                wue wueVar2 = ww0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752849;
                } else {
                    i3 = 2131742217;
                }
                String a02 = rf6.a0(null, null, i3, L0);
                if (z) {
                    i4 = 2131752848;
                } else {
                    i4 = 2131742216;
                }
                bf W2 = sk.W(activity2, wueVar2, strArr2, 2131624137, a02, rf6.a0(null, null, i4, L0), new hw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    ww0 ww0Var4 = sw0Var.U;
                    Activity activity3 = ww0Var4.d0;
                    wue wueVar3 = ww0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752851;
                    } else {
                        i = 2131742219;
                    }
                    String a03 = rf6.a0(null, null, i, L0);
                    if (z) {
                        i2 = 2131752850;
                    } else {
                        i2 = 2131742218;
                    }
                    bf W3 = sk.W(activity3, wueVar3, strArr3, 2131624137, a03, rf6.a0(null, null, i2, L0), new iw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        bf bfVar = this.a;
        sw0 sw0Var = this.e;
        if (bfVar != null) {
            sw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        sw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        sw0 sw0Var = this.e;
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null && ww0Var.x != null) {
            sw0Var.b("onProgressChanged " + i + "%");
            sw0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        sw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        sw0 sw0Var = this.e;
        HashMap hashMap = sw0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        sw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(sw0Var.getUrl(), sw0Var.P) || sw0Var.S == null || bitmap.getWidth() > sw0Var.S.getWidth())) {
            sw0Var.S = bitmap;
            sw0Var.P = sw0Var.getUrl();
            sw0Var.Q = true;
            sw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(sw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(sw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        sw0 sw0Var = this.e;
        sw0Var.b("onReceivedTitle title=" + str);
        if (!sw0Var.h) {
            sw0Var.N = true;
            sw0Var.O = str;
        }
        ww0 ww0Var = sw0Var.U;
        if (ww0Var != null) {
            ww0Var.F();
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
        sw0 sw0Var = this.e;
        Activity X = pm.X(sw0Var.getContext());
        boolean z = false;
        if (X == null) {
            sw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        ww0 ww0Var = sw0Var.U;
        if (ww0Var == null) {
            sw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = ww0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        sw0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        sw0Var.b("onShowFileChooser: true");
        return true;
    }
}
