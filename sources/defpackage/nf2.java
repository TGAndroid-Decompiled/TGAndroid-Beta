package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class nf2 implements kt8 {
    public final byte a;
    public final ViewGroup b;

    public nf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                of2 of2Var = (of2) viewGroup;
                FrameLayout frameLayout = of2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                of2Var.f = f2;
                of2Var.b();
                return;
            default:
                ((pva) viewGroup).invalidate();
                return;
        }
    }
}
