package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class ji5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final li5 b;

    public ji5(li5 li5Var, FrameLayout frameLayout) {
        this.b = li5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        li5 li5Var = this.b;
        bj1 bj1Var = li5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) li5Var.D0(li5Var.a0);
            li5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new og5(this, (byte) 6));
    }
}
