package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dy0 extends WebViewClient {
    public final WebView a;
    public final ey0 b;

    public dy0(ey0 ey0Var, WebView webView) {
        this.b = ey0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        h8c h8cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        hy0 hy0Var = this.b.e;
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
            hy0Var.b(sb.toString());
        } else {
            hy0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!cn.O1(hy0Var.getContext())) {
                return true;
            }
            Context context = hy0Var.getContext();
            my0 my0Var = hy0Var.U;
            if (my0Var == null) {
                h8cVar = null;
            } else {
                h8cVar = my0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
            ef efVar = alertDialog$Builder.a;
            efVar.V = xo6.M0(2131752027, null);
            efVar.X = cn.R2(xo6.M0(2131752028, null), -1, 0, new qu0(this, (byte) 5), null);
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            efVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            tk4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        my0 my0Var = this.b.e.U;
        if (my0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = my0.U0;
            my0Var.E(parse, null, !my0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
