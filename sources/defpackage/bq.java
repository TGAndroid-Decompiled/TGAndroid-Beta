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
                jw5 jw5Var = (jw5) obj2;
                jw5Var.m = null;
                jw5Var.w((ViewGroup) obj);
                View view2 = jw5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    jw5Var.A0 = null;
                }
                if (jw5Var.z0 != null && (view = jw5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                jw5Var.z0 = null;
                jw5Var.Q();
                Runnable runnable = jw5Var.p;
                if (runnable != null) {
                    runnable.run();
                    jw5Var.p = null;
                    return;
                }
                return;
        }
    }
}
