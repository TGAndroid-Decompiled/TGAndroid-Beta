package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ei2 implements g09 {
    public final byte a;
    public final ViewGroup b;

    public ei2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                fi2 fi2Var = (fi2) viewGroup;
                FrameLayout frameLayout = fi2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                fi2Var.f = f2;
                fi2Var.b();
                return;
            default:
                ((e5b) viewGroup).invalidate();
                return;
        }
    }
}
