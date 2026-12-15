package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class rlb extends slb {
    public final kj3 g;
    public final float h;

    public rlb(kj3 kj3Var, float f) {
        this.g = kj3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        kj3 kj3Var = this.g;
        float f2 = this.h;
        kj3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        kj3 kj3Var = this.g;
        kj3Var.post(new jj3(kj3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        kj3 kj3Var = this.g;
        kj3Var.x = true;
        kj3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            kj3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((kj3Var.getWidth() / 2.0f) + iArr[0], (kj3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
