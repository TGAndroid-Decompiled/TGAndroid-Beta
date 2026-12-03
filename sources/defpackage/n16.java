package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class n16 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final o16 c;

    public n16(o16 o16Var, boolean z, View view) {
        this.c = o16Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        o16 o16Var = this.c;
        if (z) {
            o16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(o16Var.j);
        view2.addOnLayoutChangeListener(o16Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        o16 o16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(o16Var.j);
        view2.removeOnLayoutChangeListener(o16Var.i);
    }
}
