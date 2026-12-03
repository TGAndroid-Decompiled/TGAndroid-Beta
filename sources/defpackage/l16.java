package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class l16 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final m16 c;

    public l16(m16 m16Var, boolean z, View view) {
        this.c = m16Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        m16 m16Var = this.c;
        if (z) {
            m16Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(m16Var.j);
        view2.addOnLayoutChangeListener(m16Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        m16 m16Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(m16Var.j);
        view2.removeOnLayoutChangeListener(m16Var.i);
    }
}
