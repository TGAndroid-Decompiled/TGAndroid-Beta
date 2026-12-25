package defpackage;

import android.widget.PopupWindow;
public final class mf7 implements PopupWindow.OnDismissListener {
    public final of7 a;

    public mf7(of7 of7Var) {
        this.a = of7Var;
    }

    @Override
    public final void onDismiss() {
        this.a.c();
    }
}
