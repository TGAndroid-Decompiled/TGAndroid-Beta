package defpackage;

import android.webkit.WebView;
public final class jw0 implements WebView.FindListener {
    public final lw0 a;

    public jw0(lw0 lw0Var) {
        this.a = lw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        lw0 lw0Var = this.a;
        lw0Var.H = i;
        lw0Var.I = i2;
        Runnable runnable = lw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
