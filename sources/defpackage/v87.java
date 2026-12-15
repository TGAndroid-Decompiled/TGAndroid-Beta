package defpackage;

import android.widget.PopupWindow;
public final class v87 implements PopupWindow.OnDismissListener {
    public final x87 a;

    public v87(x87 x87Var) {
        this.a = x87Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
