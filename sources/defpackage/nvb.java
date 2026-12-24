package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class nvb extends ovb {
    public final dn3 g;
    public final float h;

    public nvb(dn3 dn3Var, float f) {
        this.g = dn3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        dn3 dn3Var = this.g;
        float f2 = this.h;
        dn3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        dn3 dn3Var = this.g;
        dn3Var.post(new cn3(dn3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        dn3 dn3Var = this.g;
        dn3Var.x = true;
        dn3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            dn3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((dn3Var.getWidth() / 2.0f) + iArr[0], (dn3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
