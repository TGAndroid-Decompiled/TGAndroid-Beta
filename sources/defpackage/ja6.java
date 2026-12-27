package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class ja6 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final ka6 c;

    public ja6(ka6 ka6Var, boolean z, View view) {
        this.c = ka6Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        ka6 ka6Var = this.c;
        if (z) {
            ka6Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(ka6Var.j);
        view2.addOnLayoutChangeListener(ka6Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        ka6 ka6Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(ka6Var.j);
        view2.removeOnLayoutChangeListener(ka6Var.i);
    }
}
