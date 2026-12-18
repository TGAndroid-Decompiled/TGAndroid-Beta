package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class ltb extends mtb {
    public final yl3 g;
    public final float h;

    public ltb(yl3 yl3Var, float f) {
        this.g = yl3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yl3 yl3Var = this.g;
        float f2 = this.h;
        yl3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        yl3 yl3Var = this.g;
        yl3Var.post(new xl3(yl3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        yl3 yl3Var = this.g;
        yl3Var.x = true;
        yl3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            yl3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((yl3Var.getWidth() / 2.0f) + iArr[0], (yl3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
