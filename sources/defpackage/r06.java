package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class r06 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final s06 c;

    public r06(s06 s06Var, boolean z, View view) {
        this.c = s06Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        s06 s06Var = this.c;
        if (z) {
            s06Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(s06Var.j);
        view2.addOnLayoutChangeListener(s06Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        s06 s06Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(s06Var.j);
        view2.removeOnLayoutChangeListener(s06Var.i);
    }
}
