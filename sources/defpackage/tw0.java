package defpackage;

import android.webkit.WebView;
public final class tw0 implements WebView.FindListener {
    public final vw0 a;

    public tw0(vw0 vw0Var) {
        this.a = vw0Var;
    }

    @Override
    public final void onFindResultReceived(int i, int i2, boolean z) {
        vw0 vw0Var = this.a;
        vw0Var.H = i;
        vw0Var.I = i2;
        Runnable runnable = vw0Var.J;
        if (runnable != null) {
            runnable.run();
        }
    }
}
