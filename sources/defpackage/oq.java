package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class oq implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public oq(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((pq) obj2).X.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((hq) obj);
                    return;
                }
                return;
            default:
                dy5 dy5Var = (dy5) obj2;
                dy5Var.m = null;
                dy5Var.w((ViewGroup) obj);
                View view2 = dy5Var.A0;
                if (view2 != null) {
                    view2.setPressed(false);
                    dy5Var.A0 = null;
                }
                if (dy5Var.z0 != null && (view = dy5Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                dy5Var.z0 = null;
                dy5Var.Q();
                Runnable runnable = dy5Var.p;
                if (runnable != null) {
                    runnable.run();
                    dy5Var.p = null;
                    return;
                }
                return;
        }
    }
}
