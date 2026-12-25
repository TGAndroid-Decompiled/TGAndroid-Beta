package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class oa6 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final pa6 c;

    public oa6(pa6 pa6Var, boolean z, View view) {
        this.c = pa6Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        pa6 pa6Var = this.c;
        if (z) {
            pa6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(pa6Var.j);
        view2.addOnLayoutChangeListener(pa6Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        pa6 pa6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(pa6Var.j);
        view2.removeOnLayoutChangeListener(pa6Var.i);
    }
}
