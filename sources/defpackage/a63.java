package defpackage;

import android.graphics.drawable.Drawable;
public final class a63 implements Drawable.Callback {
    public final byte a;
    public final b63 b;

    public a63(b63 b63Var, byte b) {
        this.a = b;
        this.b = b63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        b63 b63Var = this.b;
        switch (b) {
            case 0:
                if (b63Var.c < 1.0f) {
                    b63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (b63Var.c > 0.0f) {
                    b63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
