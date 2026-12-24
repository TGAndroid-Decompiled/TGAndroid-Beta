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
public final class ey0 extends WebChromeClient {
    public ef a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final hy0 e;

    public ey0(hy0 hy0Var, Context context, boolean z, long j) {
        this.e = hy0Var;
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
        px0 px0Var;
        hy0 hy0Var = this.e;
        hy0Var.b("onCloseWindow " + webView);
        my0 my0Var = hy0Var.U;
        if (my0Var != null && (px0Var = my0Var.c) != null) {
            px0Var.z();
        } else {
            Runnable runnable = hy0Var.b0;
            if (runnable != null) {
                runnable.run();
                hy0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e T;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        hy0 hy0Var = this.e;
        hy0Var.b(str);
        String url = hy0Var.getUrl();
        if (pq7.v1(hwc.w0).V2()) {
            if (hy0Var.U == null || (T = LaunchActivity.T()) == null) {
                return false;
            }
            if (T.getParentLayout() instanceof ActionBarLayout) {
                T = ((ActionBarLayout) T.getParentLayout()).getSheetFragment();
            }
            o createArticleViewer = T.createArticleViewer(true);
            if (createArticleViewer.y0 != null) {
                int i = 0;
                while (true) {
                    m[] mVarArr = createArticleViewer.y0;
                    if (i >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i];
                    if (mVar != null) {
                        mVar.f.setOpener(hy0Var);
                    }
                    i++;
                }
            }
            hy0 hy0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.y0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                hy0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                hy0Var2.H = url;
            }
            hy0Var.b("onCreateWindow: newWebView=" + hy0Var2);
            if (hy0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(hy0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new dy0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        ef efVar = this.a;
        hy0 hy0Var = this.e;
        if (efVar != null) {
            hy0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        hy0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String L0;
        int i;
        int i2;
        hy0 hy0Var = this.e;
        my0 my0Var = hy0Var.U;
        if (my0Var != null && my0Var.d0 != null) {
            hy0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                L0 = uwc.r(hy0Var.U.b0);
            } else {
                L0 = cn.L0(hy0Var.getUrl(), false);
            }
            my0 my0Var2 = hy0Var.U;
            Activity activity = my0Var2.d0;
            h8c h8cVar = my0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752846;
            } else {
                i = 2131742249;
            }
            String a0 = xo6.a0(null, null, i, L0);
            if (z) {
                i2 = 2131752845;
            } else {
                i2 = 2131742248;
            }
            ef W = el.W(activity, h8cVar, strArr, 2131624140, a0, xo6.a0(null, null, i2, L0), new yx0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        hy0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        h8c h8cVar;
        String a0;
        boolean[] zArr = {false};
        my0 my0Var = this.e.U;
        if (my0Var == null) {
            h8cVar = null;
        } else {
            h8cVar = my0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, this.b);
        if (this.c) {
            a0 = km3.k(hwc.w0, this.d);
        } else {
            a0 = xo6.a0(null, null, 2131742245, str);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = a0;
        efVar.X = str2;
        alertDialog$Builder.j(xo6.M0(2131747393, null), new ay0(zArr, jsResult, (byte) 2));
        efVar.setOnDismissListener(new by0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        h8c h8cVar;
        String a0;
        boolean[] zArr = {false};
        my0 my0Var = this.e.U;
        if (my0Var == null) {
            h8cVar = null;
        } else {
            h8cVar = my0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, this.b);
        if (this.c) {
            a0 = km3.k(hwc.w0, this.d);
        } else {
            a0 = xo6.a0(null, null, 2131742245, str);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = a0;
        efVar.X = str2;
        alertDialog$Builder.g(xo6.M0(2131752532, null), new ay0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(xo6.M0(2131747393, null), new ay0(zArr, jsResult, (byte) 1));
        efVar.setOnDismissListener(new by0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        h8c h8cVar;
        String a0;
        my0 my0Var = this.e.U;
        if (my0Var == null) {
            h8cVar = null;
        } else {
            h8cVar = my0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        if (this.c) {
            a0 = km3.k(hwc.w0, this.d);
        } else {
            a0 = xo6.a0(null, null, 2131742245, str);
        }
        ef efVar = alertDialog$Builder.a;
        efVar.V = a0;
        efVar.X = str2;
        t04 t04Var = new t04(context, h8cVar);
        t04Var.v0 = true;
        t04Var.setTextSize(1, 18.0f);
        n9c.X(t04Var, l8c.d5, h8cVar);
        n9c.l(t04Var, 34, l8c.Gi, h8cVar);
        t04Var.setFocusable(true);
        t04Var.setInputType(147457);
        n9c.F(t04Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        t04Var.setImeOptions(6);
        t04Var.setBackgroundDrawable(null);
        t04Var.setPadding(0, cn.M(6.0f), 0, cn.M(6.0f));
        t04Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(t04Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        efVar.a = cn.M(292.0f);
        alertDialog$Builder.g(xo6.M0(2131752532, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(xo6.M0(2131747393, null), new eg(zArr, (Object) jsPromptResult, (Object) t04Var, (byte) 6));
        alertDialog$Builder.i(new ch(zArr, jsPromptResult, (byte) 8));
        efVar.S = new zx0(t04Var, (byte) 0);
        t04Var.setOnEditorActionListener(new cy0(zArr, jsPromptResult, t04Var, alertDialog$Builder.o()));
        cn.g3(new qu0(t04Var, (byte) 4));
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
        ef efVar = this.a;
        if (efVar != null) {
            efVar.dismiss();
            this.a = null;
        }
        hy0 hy0Var = this.e;
        if (hy0Var.U == null) {
            hy0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        hy0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            L0 = uwc.r(hy0Var.U.b0);
        } else {
            L0 = cn.L0(hy0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            my0 my0Var = hy0Var.U;
            if (my0Var.d0 == null) {
                permissionRequest.deny();
            } else if (my0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        my0 my0Var2 = hy0Var.U;
                        Activity activity = my0Var2.d0;
                        h8c h8cVar = my0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752844;
                        } else {
                            i5 = 2131742247;
                        }
                        String a0 = xo6.a0(null, null, i5, L0);
                        if (z) {
                            i6 = 2131752843;
                        } else {
                            i6 = 2131742246;
                        }
                        ef W = el.W(activity, h8cVar, strArr, 2131624141, a0, xo6.a0(null, null, i6, L0), new wx0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                my0 my0Var3 = hy0Var.U;
                Activity activity2 = my0Var3.d0;
                h8c h8cVar2 = my0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752849;
                } else {
                    i3 = 2131742251;
                }
                String a02 = xo6.a0(null, null, i3, L0);
                if (z) {
                    i4 = 2131752848;
                } else {
                    i4 = 2131742250;
                }
                ef W2 = el.W(activity2, h8cVar2, strArr2, 2131624137, a02, xo6.a0(null, null, i4, L0), new wx0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    my0 my0Var4 = hy0Var.U;
                    Activity activity3 = my0Var4.d0;
                    h8c h8cVar3 = my0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752851;
                    } else {
                        i = 2131742253;
                    }
                    String a03 = xo6.a0(null, null, i, L0);
                    if (z) {
                        i2 = 2131752850;
                    } else {
                        i2 = 2131742252;
                    }
                    ef W3 = el.W(activity3, h8cVar3, strArr3, 2131624137, a03, xo6.a0(null, null, i2, L0), new xx0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ef efVar = this.a;
        hy0 hy0Var = this.e;
        if (efVar != null) {
            hy0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        hy0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        hy0 hy0Var = this.e;
        my0 my0Var = hy0Var.U;
        if (my0Var != null && my0Var.x != null) {
            hy0Var.b("onProgressChanged " + i + "%");
            hy0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        hy0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        hy0 hy0Var = this.e;
        HashMap hashMap = hy0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        hy0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(hy0Var.getUrl(), hy0Var.P) || hy0Var.S == null || bitmap.getWidth() > hy0Var.S.getWidth())) {
            hy0Var.S = bitmap;
            hy0Var.P = hy0Var.getUrl();
            hy0Var.Q = true;
            hy0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(hy0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(hy0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        hy0 hy0Var = this.e;
        hy0Var.b("onReceivedTitle title=" + str);
        if (!hy0Var.h) {
            hy0Var.N = true;
            hy0Var.O = str;
        }
        my0 my0Var = hy0Var.U;
        if (my0Var != null) {
            my0Var.F();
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
        hy0 hy0Var = this.e;
        Activity X = cn.X(hy0Var.getContext());
        boolean z = false;
        if (X == null) {
            hy0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        my0 my0Var = hy0Var.U;
        if (my0Var == null) {
            hy0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = my0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        hy0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        hy0Var.b("onShowFileChooser: true");
        return true;
    }
}
