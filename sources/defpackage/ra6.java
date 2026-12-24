package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class ra6 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final sa6 c;

    public ra6(sa6 sa6Var, boolean z, View view) {
        this.c = sa6Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        sa6 sa6Var = this.c;
        if (z) {
            sa6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(sa6Var.j);
        view2.addOnLayoutChangeListener(sa6Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        sa6 sa6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(sa6Var.j);
        view2.removeOnLayoutChangeListener(sa6Var.i);
    }
}
