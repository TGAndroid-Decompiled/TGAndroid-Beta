package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class m46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final n46 c;

    public m46(n46 n46Var, boolean z, View view) {
        this.c = n46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        n46 n46Var = this.c;
        if (z) {
            n46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(n46Var.j);
        view2.addOnLayoutChangeListener(n46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        n46 n46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(n46Var.j);
        view2.removeOnLayoutChangeListener(n46Var.i);
    }
}
