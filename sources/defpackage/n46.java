package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class n46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final o46 c;

    public n46(o46 o46Var, boolean z, View view) {
        this.c = o46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        o46 o46Var = this.c;
        if (z) {
            o46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(o46Var.j);
        view2.addOnLayoutChangeListener(o46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        o46 o46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(o46Var.j);
        view2.removeOnLayoutChangeListener(o46Var.i);
    }
}
