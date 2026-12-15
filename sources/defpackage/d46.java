package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class d46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final e46 c;

    public d46(e46 e46Var, boolean z, View view) {
        this.c = e46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        e46 e46Var = this.c;
        if (z) {
            e46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(e46Var.j);
        view2.addOnLayoutChangeListener(e46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        e46 e46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(e46Var.j);
        view2.removeOnLayoutChangeListener(e46Var.i);
    }
}
