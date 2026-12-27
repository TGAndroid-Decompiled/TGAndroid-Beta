package defpackage;

import android.view.View;
public final class ry0 implements View.OnClickListener {
    public final byte a;
    public final nz0 b;

    public ry0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                cy0 webView = nz0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                nz0Var.w();
                return;
        }
    }
}
