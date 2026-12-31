package defpackage;

import android.widget.PopupWindow;
public final class a67 implements PopupWindow.OnDismissListener {
    public final c67 a;

    public a67(c67 c67Var) {
        this.a = c67Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
