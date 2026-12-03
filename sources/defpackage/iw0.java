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
public final class iw0 extends WebChromeClient {
    public qd a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final lw0 e;

    public iw0(lw0 lw0Var, Context context, boolean z, long j) {
        this.e = lw0Var;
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
        tv0 tv0Var;
        lw0 lw0Var = this.e;
        lw0Var.b("onCloseWindow " + webView);
        pw0 pw0Var = lw0Var.R;
        if (pw0Var != null && (tv0Var = pw0Var.c) != null) {
            tv0Var.z();
        } else {
            Runnable runnable = lw0Var.V;
            if (runnable != null) {
                runnable.run();
                lw0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        lw0 lw0Var = this.e;
        lw0Var.b(str);
        String url = lw0Var.getUrl();
        if (ah7.s1(ygc.t0).S2()) {
            if (lw0Var.R == null || (S = LaunchActivity.S()) == null) {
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
                        mVar.f.setOpener(lw0Var);
                    }
                    i++;
                }
            }
            lw0 lw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                lw0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                lw0Var2.E = url;
            }
            lw0Var.b("onCreateWindow: newWebView=" + lw0Var2);
            if (lw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(lw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new hw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        qd qdVar = this.a;
        lw0 lw0Var = this.e;
        if (qdVar != null) {
            lw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        lw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String K0;
        int i;
        int i2;
        lw0 lw0Var = this.e;
        pw0 pw0Var = lw0Var.R;
        if (pw0Var != null && pw0Var.a0 != null) {
            lw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                K0 = mhc.r(lw0Var.R.V);
            } else {
                K0 = pl.K0(lw0Var.getUrl(), false);
            }
            pw0 pw0Var2 = lw0Var.R;
            Activity activity = pw0Var2.a0;
            stb stbVar = pw0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752876;
            } else {
                i = 2131742447;
            }
            String a0 = qf6.a0(null, null, i, K0);
            if (z) {
                i2 = 2131752875;
            } else {
                i2 = 2131742446;
            }
            qd W = rj.W(activity, stbVar, strArr, 2131624122, a0, qf6.a0(null, null, i2, K0), new cw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        lw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        stb stbVar;
        String a0;
        boolean[] zArr = {false};
        pw0 pw0Var = this.e.R;
        if (pw0Var == null) {
            stbVar = null;
        } else {
            stbVar = pw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, this.b);
        if (this.c) {
            a0 = vh3.k(ygc.t0, this.d);
        } else {
            a0 = qf6.a0(null, null, 2131742443, str);
        }
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a0;
        qdVar.U = str2;
        alertDialog$Builder.j(qf6.M0(2131747545, null), new ew0(zArr, jsResult, (byte) 2));
        qdVar.setOnDismissListener(new fw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        stb stbVar;
        String a0;
        boolean[] zArr = {false};
        pw0 pw0Var = this.e.R;
        if (pw0Var == null) {
            stbVar = null;
        } else {
            stbVar = pw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, this.b);
        if (this.c) {
            a0 = vh3.k(ygc.t0, this.d);
        } else {
            a0 = qf6.a0(null, null, 2131742443, str);
        }
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a0;
        qdVar.U = str2;
        alertDialog$Builder.g(qf6.M0(2131752562, null), new ew0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(qf6.M0(2131747545, null), new ew0(zArr, jsResult, (byte) 1));
        qdVar.setOnDismissListener(new fw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        stb stbVar;
        String a0;
        pw0 pw0Var = this.e.R;
        if (pw0Var == null) {
            stbVar = null;
        } else {
            stbVar = pw0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        if (this.c) {
            a0 = vh3.k(ygc.t0, this.d);
        } else {
            a0 = qf6.a0(null, null, 2131742443, str);
        }
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = a0;
        qdVar.U = str2;
        aw3 aw3Var = new aw3(context, stbVar);
        aw3Var.s0 = true;
        aw3Var.setTextSize(1, 18.0f);
        uub.X(aw3Var, wtb.j5, stbVar);
        uub.l(aw3Var, 34, wtb.Oi, stbVar);
        aw3Var.setFocusable(true);
        aw3Var.setInputType(147457);
        uub.F(aw3Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
        aw3Var.setImeOptions(6);
        aw3Var.setBackgroundDrawable(null);
        aw3Var.setPadding(0, pl.M(6.0f), 0, pl.M(6.0f));
        aw3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(aw3Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(292.0f);
        alertDialog$Builder.g(qf6.M0(2131752562, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(qf6.M0(2131747545, null), new qe(zArr, (Object) jsPromptResult, (Object) aw3Var, (byte) 6));
        alertDialog$Builder.i(new pf(zArr, jsPromptResult, (byte) 8));
        qdVar.P = new dw0(aw3Var, (byte) 0);
        aw3Var.setOnEditorActionListener(new gw0(zArr, jsPromptResult, aw3Var, alertDialog$Builder.o(), (byte) 0));
        pl.e3(new ts0(aw3Var, (byte) 2));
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
        qd qdVar = this.a;
        if (qdVar != null) {
            qdVar.dismiss();
            this.a = null;
        }
        lw0 lw0Var = this.e;
        if (lw0Var.R == null) {
            lw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        lw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            K0 = mhc.r(lw0Var.R.V);
        } else {
            K0 = pl.K0(lw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            pw0 pw0Var = lw0Var.R;
            if (pw0Var.a0 == null) {
                permissionRequest.deny();
            } else if (pw0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        pw0 pw0Var2 = lw0Var.R;
                        Activity activity = pw0Var2.a0;
                        stb stbVar = pw0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752874;
                        } else {
                            i5 = 2131742445;
                        }
                        String a0 = qf6.a0(null, null, i5, K0);
                        if (z) {
                            i6 = 2131752873;
                        } else {
                            i6 = 2131742444;
                        }
                        qd W = rj.W(activity, stbVar, strArr, 2131624123, a0, qf6.a0(null, null, i6, K0), new aw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                pw0 pw0Var3 = lw0Var.R;
                Activity activity2 = pw0Var3.a0;
                stb stbVar2 = pw0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752879;
                } else {
                    i3 = 2131742449;
                }
                String a02 = qf6.a0(null, null, i3, K0);
                if (z) {
                    i4 = 2131752878;
                } else {
                    i4 = 2131742448;
                }
                qd W2 = rj.W(activity2, stbVar2, strArr2, 2131624119, a02, qf6.a0(null, null, i4, K0), new aw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    pw0 pw0Var4 = lw0Var.R;
                    Activity activity3 = pw0Var4.a0;
                    stb stbVar3 = pw0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752881;
                    } else {
                        i = 2131742451;
                    }
                    String a03 = qf6.a0(null, null, i, K0);
                    if (z) {
                        i2 = 2131752880;
                    } else {
                        i2 = 2131742450;
                    }
                    qd W3 = rj.W(activity3, stbVar3, strArr3, 2131624119, a03, qf6.a0(null, null, i2, K0), new bw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        qd qdVar = this.a;
        lw0 lw0Var = this.e;
        if (qdVar != null) {
            lw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        lw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        lw0 lw0Var = this.e;
        pw0 pw0Var = lw0Var.R;
        if (pw0Var != null && pw0Var.x != null) {
            lw0Var.b("onProgressChanged " + i + "%");
            lw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        lw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        lw0 lw0Var = this.e;
        HashMap hashMap = lw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        lw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(lw0Var.getUrl(), lw0Var.M) || lw0Var.P == null || bitmap.getWidth() > lw0Var.P.getWidth())) {
            lw0Var.P = bitmap;
            lw0Var.M = lw0Var.getUrl();
            lw0Var.N = true;
            lw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(lw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(lw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        lw0 lw0Var = this.e;
        lw0Var.b("onReceivedTitle title=" + str);
        if (!lw0Var.h) {
            lw0Var.K = true;
            lw0Var.L = str;
        }
        pw0 pw0Var = lw0Var.R;
        if (pw0Var != null) {
            pw0Var.F();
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
        lw0 lw0Var = this.e;
        Activity X = pl.X(lw0Var.getContext());
        boolean z = false;
        if (X == null) {
            lw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        pw0 pw0Var = lw0Var.R;
        if (pw0Var == null) {
            lw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = pw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        lw0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        X.startActivityForResult(createIntent, 3000);
        lw0Var.b("onShowFileChooser: true");
        return true;
    }
}
