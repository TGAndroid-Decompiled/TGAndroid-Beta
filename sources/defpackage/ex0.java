package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ex0 extends WebViewClient {
    public final WebView a;
    public final fx0 b;

    public ex0(fx0 fx0Var, WebView webView) {
        this.b = fx0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        f6c f6cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        ix0 ix0Var = this.b.e;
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
            ix0Var.b(sb.toString());
        } else {
            ix0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!cm.N1(ix0Var.getContext())) {
                return true;
            }
            Context context = ix0Var.getContext();
            nx0 nx0Var = ix0Var.U;
            if (nx0Var == null) {
                f6cVar = null;
            } else {
                f6cVar = nx0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = on6.M0(2131752063, null);
            eeVar.X = cm.Q2(on6.M0(2131752064, null), -1, 0, new rt0(this, (byte) 3), null);
            alertDialog$Builder.j(on6.M0(2131747437, null), null);
            eeVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            pj4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        nx0 nx0Var = this.b.e.U;
        if (nx0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = nx0.U0;
            nx0Var.E(parse, null, !nx0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
