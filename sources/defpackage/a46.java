package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class a46 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final b46 c;

    public a46(b46 b46Var, boolean z, View view) {
        this.c = b46Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        b46 b46Var = this.c;
        if (z) {
            b46Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(b46Var.j);
        view2.addOnLayoutChangeListener(b46Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        b46 b46Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(b46Var.j);
        view2.removeOnLayoutChangeListener(b46Var.i);
    }
}
