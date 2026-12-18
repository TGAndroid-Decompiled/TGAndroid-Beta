package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class bh2 implements ty8 {
    public final byte a;
    public final ViewGroup b;

    public bh2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ch2 ch2Var = (ch2) viewGroup;
                FrameLayout frameLayout = ch2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                ch2Var.f = f2;
                ch2Var.b();
                return;
            default:
                ((i3b) viewGroup).invalidate();
                return;
        }
    }
}
