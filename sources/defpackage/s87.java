package defpackage;

import android.widget.PopupWindow;
public final class s87 implements PopupWindow.OnDismissListener {
    public final u87 a;

    public s87(u87 u87Var) {
        this.a = u87Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
