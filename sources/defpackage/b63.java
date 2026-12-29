package defpackage;

import android.graphics.drawable.Drawable;
public final class b63 implements Drawable.Callback {
    public final byte a;
    public final c63 b;

    public b63(c63 c63Var, byte b) {
        this.a = b;
        this.b = c63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        c63 c63Var = this.b;
        switch (b) {
            case 0:
                if (c63Var.c < 1.0f) {
                    c63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (c63Var.c > 0.0f) {
                    c63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
