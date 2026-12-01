package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uv0 extends WebViewClient {
    public final WebView a;
    public final vv0 b;

    public uv0(vv0 vv0Var, WebView webView) {
        this.b = vv0Var;
        this.a = webView;
    }

    @Override
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        ysb ysbVar;
        Integer valueOf;
        Boolean valueOf2;
        int i = Build.VERSION.SDK_INT;
        yv0 yv0Var = this.b.e;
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
            yv0Var.b(sb.toString());
        } else {
            yv0Var.b("newWebView.onRenderProcessGone");
        }
        try {
            if (!gl.L1(yv0Var.getContext())) {
                return true;
            }
            Context context = yv0Var.getContext();
            cw0 cw0Var = yv0Var.R;
            if (cw0Var == null) {
                ysbVar = null;
            } else {
                ysbVar = cw0Var.e;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = ve6.M0(2131752061, null);
            hdVar.U = gl.O2(ve6.M0(2131752062, null), -1, 0, new gs0(this, (byte) 3), null);
            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
            hdVar.setOnDismissListener(new o1(this, (byte) 8));
            alertDialog$Builder.o();
            return true;
        } catch (Exception e) {
            ae4.g(e, true);
            return false;
        }
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        cw0 cw0Var = this.b.e.R;
        if (cw0Var != null) {
            Uri parse = Uri.parse(str);
            boolean z = cw0.R0;
            cw0Var.E(parse, null, !cw0Var.p0, false, false);
            this.a.destroy();
        }
        return true;
    }
}
