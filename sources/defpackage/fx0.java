package defpackage;

import android.view.View;
public final class fx0 implements View.OnClickListener {
    public final byte a;
    public final by0 b;

    public fx0(by0 by0Var, byte b) {
        this.a = b;
        this.b = by0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        by0 by0Var = this.b;
        switch (b) {
            case 0:
                qw0 webView = by0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                by0Var.w();
                return;
        }
    }
}
