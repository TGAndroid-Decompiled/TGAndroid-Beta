package defpackage;

import android.graphics.drawable.Drawable;
public final class m43 implements Drawable.Callback {
    public final byte a;
    public final n43 b;

    public m43(n43 n43Var, byte b) {
        this.a = b;
        this.b = n43Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                if (n43Var.c < 1.0f) {
                    n43Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (n43Var.c > 0.0f) {
                    n43Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
