package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class hn5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final jn5 b;

    public hn5(jn5 jn5Var, FrameLayout frameLayout) {
        this.b = jn5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        jn5 jn5Var = this.b;
        vj1 vj1Var = jn5Var.D0;
        if (vj1Var == null) {
            vj1Var = (vj1) jn5Var.K0(jn5Var.d0);
            jn5Var.D0 = vj1Var;
        }
        vj1Var.f.setOnClickListener(new ck5(this, (byte) 7));
    }
}
