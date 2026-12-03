package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gw0 extends WebViewClient {
    public final WebView a;
    public final hw0 b;

    public gw0(hw0 hw0Var, WebView webView) {
        this.b = hw0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        rtb rtbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        kw0 kw0Var = this.b.e;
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
            kw0Var.b(sb.toString());
        } else {
            kw0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!ol.L1(kw0Var.getContext())) {
                return true;
            }
            Context context = kw0Var.getContext();
            ow0 ow0Var = kw0Var.R;
            if (ow0Var == null) {
                rtbVar = null;
            } else {
                rtbVar = ow0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = of6.M0(2131752061, null);
            pdVar.U = ol.O2(of6.M0(2131752062, null), -1, 0, new ss0(this, (byte) 3), null);
            alertDialog$Builder.j(of6.M0(2131747545, null), null);
            pdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ue4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        ow0 ow0Var = this.b.e.R;
        if (ow0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = ow0.R0;
            ow0Var.E(parse, null, !ow0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
