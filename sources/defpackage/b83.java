package defpackage;

import android.graphics.drawable.Drawable;
public final class b83 implements Drawable.Callback {
    public final byte a;
    public final c83 b;

    public b83(c83 c83Var, byte b) {
        this.a = b;
        this.b = c83Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        c83 c83Var = this.b;
        switch (b) {
            case 0:
                if (c83Var.c < 1.0f) {
                    c83Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (c83Var.c > 0.0f) {
                    c83Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
