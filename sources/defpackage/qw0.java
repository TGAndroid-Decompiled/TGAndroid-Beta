package defpackage;

import android.webkit.WebView;
public final class qw0 implements WebView.FindListener {
    public final sw0 a;

    public qw0(sw0 sw0Var) {
        this.a = sw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        sw0 sw0Var = this.a;
        sw0Var.K = i;
        sw0Var.L = i2;
        Runnable runnable = sw0Var.M;
        if (runnable != null) {
            runnable.run();
        }
    }
}
