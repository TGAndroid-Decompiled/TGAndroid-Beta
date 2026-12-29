package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class mlb extends nlb {
    public final zj3 g;
    public final float h;

    public mlb(zj3 zj3Var, float f) {
        this.g = zj3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        zj3 zj3Var = this.g;
        float f2 = this.h;
        zj3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        zj3 zj3Var = this.g;
        zj3Var.post(new yj3(zj3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        zj3 zj3Var = this.g;
        zj3Var.x = true;
        zj3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            zj3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((zj3Var.getWidth() / 2.0f) + iArr[0], (zj3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
