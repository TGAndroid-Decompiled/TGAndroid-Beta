package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hw0 extends WebViewClient {
    public final WebView a;
    public final iw0 b;

    public hw0(iw0 iw0Var, WebView webView) {
        this.b = iw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        hvb hvbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        lw0 lw0Var = this.b.e;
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
            lw0Var.b(sb.toString());
        } else {
            lw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!pl.M1(lw0Var.getContext())) {
                return true;
            }
            Context context = lw0Var.getContext();
            pw0 pw0Var = lw0Var.R;
            if (pw0Var == null) {
                hvbVar = null;
            } else {
                hvbVar = pw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = ag6.M0(2131752061, null);
            qdVar.U = pl.P2(ag6.M0(2131752062, null), -1, 0, new ts0(this, (byte) 3), null);
            alertDialog$Builder.j(ag6.M0(2131747505, null), null);
            qdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ef4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        pw0 pw0Var = this.b.e.R;
        if (pw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = pw0.R0;
            pw0Var.E(parse, null, !pw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
