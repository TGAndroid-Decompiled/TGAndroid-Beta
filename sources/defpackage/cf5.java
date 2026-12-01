package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class cf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final ef5 b;

    public cf5(ef5 ef5Var, FrameLayout frameLayout) {
        this.b = ef5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ef5 ef5Var = this.b;
        di1 di1Var = ef5Var.A0;
        if (di1Var == null) {
            di1Var = (di1) ef5Var.B0(ef5Var.a0);
            ef5Var.A0 = di1Var;
        }
        di1Var.f.setOnClickListener(new td5(this, (byte) 4));
    }
}
