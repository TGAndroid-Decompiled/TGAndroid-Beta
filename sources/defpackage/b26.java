package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class b26 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final c26 c;

    public b26(c26 c26Var, boolean z, View view) {
        this.c = c26Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        c26 c26Var = this.c;
        if (z) {
            c26Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(c26Var.j);
        view2.addOnLayoutChangeListener(c26Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        c26 c26Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(c26Var.j);
        view2.removeOnLayoutChangeListener(c26Var.i);
    }
}
