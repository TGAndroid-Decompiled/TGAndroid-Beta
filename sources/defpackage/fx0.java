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
public final class fx0 extends WebChromeClient {
    public ee a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final ix0 e;

    public fx0(ix0 ix0Var, Context context, boolean z, long j) {
        this.e = ix0Var;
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
        qw0 qw0Var;
        ix0 ix0Var = this.e;
        ix0Var.b("onCloseWindow " + webView);
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null && (qw0Var = nx0Var.c) != null) {
            qw0Var.z();
        } else {
            Runnable runnable = ix0Var.b0;
            if (runnable != null) {
                runnable.run();
                ix0Var.b0 = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        ix0 ix0Var = this.e;
        ix0Var.b(str);
        String url = ix0Var.getUrl();
        if (ep7.s1(ztc.w0).S2()) {
            if (ix0Var.U == null || (S = LaunchActivity.S()) == null) {
                return false;
            }
            if (S.getParentLayout() instanceof ActionBarLayout) {
                S = ((ActionBarLayout) S.getParentLayout()).getSheetFragment();
            }
            o createArticleViewer = S.createArticleViewer(true);
            if (createArticleViewer.y0 != null) {
                int i = 0;
                while (true) {
                    m[] mVarArr = createArticleViewer.y0;
                    if (i >= mVarArr.length) {
                        break;
                    }
                    m mVar = mVarArr[i];
                    if (mVar != null) {
                        mVar.f.setOpener(ix0Var);
                    }
                    i++;
                }
            }
            ix0 ix0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.y0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.y0[0].getWebView() == null) {
                    createArticleViewer.y0[0].f.a();
                }
                ix0Var2 = createArticleViewer.y0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                ix0Var2.H = url;
            }
            ix0Var.b("onCreateWindow: newWebView=" + ix0Var2);
            if (ix0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(ix0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new ex0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        ee eeVar = this.a;
        ix0 ix0Var = this.e;
        if (eeVar != null) {
            ix0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        ix0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        ix0 ix0Var = this.e;
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null && nx0Var.d0 != null) {
            ix0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = muc.r(ix0Var.U.b0);
            } else {
                K0 = cm.K0(ix0Var.getUrl(), false);
            }
            nx0 nx0Var2 = ix0Var.U;
            Activity activity = nx0Var2.d0;
            f6c f6cVar = nx0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752878;
            } else {
                i = 2131742325;
            }
            String a0 = on6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752877;
            } else {
                i2 = 2131742324;
            }
            ee W = ek.W(activity, f6cVar, strArr, 2131624139, a0, on6.a0(null, null, i2, K0), new zw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        ix0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        f6c f6cVar;
        String a0;
        boolean[] zArr = {false};
        nx0 nx0Var = this.e.U;
        if (nx0Var == null) {
            f6cVar = null;
        } else {
            f6cVar = nx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, this.b);
        if (this.c) {
            a0 = gl3.k(ztc.w0, this.d);
        } else {
            a0 = on6.a0(null, null, 2131742321, str);
        }
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = a0;
        eeVar.X = str2;
        alertDialog$Builder.j(on6.M0(2131747437, null), new bx0(zArr, jsResult, (byte) 2));
        eeVar.setOnDismissListener(new cx0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        f6c f6cVar;
        String a0;
        boolean[] zArr = {false};
        nx0 nx0Var = this.e.U;
        if (nx0Var == null) {
            f6cVar = null;
        } else {
            f6cVar = nx0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, this.b);
        if (this.c) {
            a0 = gl3.k(ztc.w0, this.d);
        } else {
            a0 = on6.a0(null, null, 2131742321, str);
        }
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = a0;
        eeVar.X = str2;
        alertDialog$Builder.g(on6.M0(2131752564, null), new bx0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(on6.M0(2131747437, null), new bx0(zArr, jsResult, (byte) 1));
        eeVar.setOnDismissListener(new cx0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        f6c f6cVar;
        String a0;
        nx0 nx0Var = this.e.U;
        if (nx0Var == null) {
            f6cVar = null;
        } else {
            f6cVar = nx0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        if (this.c) {
            a0 = gl3.k(ztc.w0, this.d);
        } else {
            a0 = on6.a0(null, null, 2131742321, str);
        }
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = a0;
        eeVar.X = str2;
        lz3 lz3Var = new lz3(context, f6cVar);
        lz3Var.v0 = true;
        lz3Var.setTextSize(1, 18.0f);
        m7c.X(lz3Var, j6c.d5, f6cVar);
        m7c.l(lz3Var, 34, j6c.Gi, f6cVar);
        lz3Var.setFocusable(true);
        lz3Var.setInputType(147457);
        m7c.F(lz3Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        lz3Var.setImeOptions(6);
        lz3Var.setBackgroundDrawable(null);
        lz3Var.setPadding(0, cm.M(6.0f), 0, cm.M(6.0f));
        lz3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(lz3Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        eeVar.a = cm.M(292.0f);
        alertDialog$Builder.g(on6.M0(2131752564, null), new n(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(on6.M0(2131747437, null), new df(zArr, (Object) jsPromptResult, (Object) lz3Var, (byte) 6));
        alertDialog$Builder.i(new cg(zArr, jsPromptResult, (byte) 8));
        eeVar.S = new ax0(lz3Var, (byte) 0);
        lz3Var.setOnEditorActionListener(new dx0(zArr, jsPromptResult, lz3Var, alertDialog$Builder.o()));
        cm.f3(new rt0(lz3Var, (byte) 2));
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
        ee eeVar = this.a;
        if (eeVar != null) {
            eeVar.dismiss();
            this.a = null;
        }
        ix0 ix0Var = this.e;
        if (ix0Var.U == null) {
            ix0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        ix0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = muc.r(ix0Var.U.b0);
        } else {
            K0 = cm.K0(ix0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            nx0 nx0Var = ix0Var.U;
            if (nx0Var.d0 == null) {
                permissionRequest.deny();
            } else if (nx0Var.T0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        nx0 nx0Var2 = ix0Var.U;
                        Activity activity = nx0Var2.d0;
                        f6c f6cVar = nx0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752876;
                        } else {
                            i5 = 2131742323;
                        }
                        String a0 = on6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752875;
                        } else {
                            i6 = 2131742322;
                        }
                        ee W = ek.W(activity, f6cVar, strArr, 2131624140, a0, on6.a0(null, null, i6, K0), new xw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                nx0 nx0Var3 = ix0Var.U;
                Activity activity2 = nx0Var3.d0;
                f6c f6cVar2 = nx0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752881;
                } else {
                    i3 = 2131742327;
                }
                String a02 = on6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752880;
                } else {
                    i4 = 2131742326;
                }
                ee W2 = ek.W(activity2, f6cVar2, strArr2, 2131624136, a02, on6.a0(null, null, i4, K0), new xw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    nx0 nx0Var4 = ix0Var.U;
                    Activity activity3 = nx0Var4.d0;
                    f6c f6cVar3 = nx0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752883;
                    } else {
                        i = 2131742329;
                    }
                    String a03 = on6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752882;
                    } else {
                        i2 = 2131742328;
                    }
                    ee W3 = ek.W(activity3, f6cVar3, strArr3, 2131624136, a03, on6.a0(null, null, i2, K0), new yw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ee eeVar = this.a;
        ix0 ix0Var = this.e;
        if (eeVar != null) {
            ix0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        ix0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        ix0 ix0Var = this.e;
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null && nx0Var.x != null) {
            ix0Var.b("onProgressChanged " + i + "%");
            ix0Var.U.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        ix0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        ix0 ix0Var = this.e;
        HashMap hashMap = ix0Var.T;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        ix0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(ix0Var.getUrl(), ix0Var.P) || ix0Var.S == null || bitmap.getWidth() > ix0Var.S.getWidth())) {
            ix0Var.S = bitmap;
            ix0Var.P = ix0Var.getUrl();
            ix0Var.Q = true;
            ix0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(ix0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(ix0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        ix0 ix0Var = this.e;
        ix0Var.b("onReceivedTitle title=" + str);
        if (!ix0Var.h) {
            ix0Var.N = true;
            ix0Var.O = str;
        }
        nx0 nx0Var = ix0Var.U;
        if (nx0Var != null) {
            nx0Var.F();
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
        ix0 ix0Var = this.e;
        Activity X = cm.X(ix0Var.getContext());
        boolean z = false;
        if (X == null) {
            ix0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        nx0 nx0Var = ix0Var.U;
        if (nx0Var == null) {
            ix0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = nx0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        ix0Var.U.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        ix0Var.b("onShowFileChooser: true");
        return true;
    }
}
