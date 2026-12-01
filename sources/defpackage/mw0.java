package defpackage;

import android.view.View;
public final class mw0 implements View.OnClickListener {
    public final byte a;
    public final ix0 b;

    public mw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                yv0 webView = ix0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                ix0Var.w();
                return;
        }
    }
}
