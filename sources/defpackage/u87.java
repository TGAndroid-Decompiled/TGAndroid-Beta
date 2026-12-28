package defpackage;

import android.widget.PopupWindow;
public final class u87 implements PopupWindow.OnDismissListener {
    public final w87 a;

    public u87(w87 w87Var) {
        this.a = w87Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
