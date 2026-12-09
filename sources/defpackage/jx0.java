package defpackage;

import android.view.View;
public final class jx0 implements View.OnClickListener {
    public final byte a;
    public final fy0 b;

    public jx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                vw0 webView = fy0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                fy0Var.w();
                return;
        }
    }
}
