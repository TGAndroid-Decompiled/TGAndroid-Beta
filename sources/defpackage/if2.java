package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class if2 implements lo8 {
    public final byte a;
    public final ViewGroup b;

    public if2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                jf2 jf2Var = (jf2) viewGroup;
                FrameLayout frameLayout = jf2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                jf2Var.f = f2;
                jf2Var.b();
                return;
            default:
                ((kra) viewGroup).invalidate();
                return;
        }
    }
}
