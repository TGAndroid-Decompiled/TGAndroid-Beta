package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ci2 implements hz8 {
    public final byte a;
    public final ViewGroup b;

    public ci2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                di2 di2Var = (di2) viewGroup;
                FrameLayout frameLayout = di2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                di2Var.f = f2;
                di2Var.b();
                return;
            default:
                ((e4b) viewGroup).invalidate();
                return;
        }
    }
}
