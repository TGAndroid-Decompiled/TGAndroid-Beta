package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class ry5 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final sy5 c;

    public ry5(sy5 sy5Var, boolean z, View view) {
        this.c = sy5Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        sy5 sy5Var = this.c;
        if (z) {
            sy5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(sy5Var.j);
        view2.addOnLayoutChangeListener(sy5Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        sy5 sy5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(sy5Var.j);
        view2.removeOnLayoutChangeListener(sy5Var.i);
    }
}
