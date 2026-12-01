package defpackage;

import android.widget.PopupWindow;
public final class u57 implements PopupWindow.OnDismissListener {
    public final w57 a;

    public u57(w57 w57Var) {
        this.a = w57Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
