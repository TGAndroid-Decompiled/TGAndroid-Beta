package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class aq implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public aq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((bq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((tp) obj);
                    return;
                }
                return;
            default:
                ix5 ix5Var = (ix5) obj2;
                ix5Var.m = null;
                ix5Var.w((ViewGroup) obj);
                View view2 = ix5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    ix5Var.A0 = null;
                }
                if (ix5Var.z0 != null && (view = ix5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                ix5Var.z0 = null;
                ix5Var.Q();
                Runnable runnable = ix5Var.p;
                if (runnable != null) {
                    runnable.run();
                    ix5Var.p = null;
                    return;
                }
                return;
        }
    }
}
