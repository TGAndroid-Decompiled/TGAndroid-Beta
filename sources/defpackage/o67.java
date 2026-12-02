package defpackage;

import android.widget.PopupWindow;
public final class o67 implements PopupWindow.OnDismissListener {
    public final q67 a;

    public o67(q67 q67Var) {
        this.a = q67Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
