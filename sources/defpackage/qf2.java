package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class qf2 implements gr8 {
    public final byte a;
    public final ViewGroup b;

    public qf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                rf2 rf2Var = (rf2) viewGroup;
                FrameLayout frameLayout = rf2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                rf2Var.f = f2;
                rf2Var.b();
                return;
            default:
                ((gua) viewGroup).invalidate();
                return;
        }
    }
}
