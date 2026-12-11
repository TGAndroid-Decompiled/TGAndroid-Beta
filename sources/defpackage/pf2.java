package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class pf2 implements wq8 {
    public final byte a;
    public final ViewGroup b;

    public pf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                qf2 qf2Var = (qf2) viewGroup;
                FrameLayout frameLayout = qf2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                qf2Var.f = f2;
                qf2Var.b();
                return;
            default:
                ((zta) viewGroup).invalidate();
                return;
        }
    }
}
