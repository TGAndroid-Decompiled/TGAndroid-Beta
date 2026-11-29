package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class meb extends neb {
    public final xh3 g;
    public final float h;

    public meb(xh3 xh3Var, float f) {
        this.g = xh3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xh3 xh3Var = this.g;
        float f2 = this.h;
        xh3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        xh3 xh3Var = this.g;
        xh3Var.post(new wh3(xh3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        xh3 xh3Var = this.g;
        xh3Var.x = true;
        xh3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            xh3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((xh3Var.getWidth() / 2.0f) + iArr[0], (xh3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
