package defpackage;

import android.widget.PopupWindow;
public final class u37 implements PopupWindow.OnDismissListener {
    public final w37 a;

    public u37(w37 w37Var) {
        this.a = w37Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
