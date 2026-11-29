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
public final class jw0 extends WebChromeClient {
    public ie a;
    public final Context b;
    public final boolean c;
    public final long d;
    public final mw0 e;

    public jw0(mw0 mw0Var, Context context, boolean z, long j) {
        this.e = mw0Var;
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
        uv0 uv0Var;
        mw0 mw0Var = this.e;
        mw0Var.b("onCloseWindow " + webView);
        qw0 qw0Var = mw0Var.R;
        if (qw0Var != null && (uv0Var = qw0Var.c) != null) {
            uv0Var.z();
        } else {
            Runnable runnable = mw0Var.V;
            if (runnable != null) {
                runnable.run();
                mw0Var.V = null;
            }
        }
        super.onCloseWindow(webView);
    }

    @Override
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        e S;
        String str = "onCreateWindow isDialog=" + z + " isUserGesture=" + z2 + " resultMsg=" + message;
        mw0 mw0Var = this.e;
        mw0Var.b(str);
        String url = mw0Var.getUrl();
        if (ye7.t1(aec.t0).T2()) {
            if (mw0Var.R == null || (S = LaunchActivity.S()) == null) {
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
                        mVar.f.setOpener(mw0Var);
                    }
                    i++;
                }
            }
            mw0 mw0Var2 = null;
            createArticleViewer.L(null, null, null, null);
            m mVar2 = createArticleViewer.v0[0];
            if (mVar2 != null && mVar2.e()) {
                if (createArticleViewer.v0[0].getWebView() == null) {
                    createArticleViewer.v0[0].f.a();
                }
                mw0Var2 = createArticleViewer.v0[0].getWebView();
            }
            if (!TextUtils.isEmpty(url)) {
                mw0Var2.E = url;
            }
            mw0Var.b("onCreateWindow: newWebView=" + mw0Var2);
            if (mw0Var2 != null) {
                ((WebView.WebViewTransport) message.obj).setWebView(mw0Var2);
                message.sendToTarget();
                return true;
            }
            createArticleViewer.l(true, true);
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new iw0(this, webView2));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override
    public final void onGeolocationPermissionsHidePrompt() {
        ie ieVar = this.a;
        mw0 mw0Var = this.e;
        if (ieVar != null) {
            mw0Var.b("onGeolocationPermissionsHidePrompt: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        mw0Var.b("onGeolocationPermissionsHidePrompt: no dialog");
    }

    @Override
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        String J0;
        int i;
        int i2;
        mw0 mw0Var = this.e;
        qw0 qw0Var = mw0Var.R;
        if (qw0Var != null && qw0Var.a0 != null) {
            mw0Var.b("onGeolocationPermissionsShowPrompt " + str);
            boolean z = this.c;
            if (z) {
                J0 = nec.r(mw0Var.R.V);
            } else {
                J0 = hm.J0(mw0Var.getUrl(), false);
            }
            qw0 qw0Var2 = mw0Var.R;
            Activity activity = qw0Var2.a0;
            wqb wqbVar = qw0Var2.e;
            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
            if (z) {
                i = 2131752852;
            } else {
                i = 2131742505;
            }
            String a0 = nd6.a0(null, null, i, J0);
            if (z) {
                i2 = 2131752851;
            } else {
                i2 = 2131742504;
            }
            ie W = jk.W(activity, wqbVar, strArr, 2131624120, a0, nd6.a0(null, null, i2, J0), new dw0(this, callback, str, (byte) 0));
            this.a = W;
            W.show();
            return;
        }
        mw0Var.b("onGeolocationPermissionsShowPrompt: no container");
        callback.invoke(str, false, false);
    }

    @Override
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wqb wqbVar;
        String a0;
        boolean[] zArr = {false};
        qw0 qw0Var = this.e.R;
        if (qw0Var == null) {
            wqbVar = null;
        } else {
            wqbVar = qw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, this.b);
        if (this.c) {
            a0 = fh3.k(aec.t0, this.d);
        } else {
            a0 = nd6.a0(null, null, 2131742501, str);
        }
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = a0;
        ieVar.U = str2;
        alertDialog$Builder.j(nd6.M0(2131747526, null), new fw0(zArr, jsResult, (byte) 2));
        ieVar.setOnDismissListener(new gw0(zArr, jsResult, (byte) 1));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wqb wqbVar;
        String a0;
        boolean[] zArr = {false};
        qw0 qw0Var = this.e.R;
        if (qw0Var == null) {
            wqbVar = null;
        } else {
            wqbVar = qw0Var.e;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, this.b);
        if (this.c) {
            a0 = fh3.k(aec.t0, this.d);
        } else {
            a0 = nd6.a0(null, null, 2131742501, str);
        }
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = a0;
        ieVar.U = str2;
        alertDialog$Builder.g(nd6.M0(2131752538, null), new fw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.j(nd6.M0(2131747526, null), new fw0(zArr, jsResult, (byte) 1));
        ieVar.setOnDismissListener(new gw0(zArr, jsResult, (byte) 0));
        alertDialog$Builder.o();
        return true;
    }

    @Override
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wqb wqbVar;
        String a0;
        qw0 qw0Var = this.e.R;
        if (qw0Var == null) {
            wqbVar = null;
        } else {
            wqbVar = qw0Var.e;
        }
        boolean[] zArr = {false};
        Context context = this.b;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        if (this.c) {
            a0 = fh3.k(aec.t0, this.d);
        } else {
            a0 = nd6.a0(null, null, 2131742501, str);
        }
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = a0;
        ieVar.U = str2;
        gv3 gv3Var = new gv3(context, wqbVar);
        gv3Var.s0 = true;
        gv3Var.setTextSize(1, 18.0f);
        asb.X(gv3Var, brb.j5, wqbVar);
        asb.l(gv3Var, 34, brb.Oi, wqbVar);
        gv3Var.setFocusable(true);
        gv3Var.setInputType(147457);
        asb.F(gv3Var, brb.k6, brb.l6, brb.p7, wqbVar);
        gv3Var.setImeOptions(6);
        gv3Var.setBackgroundDrawable(null);
        gv3Var.setPadding(0, hm.L(6.0f), 0, hm.L(6.0f));
        gv3Var.setText(str3);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(gv3Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ieVar.a = hm.L(292.0f);
        alertDialog$Builder.g(nd6.M0(2131752538, null), new o(zArr, jsPromptResult, (byte) 26));
        alertDialog$Builder.j(nd6.M0(2131747526, null), new jf(zArr, (Object) jsPromptResult, (Object) gv3Var, (byte) 6));
        alertDialog$Builder.i(new hg(zArr, jsPromptResult, (byte) 8));
        ieVar.P = new ew0(gv3Var, (byte) 0);
        gv3Var.setOnEditorActionListener(new hw0(zArr, jsPromptResult, gv3Var, alertDialog$Builder.o(), (byte) 0));
        hm.c3(new vs0(gv3Var, (byte) 2));
        return true;
    }

    @Override
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        String J0;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ie ieVar = this.a;
        if (ieVar != null) {
            ieVar.dismiss();
            this.a = null;
        }
        mw0 mw0Var = this.e;
        if (mw0Var.R == null) {
            mw0Var.b("onPermissionRequest: no container");
            permissionRequest.deny();
            return;
        }
        mw0Var.b("onPermissionRequest " + permissionRequest);
        boolean z = this.c;
        if (z) {
            J0 = nec.r(mw0Var.R.V);
        } else {
            J0 = hm.J0(mw0Var.getUrl(), false);
        }
        String[] resources = permissionRequest.getResources();
        if (resources.length == 1) {
            String str = resources[0];
            qw0 qw0Var = mw0Var.R;
            if (qw0Var.a0 == null) {
                permissionRequest.deny();
            } else if (qw0Var.Q0 != null) {
                permissionRequest.grant(resources);
            } else {
                str.getClass();
                if (!str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                    if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                        qw0 qw0Var2 = mw0Var.R;
                        Activity activity = qw0Var2.a0;
                        wqb wqbVar = qw0Var2.e;
                        String[] strArr = {"android.permission.RECORD_AUDIO"};
                        if (z) {
                            i5 = 2131752850;
                        } else {
                            i5 = 2131742503;
                        }
                        String a0 = nd6.a0(null, null, i5, J0);
                        if (z) {
                            i6 = 2131752849;
                        } else {
                            i6 = 2131742502;
                        }
                        ie W = jk.W(activity, wqbVar, strArr, 2131624121, a0, nd6.a0(null, null, i6, J0), new bw0(this, permissionRequest, str, (byte) 0));
                        this.a = W;
                        W.show();
                        return;
                    }
                    return;
                }
                qw0 qw0Var3 = mw0Var.R;
                Activity activity2 = qw0Var3.a0;
                wqb wqbVar2 = qw0Var3.e;
                String[] strArr2 = {"android.permission.CAMERA"};
                if (z) {
                    i3 = 2131752855;
                } else {
                    i3 = 2131742507;
                }
                String a02 = nd6.a0(null, null, i3, J0);
                if (z) {
                    i4 = 2131752854;
                } else {
                    i4 = 2131742506;
                }
                ie W2 = jk.W(activity2, wqbVar2, strArr2, 2131624117, a02, nd6.a0(null, null, i4, J0), new bw0(this, permissionRequest, str, (byte) 1));
                this.a = W2;
                W2.show();
            }
        } else if (resources.length == 2) {
            if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[0]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[0])) {
                if ("android.webkit.resource.AUDIO_CAPTURE".equals(resources[1]) || "android.webkit.resource.VIDEO_CAPTURE".equals(resources[1])) {
                    qw0 qw0Var4 = mw0Var.R;
                    Activity activity3 = qw0Var4.a0;
                    wqb wqbVar3 = qw0Var4.e;
                    String[] strArr3 = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                    if (z) {
                        i = 2131752857;
                    } else {
                        i = 2131742509;
                    }
                    String a03 = nd6.a0(null, null, i, J0);
                    if (z) {
                        i2 = 2131752856;
                    } else {
                        i2 = 2131742508;
                    }
                    ie W3 = jk.W(activity3, wqbVar3, strArr3, 2131624117, a03, nd6.a0(null, null, i2, J0), new cw0(this, permissionRequest, resources, (byte) 0));
                    this.a = W3;
                    W3.show();
                }
            }
        }
    }

    @Override
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        ie ieVar = this.a;
        mw0 mw0Var = this.e;
        if (ieVar != null) {
            mw0Var.b("onPermissionRequestCanceled: dialog.dismiss");
            this.a.dismiss();
            this.a = null;
            return;
        }
        mw0Var.b("onPermissionRequestCanceled: no dialog");
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        mw0 mw0Var = this.e;
        qw0 qw0Var = mw0Var.R;
        if (qw0Var != null && qw0Var.x != null) {
            mw0Var.b("onProgressChanged " + i + "%");
            mw0Var.R.x.accept(Float.valueOf(((float) i) / 100.0f));
            return;
        }
        mw0Var.b("onProgressChanged " + i + "%: no container");
    }

    @Override
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        String str;
        mw0 mw0Var = this.e;
        HashMap hashMap = mw0Var.Q;
        if (bitmap == null) {
            str = "null";
        } else {
            str = bitmap.getWidth() + "x" + bitmap.getHeight();
        }
        mw0Var.b("onReceivedIcon favicon=".concat(str));
        if (bitmap != null && (!TextUtils.equals(mw0Var.getUrl(), mw0Var.M) || mw0Var.P == null || bitmap.getWidth() > mw0Var.P.getWidth())) {
            mw0Var.P = bitmap;
            mw0Var.M = mw0Var.getUrl();
            mw0Var.N = true;
            mw0Var.e();
        }
        Bitmap bitmap2 = (Bitmap) hashMap.get(mw0Var.getUrl());
        if (bitmap != null && (bitmap2 == null || bitmap2.getWidth() < bitmap.getWidth())) {
            hashMap.put(mw0Var.getUrl(), bitmap);
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override
    public final void onReceivedTitle(WebView webView, String str) {
        mw0 mw0Var = this.e;
        mw0Var.b("onReceivedTitle title=" + str);
        if (!mw0Var.h) {
            mw0Var.K = true;
            mw0Var.L = str;
        }
        qw0 qw0Var = mw0Var.R;
        if (qw0Var != null) {
            qw0Var.F();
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
        mw0 mw0Var = this.e;
        Activity W = hm.W(mw0Var.getContext());
        boolean z = false;
        if (W == null) {
            mw0Var.b("onShowFileChooser: no activity, false");
            return false;
        }
        qw0 qw0Var = mw0Var.R;
        if (qw0Var == null) {
            mw0Var.b("onShowFileChooser: no container, false");
            return false;
        }
        ValueCallback valueCallback2 = qw0Var.y;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        mw0Var.R.y = valueCallback;
        if (fileChooserParams.getMode() == 1) {
            z = true;
        }
        Intent createIntent = fileChooserParams.createIntent();
        if (z) {
            createIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        W.startActivityForResult(createIntent, 3000);
        mw0Var.b("onShowFileChooser: true");
        return true;
    }
}
