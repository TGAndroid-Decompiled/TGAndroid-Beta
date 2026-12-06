package defpackage;

import android.widget.PopupWindow;
public final class f77 implements PopupWindow.OnDismissListener {
    public final h77 a;

    public f77(h77 h77Var) {
        this.a = h77Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
