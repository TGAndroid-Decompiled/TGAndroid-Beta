package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ae2 implements qm8 {
    public final byte a;
    public final ViewGroup b;

    public ae2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                be2 be2Var = (be2) viewGroup;
                FrameLayout frameLayout = be2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                be2Var.f = f2;
                be2Var.b();
                return;
            default:
                ((mpa) viewGroup).invalidate();
                return;
        }
    }
}
