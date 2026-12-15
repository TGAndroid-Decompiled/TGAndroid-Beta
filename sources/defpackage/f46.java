package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class f46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final g46 c;

    public f46(g46 g46Var, boolean z, View view) {
        this.c = g46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        g46 g46Var = this.c;
        if (z) {
            g46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(g46Var.j);
        view2.addOnLayoutChangeListener(g46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        g46 g46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(g46Var.j);
        view2.removeOnLayoutChangeListener(g46Var.i);
    }
}
