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
public final class ax0 extends WebChromeClient {
    public ze a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final dx0 e;

    public ax0(dx0 dx0Var, Context context, boolean z, long j) {
        this.e = dx0Var;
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
        lw0 lw0Var;
        dx0 dx0Var = this.e;
        dx0Var.b("onCloseWindow " + webView);
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null && (lw0Var = hx0Var.c) != null) {
            lw0Var.y0();
        } else {
            Runnable runnable = dx0Var.b0;
            if (runnable != null) {
                runnable.run();
                dx0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        dx0 dx0Var = this.e;
        dx0Var.b(str);
        String url = dx0Var.getUrl();
        if (mk7.w1(t9f.w0).U2()) {
            if (dx0Var.U == null || (T = LaunchActivity.T()) == null) {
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
                        kVar.f.setOpener(dx0Var);
                    }
                    i++;
                }
            }
            dx0 dx0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            k kVar2 = createArticleViewer.y0[0];
            if (kVar2 != null && kVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                dx0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                dx0Var2.H = url;
            }
            dx0Var.b("onCreateWindow: newWebView=" + dx0Var2);
            if (dx0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(dx0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new zw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        ze zeVar = this.a;
        dx0 dx0Var = this.e;
        if (zeVar != null) {
            dx0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        dx0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String L0;
        int i;
        int i2;
        dx0 dx0Var = this.e;
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null && hx0Var.d0 != null) {
            dx0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                L0 = faf.r(dx0Var.U.b0);
            } else {
                L0 = nm.L0(dx0Var.getUrl(), false);
            }
            hx0 hx0Var2 = dx0Var.U;
            Activity activity = hx0Var2.d0;
            ule uleVar = hx0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752846;
            } else {
                i = 2131742217;
            }
            String a0 = fj6.a0(null, null, i, L0);
            if (z) {
                i2 = 2131752845;
            } else {
                i2 = 2131742216;
            }
            ze W = qk.W(activity, uleVar, strArr, 2131624140, a0, fj6.a0(null, null, i2, L0), new uw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        dx0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        ule uleVar;
        String a0;
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            uleVar = null;
        } else {
            uleVar = hx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, this.b);
        if (this.c) {
            a0 = gj3.k(t9f.w0, this.d);
        } else {
            a0 = fj6.a0(null, null, 2131742213, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ww0(zArr, jsResult, (byte) 2));
        zeVar.setOnDismissListener(new xw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        ule uleVar;
        String a0;
        boolean[] zArr = {false};
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            uleVar = null;
        } else {
            uleVar = hx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, this.b);
        if (this.c) {
            a0 = gj3.k(t9f.w0, this.d);
        } else {
            a0 = fj6.a0(null, null, 2131742213, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        alertDialog$Builder.g(fj6.M0(2131752532, null), new ww0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ww0(zArr, jsResult, (byte) 1));
        zeVar.setOnDismissListener(new xw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        ule uleVar;
        String a0;
        hx0 hx0Var = this.e.U;
        if (hx0Var == null) {
            uleVar = null;
        } else {
            uleVar = hx0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        if (this.c) {
            a0 = gj3.k(t9f.w0, this.d);
        } else {
            a0 = fj6.a0(null, null, 2131742213, str);
        }
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = a0;
        zeVar.X = str2;
        ox3 ox3Var = new ox3(context, uleVar);
        ox3Var.v0 = true;
        ox3Var.setTextSize(1, 18.0f);
        ane.X(ox3Var, yle.d5, uleVar);
        ane.l(ox3Var, 34, yle.Gi, uleVar);
        ox3Var.setFocusable(true);
        ox3Var.setInputType(147457);
        ane.F(ox3Var, yle.e6, yle.f6, yle.j7, uleVar);
        ox3Var.setImeOptions(6);
        ox3Var.setBackgroundDrawable(null);
        ox3Var.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
        ox3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(ox3Var, euh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        zeVar.a = nm.M(292.0f);
        alertDialog$Builder.g(fj6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ag(zArr, (Object) jsPromptResult, (Object) ox3Var, (byte) 6));
        alertDialog$Builder.i(new yg(zArr, jsPromptResult, (byte) 8));
        zeVar.S = new vw0(ox3Var, (byte) 0);
        ox3Var.setOnEditorActionListener(new yw0(zArr, jsPromptResult, ox3Var, alertDialog$Builder.o()));
        nm.h3(new nt0(ox3Var, (byte) 4));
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
        ze zeVar = this.a;
        if (zeVar != null) {
            zeVar.dismiss();
            this.a = null;
        }
        dx0 dx0Var = this.e;
        if (dx0Var.U == null) {
            dx0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        dx0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            L0 = faf.r(dx0Var.U.b0);
        } else {
            L0 = nm.L0(dx0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            hx0 hx0Var = dx0Var.U;
            if (hx0Var.d0 == null) {
                permissionRequest.deny();
            } else if (hx0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        hx0 hx0Var2 = dx0Var.U;
                        Activity activity = hx0Var2.d0;
                        ule uleVar = hx0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752844;
                        } else {
                            i5 = 2131742215;
                        }
                        String a0 = fj6.a0(null, null, i5, L0);
                        if (z) {
                            i6 = 2131752843;
                        } else {
                            i6 = 2131742214;
                        }
                        ze W = qk.W(activity, uleVar, strArr, 2131624141, a0, fj6.a0(null, null, i6, L0), new sw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                hx0 hx0Var3 = dx0Var.U;
                Activity activity2 = hx0Var3.d0;
                ule uleVar2 = hx0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752849;
                } else {
                    i3 = 2131742219;
                }
                String a02 = fj6.a0(null, null, i3, L0);
                if (z) {
                    i4 = 2131752848;
                } else {
                    i4 = 2131742218;
                }
                ze W2 = qk.W(activity2, uleVar2, strArr2, 2131624137, a02, fj6.a0(null, null, i4, L0), new sw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    hx0 hx0Var4 = dx0Var.U;
                    Activity activity3 = hx0Var4.d0;
                    ule uleVar3 = hx0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752851;
                    } else {
                        i = 2131742221;
                    }
                    String a03 = fj6.a0(null, null, i, L0);
                    if (z) {
                        i2 = 2131752850;
                    } else {
                        i2 = 2131742220;
                    }
                    ze W3 = qk.W(activity3, uleVar3, strArr3, 2131624137, a03, fj6.a0(null, null, i2, L0), new tw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ze zeVar = this.a;
        dx0 dx0Var = this.e;
        if (zeVar != null) {
            dx0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        dx0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        dx0 dx0Var = this.e;
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null && hx0Var.x != null) {
            dx0Var.b("onProgressChanged " + i + "%");
            dx0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        dx0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        dx0 dx0Var = this.e;
        HashMap hashMap = dx0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        dx0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(dx0Var.getUrl(), dx0Var.P) || dx0Var.S == null || bitmap.getWidth() > dx0Var.S.getWidth())) {
            dx0Var.S = bitmap;
            dx0Var.P = dx0Var.getUrl();
            dx0Var.Q = true;
            dx0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(dx0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(dx0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        dx0 dx0Var = this.e;
        dx0Var.b("onReceivedTitle title=" + str);
        if (!dx0Var.h) {
            dx0Var.N = true;
            dx0Var.O = str;
        }
        hx0 hx0Var = dx0Var.U;
        if (hx0Var != null) {
            hx0Var.F();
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
        dx0 dx0Var = this.e;
        Activity X = nm.X(dx0Var.getContext());
        boolean z = false;
        if (X == null) {
            dx0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        hx0 hx0Var = dx0Var.U;
        if (hx0Var == null) {
            dx0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = hx0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        dx0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        dx0Var.b("onShowFileChooser: true");
        return true;
    }
}
