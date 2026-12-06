package defpackage;

import android.webkit.WebView;
public final class ow0 implements WebView.FindListener {
    public final qw0 a;

    public ow0(qw0 qw0Var) {
        this.a = qw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        qw0 qw0Var = this.a;
        qw0Var.H = i;
        qw0Var.I = i2;
        Runnable runnable = qw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
