package defpackage;

import android.view.View;
public final class rx0 implements View.OnClickListener {
    public final byte a;
    public final ny0 b;

    public rx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                cx0 webView = ny0Var.H.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                ny0Var.w();
                return;
        }
    }
}
