package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class j96 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final k96 c;

    public j96(k96 k96Var, boolean z, View view) {
        this.c = k96Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        k96 k96Var = this.c;
        if (z) {
            k96Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(k96Var.j);
        view2.addOnLayoutChangeListener(k96Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        k96 k96Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(k96Var.j);
        view2.removeOnLayoutChangeListener(k96Var.i);
    }
}
