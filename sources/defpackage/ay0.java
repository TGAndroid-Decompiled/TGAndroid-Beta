package defpackage;

import android.webkit.WebView;
public final class ay0 implements WebView.FindListener {
    public final cy0 a;

    public ay0(cy0 cy0Var) {
        this.a = cy0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        cy0 cy0Var = this.a;
        cy0Var.K = i;
        cy0Var.L = i2;
        Runnable runnable = cy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
