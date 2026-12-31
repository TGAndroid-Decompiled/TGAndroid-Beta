package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;
public final class ieb extends jeb {
    public final ii3 g;
    public final float h;

    public ieb(ii3 ii3Var, float f) {
        this.g = ii3Var;
        this.h = f;
    }

    @Override
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ii3 ii3Var = this.g;
        float f2 = this.h;
        ii3Var.c(canvas, f2, f2, pow);
    }

    @Override
    public final void e() {
        ii3 ii3Var = this.g;
        ii3Var.post(new hi3(ii3Var, (byte) 1));
    }

    @Override
    public final void f(boolean z) {
        ii3 ii3Var = this.g;
        ii3Var.x = true;
        ii3Var.invalidate();
        if (z) {
            int[] iArr = new int[2];
            ii3Var.getLocationInWindow(iArr);
            LaunchActivity.b0((ii3Var.getWidth() / 2.0f) + iArr[0], (ii3Var.getHeight() / 2.0f) + iArr[1], 1.0f);
        }
    }
}
