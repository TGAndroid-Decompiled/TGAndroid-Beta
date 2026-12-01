package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class bf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final df5 b;

    public bf5(df5 df5Var, FrameLayout frameLayout) {
        this.b = df5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        df5 df5Var = this.b;
        di1 di1Var = df5Var.A0;
        if (di1Var == null) {
            di1Var = (di1) df5Var.B0(df5Var.a0);
            df5Var.A0 = di1Var;
        }
        di1Var.f.setOnClickListener(new sd5(this, (byte) 4));
    }
}
