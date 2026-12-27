package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class gvb extends hvb {
    public final wm3 g;
    public final float h;

    public gvb(wm3 wm3Var, float f) {
        this.g = wm3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        wm3 wm3Var = this.g;
        float f2 = this.h;
        wm3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        wm3 wm3Var = this.g;
        wm3Var.post(new vm3(wm3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        wm3 wm3Var = this.g;
        wm3Var.x = true;
        wm3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            wm3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((wm3Var.getWidth() / 2.0f) + iArr[0], (wm3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
