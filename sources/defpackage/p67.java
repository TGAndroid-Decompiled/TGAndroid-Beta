package defpackage;

import android.widget.PopupWindow;
public final class p67 implements PopupWindow.OnDismissListener {
    public final r67 a;

    public p67(r67 r67Var) {
        this.a = r67Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
