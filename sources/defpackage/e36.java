package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
public final class e36 implements View.OnAttachStateChangeListener {
    public final boolean a;
    public final View b;
    public final f36 c;

    public e36(f36 f36Var, boolean z, View view) {
        this.c = f36Var;
        this.a = z;
        this.b = view;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        boolean z = this.a;
        f36 f36Var = this.c;
        if (z) {
            f36Var.b = view.getRootView();
        }
        View view2 = this.b;
        view2.getViewTreeObserver().addOnGlobalLayoutListener(f36Var.j);
        view2.addOnLayoutChangeListener(f36Var.i);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.b;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        f36 f36Var = this.c;
        viewTreeObserver.removeOnGlobalLayoutListener(f36Var.j);
        view2.removeOnLayoutChangeListener(f36Var.i);
    }
}
