package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cy0 extends WebViewClient {
    public final WebView a;
    public final dy0 b;

    public cy0(dy0 dy0Var, WebView webView) {
        this.b = dy0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        z6c z6cVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        gy0 gy0Var = this.b.e;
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
            gy0Var.b(sb.toString());
        } else {
            gy0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!cn.O1(gy0Var.getContext())) {
                return true;
            }
            Context context = gy0Var.getContext();
            ly0 ly0Var = gy0Var.U;
            if (ly0Var == null) {
                z6cVar = null;
            } else {
                z6cVar = ly0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
            ef efVar = alertDialog$Builder.a;
            efVar.V = uo6.M0(2131752027, null);
            efVar.X = cn.R2(uo6.M0(2131752028, null), -1, 0, new pu0(this, (byte) 5), null);
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            efVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            rk4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ly0 ly0Var = this.b.e.U;
        if (ly0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ly0.U0;
            ly0Var.E(parse, null, !ly0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
