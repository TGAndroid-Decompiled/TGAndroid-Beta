package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class hf2 implements ko8 {
    public final byte a;
    public final ViewGroup b;

    public hf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                if2 if2Var = (if2) viewGroup;
                FrameLayout frameLayout = if2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                if2Var.f = f2;
                if2Var.b();
                return;
            default:
                ((jra) viewGroup).invalidate();
                return;
        }
    }
}
