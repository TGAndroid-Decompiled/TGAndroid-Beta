package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qw0 extends WebViewClient {
    public final WebView a;
    public final rw0 b;

    public qw0(rw0 rw0Var, WebView webView) {
        this.b = rw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ewb ewbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        uw0 uw0Var = this.b.e;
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
            uw0Var.b(sb.toString());
        } else {
            uw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!am.N1(uw0Var.getContext())) {
                return true;
            }
            Context context = uw0Var.getContext();
            zw0 zw0Var = uw0Var.R;
            if (zw0Var == null) {
                ewbVar = null;
            } else {
                ewbVar = zw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = jh6.M0(2131752063, null);
            ceVar.U = am.Q2(jh6.M0(2131752064, null), -1, 0, new ct0(this, (byte) 4), null);
            alertDialog$Builder.j(jh6.M0(2131747489, null), null);
            ceVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            lf4.g(e, true);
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
