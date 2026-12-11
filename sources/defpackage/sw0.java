package defpackage;

import android.webkit.WebView;
public final class sw0 implements WebView.FindListener {
    public final uw0 a;

    public sw0(uw0 uw0Var) {
        this.a = uw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        uw0 uw0Var = this.a;
        uw0Var.H = i;
        uw0Var.I = i2;
        Runnable runnable = uw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
