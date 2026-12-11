package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class ar implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ar(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onDismiss() {
        View view;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ViewTreeObserver viewTreeObserver = ((br) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tq) obj);
                    return;
                }
                return;
            default:
                uz5 uz5Var = (uz5) obj2;
                uz5Var.m = null;
                uz5Var.w((ViewGroup) obj);
                View view2 = uz5Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    uz5Var.I0 = null;
                }
                if (uz5Var.H0 != null && (view = uz5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                uz5Var.H0 = null;
                uz5Var.Q();
                Runnable runnable = uz5Var.p;
                if (runnable != null) {
                    runnable.run();
                    uz5Var.p = null;
                    return;
                }
                return;
        }
    }
}
