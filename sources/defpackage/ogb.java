package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class ogb extends pgb {
    public final th3 g;
    public final float h;

    public ogb(th3 th3Var, float f) {
        this.g = th3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        th3 th3Var = this.g;
        float f2 = this.h;
        th3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        th3 th3Var = this.g;
        th3Var.post(new sh3(th3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        th3 th3Var = this.g;
        th3Var.x = true;
        th3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            th3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((th3Var.getWidth() / 2.0f) + iArr[0], (th3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
