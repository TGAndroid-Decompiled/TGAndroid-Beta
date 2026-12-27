package defpackage;

import android.widget.PopupWindow;
public final class sf7 implements PopupWindow.OnDismissListener {
    public final uf7 a;

    public sf7(uf7 uf7Var) {
        this.a = uf7Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
