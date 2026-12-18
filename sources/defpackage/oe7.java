package defpackage;

import android.widget.PopupWindow;
public final class oe7 implements PopupWindow.OnDismissListener {
    public final qe7 a;

    public oe7(qe7 qe7Var) {
        this.a = qe7Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
