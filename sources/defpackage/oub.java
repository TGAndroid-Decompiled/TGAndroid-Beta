package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class oub extends pub {
    public final bn3 g;
    public final float h;

    public oub(bn3 bn3Var, float f) {
        this.g = bn3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        bn3 bn3Var = this.g;
        float f2 = this.h;
        bn3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        bn3 bn3Var = this.g;
        bn3Var.post(new an3(bn3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        bn3 bn3Var = this.g;
        bn3Var.x = true;
        bn3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            bn3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((bn3Var.getWidth() / 2.0f) + iArr[0], (bn3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
