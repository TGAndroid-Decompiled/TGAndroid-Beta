package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class nq implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public nq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((oq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((gq) obj);
                    return;
                }
                return;
            default:
                by5 by5Var = (by5) obj2;
                by5Var.m = null;
                by5Var.w((ViewGroup) obj);
                View view2 = by5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    by5Var.A0 = null;
                }
                if (by5Var.z0 != null && (view = by5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                by5Var.z0 = null;
                by5Var.Q();
                Runnable runnable = by5Var.p;
                if (runnable != null) {
                    runnable.run();
                    by5Var.p = null;
                    return;
                }
                return;
        }
    }
}
