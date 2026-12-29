package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
public final class nr implements PopupWindow.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public nr(Object obj, Object obj2, byte b) {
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
                ViewTreeObserver viewTreeObserver = ((or) obj2).a0.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener((gr) obj);
                    return;
                }
                return;
            default:
                h16 h16Var = (h16) obj2;
                h16Var.m = null;
                h16Var.w((ViewGroup) obj);
                View view2 = h16Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    h16Var.L0 = null;
                }
                if (h16Var.K0 != null && (view = h16Var.f) != null) {
                    view.setOnTouchListener(null);
                }
                h16Var.K0 = null;
                h16Var.Q();
                Runnable runnable = h16Var.p;
                if (runnable != null) {
                    runnable.run();
                    h16Var.p = null;
                    return;
                }
                return;
        }
    }
}
