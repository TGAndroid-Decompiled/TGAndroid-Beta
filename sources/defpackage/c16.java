package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class c16 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final d16 c;

    public c16(d16 d16Var, boolean z, View view) {
        this.c = d16Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        d16 d16Var = this.c;
        if (z) {
            d16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(d16Var.j);
        view2.addOnLayoutChangeListener(d16Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        d16 d16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(d16Var.j);
        view2.removeOnLayoutChangeListener(d16Var.i);
    }
}
