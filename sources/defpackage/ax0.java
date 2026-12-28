package defpackage;

import android.webkit.WebView;
public final class ax0 implements WebView.FindListener {
    public final cx0 a;

    public ax0(cx0 cx0Var) {
        this.a = cx0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        cx0 cx0Var = this.a;
        cx0Var.K = i;
        cx0Var.L = i2;
        Runnable runnable = cx0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
