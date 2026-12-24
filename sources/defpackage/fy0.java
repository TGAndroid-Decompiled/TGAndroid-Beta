package defpackage;

import android.webkit.WebView;
public final class fy0 implements WebView.FindListener {
    public final hy0 a;

    public fy0(hy0 hy0Var) {
        this.a = hy0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        hy0 hy0Var = this.a;
        hy0Var.K = i;
        hy0Var.L = i2;
        Runnable runnable = hy0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
