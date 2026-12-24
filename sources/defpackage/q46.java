package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class q46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final r46 c;

    public q46(r46 r46Var, boolean z, View view) {
        this.c = r46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        r46 r46Var = this.c;
        if (z) {
            r46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(r46Var.j);
        view2.addOnLayoutChangeListener(r46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        r46 r46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(r46Var.j);
        view2.removeOnLayoutChangeListener(r46Var.i);
    }
}
