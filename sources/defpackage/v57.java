package defpackage;

import android.widget.PopupWindow;
public final class v57 implements PopupWindow.OnDismissListener {
    public final x57 a;

    public v57(x57 x57Var) {
        this.a = x57Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
