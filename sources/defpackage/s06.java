package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class s06 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final t06 c;

    public s06(t06 t06Var, boolean z, View view) {
        this.c = t06Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        t06 t06Var = this.c;
        if (z) {
            t06Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(t06Var.j);
        view2.addOnLayoutChangeListener(t06Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        t06 t06Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(t06Var.j);
        view2.removeOnLayoutChangeListener(t06Var.i);
    }
}
