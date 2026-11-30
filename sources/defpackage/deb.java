package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class deb extends eeb {
    public final xg3 g;
    public final float h;

    public deb(xg3 xg3Var, float f) {
        this.g = xg3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xg3 xg3Var = this.g;
        float f2 = this.h;
        xg3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        xg3 xg3Var = this.g;
        xg3Var.post(new wg3(xg3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        xg3 xg3Var = this.g;
        xg3Var.x = true;
        xg3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            xg3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((xg3Var.getWidth() / 2.0f) + iArr[0], (xg3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
