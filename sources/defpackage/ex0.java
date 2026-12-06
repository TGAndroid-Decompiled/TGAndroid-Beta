package defpackage;

import android.view.View;
public final class ex0 implements View.OnClickListener {
    public final byte a;
    public final ay0 b;

    public ex0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                qw0 webView = ay0Var.E.getWebView();
                if (webView != null) {
                    webView.reload();
                    return;
                }
                return;
            default:
                ay0Var.w();
                return;
        }
    }
}
