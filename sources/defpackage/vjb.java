package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class vjb extends wjb {
    public final xi3 g;
    public final float h;

    public vjb(xi3 xi3Var, float f) {
        this.g = xi3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xi3 xi3Var = this.g;
        float f2 = this.h;
        xi3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        xi3 xi3Var = this.g;
        xi3Var.post(new wi3(xi3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        xi3 xi3Var = this.g;
        xi3Var.x = true;
        xi3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            xi3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((xi3Var.getWidth() / 2.0f) + iArr[0], (xi3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
