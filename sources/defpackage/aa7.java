package defpackage;

import android.widget.PopupWindow;
public final class aa7 implements PopupWindow.OnDismissListener {
    public final ca7 a;

    public aa7(ca7 ca7Var) {
        this.a = ca7Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
