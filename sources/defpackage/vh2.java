package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class vh2 implements c09 {
    public final byte a;
    public final ViewGroup b;

    public vh2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                wh2 wh2Var = (wh2) viewGroup;
                FrameLayout frameLayout = wh2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                wh2Var.f = f2;
                wh2Var.b();
                return;
            default:
                ((w4b) viewGroup).invalidate();
                return;
        }
    }
}
