package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class g36 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final h36 c;

    public g36(h36 h36Var, boolean z, View view) {
        this.c = h36Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        h36 h36Var = this.c;
        if (z) {
            h36Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(h36Var.j);
        view2.addOnLayoutChangeListener(h36Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        h36 h36Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(h36Var.j);
        view2.removeOnLayoutChangeListener(h36Var.i);
    }
}
