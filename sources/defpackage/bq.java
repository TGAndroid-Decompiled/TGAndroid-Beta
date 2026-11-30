package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class bq implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public bq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((cq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((up) obj);
                    return;
                }
                return;
            default:
                gv5 gv5Var = (gv5) obj2;
                gv5Var.m = null;
                gv5Var.w((ViewGroup) obj);
                View view2 = gv5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    gv5Var.A0 = null;
                }
                if (gv5Var.z0 != null && (view = gv5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                gv5Var.z0 = null;
                gv5Var.Q();
                Runnable runnable = gv5Var.p;
                if (runnable != null) {
                    runnable.run();
                    gv5Var.p = null;
                    return;
                }
                return;
        }
    }
}
