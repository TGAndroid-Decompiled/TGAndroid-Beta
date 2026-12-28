package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class rjb extends sjb {
    public final yj3 g;
    public final float h;

    public rjb(yj3 yj3Var, float f) {
        this.g = yj3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yj3 yj3Var = this.g;
        float f2 = this.h;
        yj3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        yj3 yj3Var = this.g;
        yj3Var.post(new xj3(yj3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        yj3 yj3Var = this.g;
        yj3Var.x = true;
        yj3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            yj3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((yj3Var.getWidth() / 2.0f) + iArr[0], (yj3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
