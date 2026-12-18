package defpackage;

import android.webkit.WebView;
public final class gx0 implements WebView.FindListener {
    public final ix0 a;

    public gx0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        ix0 ix0Var = this.a;
        ix0Var.K = i;
        ix0Var.L = i2;
        Runnable runnable = ix0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
