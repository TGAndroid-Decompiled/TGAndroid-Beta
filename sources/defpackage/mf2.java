package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class mf2 implements sr8 {
    public final byte a;
    public final ViewGroup b;

    public mf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                nf2 nf2Var = (nf2) viewGroup;
                FrameLayout frameLayout = nf2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                nf2Var.f = f2;
                nf2Var.b();
                return;
            default:
                ((vta) viewGroup).invalidate();
                return;
        }
    }
}
