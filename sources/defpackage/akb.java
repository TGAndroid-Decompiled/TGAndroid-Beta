package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class akb extends bkb {
    public final yi3 g;
    public final float h;

    public akb(yi3 yi3Var, float f) {
        this.g = yi3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yi3 yi3Var = this.g;
        float f2 = this.h;
        yi3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        yi3 yi3Var = this.g;
        yi3Var.post(new xi3(yi3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        yi3 yi3Var = this.g;
        yi3Var.x = true;
        yi3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            yi3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((yi3Var.getWidth() / 2.0f) + iArr[0], (yi3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
