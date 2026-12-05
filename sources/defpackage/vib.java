package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class vib extends wib {
    public final mi3 g;
    public final float h;

    public vib(mi3 mi3Var, float f) {
        this.g = mi3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        mi3 mi3Var = this.g;
        float f2 = this.h;
        mi3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        mi3 mi3Var = this.g;
        mi3Var.post(new li3(mi3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        mi3 mi3Var = this.g;
        mi3Var.x = true;
        mi3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            mi3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((mi3Var.getWidth() / 2.0f) + iArr[0], (mi3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
