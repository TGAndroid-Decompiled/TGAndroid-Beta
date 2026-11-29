package defpackage;

import android.widget.PopupWindow;
public final class o47 implements PopupWindow.OnDismissListener {
    public final q47 a;

    public o47(q47 q47Var) {
        this.a = q47Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
