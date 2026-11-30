package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class uz5 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final vz5 c;

    public uz5(vz5 vz5Var, boolean z, View view) {
        this.c = vz5Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        vz5 vz5Var = this.c;
        if (z) {
            vz5Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(vz5Var.j);
        view2.addOnLayoutChangeListener(vz5Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        vz5 vz5Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(vz5Var.j);
        view2.removeOnLayoutChangeListener(vz5Var.i);
    }
}
