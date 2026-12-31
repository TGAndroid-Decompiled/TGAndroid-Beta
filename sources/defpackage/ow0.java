package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ow0 extends WebViewClient {
    public final WebView a;
    public final pw0 b;

    public ow0(pw0 pw0Var, WebView webView) {
        this.b = pw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wue wueVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        sw0 sw0Var = this.b.e;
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
            sw0Var.b(sb.toString());
        } else {
            sw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!pm.O1(sw0Var.getContext())) {
                return true;
            }
            Context context = sw0Var.getContext();
            ww0 ww0Var = sw0Var.U;
            if (ww0Var == null) {
                wueVar = null;
            } else {
                wueVar = ww0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = rf6.M0(2131752027, null);
            bfVar.X = pm.S2(rf6.M0(2131752028, null), -1, 0, new ct0(this, (byte) 5), null);
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            bfVar.setOnDismissListener(new n1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            qe4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ww0 ww0Var = this.b.e.U;
        if (ww0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ww0.U0;
            ww0Var.E(parse, null, !ww0Var.s0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
