package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class ihb extends jhb {
    public final ni3 g;
    public final float h;

    public ihb(ni3 ni3Var, float f) {
        this.g = ni3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ni3 ni3Var = this.g;
        float f2 = this.h;
        ni3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        ni3 ni3Var = this.g;
        ni3Var.post(new mi3(ni3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        ni3 ni3Var = this.g;
        ni3Var.x = true;
        ni3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            ni3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((ni3Var.getWidth() / 2.0f) + iArr[0], (ni3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
