package defpackage;

import android.webkit.WebView;
public final class ey0 implements WebView.FindListener {
    public final gy0 a;

    public ey0(gy0 gy0Var) {
        this.a = gy0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        gy0 gy0Var = this.a;
        gy0Var.K = i;
        gy0Var.L = i2;
        Runnable runnable = gy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
