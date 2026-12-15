package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class c46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final d46 c;

    public c46(d46 d46Var, boolean z, View view) {
        this.c = d46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        d46 d46Var = this.c;
        if (z) {
            d46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(d46Var.j);
        view2.addOnLayoutChangeListener(d46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        d46 d46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(d46Var.j);
        view2.removeOnLayoutChangeListener(d46Var.i);
    }
}
