package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class snb extends tnb {
    public final jj3 g;
    public final float h;

    public snb(jj3 jj3Var, float f) {
        this.g = jj3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        jj3 jj3Var = this.g;
        float f2 = this.h;
        jj3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        jj3 jj3Var = this.g;
        jj3Var.post(new ij3(jj3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        jj3 jj3Var = this.g;
        jj3Var.x = true;
        jj3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            jj3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((jj3Var.getWidth() / 2.0f) + iArr[0], (jj3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
