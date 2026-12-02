package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class m16 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final n16 c;

    public m16(n16 n16Var, boolean z, View view) {
        this.c = n16Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        n16 n16Var = this.c;
        if (z) {
            n16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(n16Var.j);
        view2.addOnLayoutChangeListener(n16Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        n16 n16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(n16Var.j);
        view2.removeOnLayoutChangeListener(n16Var.i);
    }
}
