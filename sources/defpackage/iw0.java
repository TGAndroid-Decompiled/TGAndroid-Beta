package defpackage;

import android.webkit.WebView;
public final class iw0 implements WebView.FindListener {
    public final kw0 a;

    public iw0(kw0 kw0Var) {
        this.a = kw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        kw0 kw0Var = this.a;
        kw0Var.H = i;
        kw0Var.I = i2;
        Runnable runnable = kw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
