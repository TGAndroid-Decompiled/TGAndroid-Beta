package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class mz5 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final nz5 c;

    public mz5(nz5 nz5Var, boolean z, View view) {
        this.c = nz5Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        nz5 nz5Var = this.c;
        if (z) {
            nz5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(nz5Var.j);
        view2.addOnLayoutChangeListener(nz5Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        nz5 nz5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(nz5Var.j);
        view2.removeOnLayoutChangeListener(nz5Var.i);
    }
}
