package defpackage;

import android.widget.PopupWindow;
public final class j87 implements PopupWindow.OnDismissListener {
    public final l87 a;

    public j87(l87 l87Var) {
        this.a = l87Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
