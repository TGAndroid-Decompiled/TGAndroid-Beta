package defpackage;

import android.widget.PopupWindow;
public final class n67 implements PopupWindow.OnDismissListener {
    public final p67 a;

    public n67(p67 p67Var) {
        this.a = p67Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
