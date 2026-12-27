package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class as implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public as(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((bs) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tr) obj);
                    return;
                }
                return;
            default:
                y66 y66Var = (y66) obj2;
                y66Var.m = null;
                y66Var.w((ViewGroup) obj);
                View view2 = y66Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    y66Var.L0 = null;
                }
                if (y66Var.K0 != null && (view = y66Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                y66Var.K0 = null;
                y66Var.Q();
                Runnable runnable = y66Var.p;
                if (runnable != null) {
                    runnable.run();
                    y66Var.p = null;
                    return;
                }
                return;
        }
    }
}
