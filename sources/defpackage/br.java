package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class br implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public br(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((cr) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((uq) obj);
                    return;
                }
                return;
            default:
                s06 s06Var = (s06) obj2;
                s06Var.m = null;
                s06Var.w((ViewGroup) obj);
                View view2 = s06Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    s06Var.I0 = null;
                }
                if (s06Var.H0 != null && (view = s06Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                s06Var.H0 = null;
                s06Var.Q();
                Runnable runnable = s06Var.p;
                if (runnable != null) {
                    runnable.run();
                    s06Var.p = null;
                    return;
                }
                return;
        }
    }
}
