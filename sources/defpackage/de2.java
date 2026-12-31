package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class de2 implements mo8 {
    public final byte a;
    public final ViewGroup b;

    public de2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ee2 ee2Var = (ee2) viewGroup;
                FrameLayout frameLayout = ee2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                ee2Var.f = f2;
                ee2Var.b();
                return;
            default:
                ((yoa) viewGroup).invalidate();
                return;
        }
    }
}
