package defpackage;

import android.graphics.drawable.Drawable;
public final class c63 implements Drawable.Callback {
    public final byte a;
    public final d63 b;

    public c63(d63 d63Var, byte b) {
        this.a = b;
        this.b = d63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        d63 d63Var = this.b;
        switch (b) {
            case 0:
                if (d63Var.c < 1.0f) {
                    d63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (d63Var.c > 0.0f) {
                    d63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
