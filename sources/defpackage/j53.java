package defpackage;

import android.graphics.drawable.Drawable;
public final class j53 implements Drawable.Callback {
    public final byte a;
    public final k53 b;

    public j53(k53 k53Var, byte b) {
        this.a = b;
        this.b = k53Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        k53 k53Var = this.b;
        switch (b) {
            case 0:
                if (k53Var.c < 1.0f) {
                    k53Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (k53Var.c > 0.0f) {
                    k53Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
