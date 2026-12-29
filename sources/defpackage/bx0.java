package defpackage;

import android.webkit.WebView;
public final class bx0 implements WebView.FindListener {
    public final dx0 a;

    public bx0(dx0 dx0Var) {
        this.a = dx0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        dx0 dx0Var = this.a;
        dx0Var.K = i;
        dx0Var.L = i2;
        Runnable runnable = dx0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
