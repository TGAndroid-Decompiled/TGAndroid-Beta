package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ue2 implements wn8 {
    public final byte a;
    public final ViewGroup b;

    public ue2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ve2 ve2Var = (ve2) viewGroup;
                FrameLayout frameLayout = ve2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                ve2Var.f = f2;
                ve2Var.b();
                return;
            default:
                ((uqa) viewGroup).invalidate();
                return;
        }
    }
}
