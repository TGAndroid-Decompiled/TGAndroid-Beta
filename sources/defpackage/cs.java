package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class cs implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cs(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((ds) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((vr) obj);
                    return;
                }
                return;
            default:
                d76 d76Var = (d76) obj2;
                d76Var.m = null;
                d76Var.w((ViewGroup) obj);
                View view2 = d76Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    d76Var.L0 = null;
                }
                if (d76Var.K0 != null && (view = d76Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                d76Var.K0 = null;
                d76Var.Q();
                Runnable runnable = d76Var.p;
                if (runnable != null) {
                    runnable.run();
                    d76Var.p = null;
                    return;
                }
                return;
        }
    }
}
