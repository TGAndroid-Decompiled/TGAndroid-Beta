package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class kfb extends lfb {
    public final ah3 g;
    public final float h;

    public kfb(ah3 ah3Var, float f) {
        this.g = ah3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ah3 ah3Var = this.g;
        float f2 = this.h;
        ah3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        ah3 ah3Var = this.g;
        ah3Var.post(new zg3(ah3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        ah3 ah3Var = this.g;
        ah3Var.x = true;
        ah3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            ah3Var.getLocationInWindow(iArr);
            LaunchActivity.a0((ah3Var.getWidth() / 2.0f) + iArr[0], (ah3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
