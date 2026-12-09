package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rw0 extends WebViewClient {
    public final WebView a;
    public final sw0 b;

    public rw0(sw0 sw0Var, WebView webView) {
        this.b = sw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        iwb iwbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        vw0 vw0Var = this.b.e;
        if (i >= 26) {
            StringBuilder sb = new StringBuilder("newWebView.onRenderProcessGone priority=");
            if (renderProcessGoneDetail == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit());
            }
            sb.append(valueOf);
            sb.append(" didCrash=");
            if (renderProcessGoneDetail == null) {
                valueOf2 = null;
            } else {
                valueOf2 = Boolean.valueOf(renderProcessGoneDetail.didCrash());
            }
            sb.append(valueOf2);
            vw0Var.b(sb.toString());
        } else {
            vw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!bm.N1(vw0Var.getContext())) {
                return true;
            }
            Context context = vw0Var.getContext();
            zw0 zw0Var = vw0Var.R;
            if (zw0Var == null) {
                iwbVar = null;
            } else {
                iwbVar = zw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = kh6.M0(2131752062, null);
            deVar.U = bm.Q2(kh6.M0(2131752063, null), -1, 0, new ct0(this, (byte) 5), null);
            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            mf4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zw0 zw0Var = this.b.e.R;
        if (zw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = zw0.R0;
            zw0Var.E(parse, null, !zw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
