package defpackage;

import android.view.View;
public final class gx0 implements View.OnClickListener {
    public final byte a;
    public final cy0 b;

    public gx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                sw0 webView = cy0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                cy0Var.w();
                return;
        }
    }
}
