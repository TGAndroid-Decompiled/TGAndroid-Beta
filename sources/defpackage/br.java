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
                t06 t06Var = (t06) obj2;
                t06Var.m = null;
                t06Var.w((ViewGroup) obj);
                View view2 = t06Var.I0;
                if (view2 != null) {
                    view2.setPressed(false);
                    t06Var.I0 = null;
                }
                if (t06Var.H0 != null && (view = t06Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                t06Var.H0 = null;
                t06Var.Q();
                Runnable runnable = t06Var.p;
                if (runnable != null) {
                    runnable.run();
                    t06Var.p = null;
                    return;
                }
                return;
        }
    }
}
