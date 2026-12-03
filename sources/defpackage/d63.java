package defpackage;

import android.graphics.drawable.Drawable;
public final class d63 implements Drawable.Callback {
    public final byte a;
    public final e63 b;

    public d63(e63 e63Var, byte b) {
        this.a = b;
        this.b = e63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        e63 e63Var = this.b;
        switch (b) {
            case 0:
                if (e63Var.c < 1.0f) {
                    e63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (e63Var.c > 0.0f) {
                    e63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
