package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mw0 extends WebViewClient {
    public final WebView a;
    public final nw0 b;

    public mw0(nw0 nw0Var, WebView webView) {
        this.b = nw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        k0c k0cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        qw0 qw0Var = this.b.e;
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
            qw0Var.b(sb.toString());
        } else {
            qw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!bm.O1(qw0Var.getContext())) {
                return true;
            }
            Context context = qw0Var.getContext();
            vw0 vw0Var = qw0Var.R;
            if (vw0Var == null) {
                k0cVar = null;
            } else {
                k0cVar = vw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
            de deVar = alertDialog$Builder.a;
            deVar.S = wi6.M0(2131752060, null);
            deVar.U = bm.R2(wi6.M0(2131752061, null), -1, 0, new ys0(this, (byte) 4), null);
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
            deVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            zf4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        vw0 vw0Var = this.b.e.R;
        if (vw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = vw0.R0;
            vw0Var.E(parse, null, !vw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
