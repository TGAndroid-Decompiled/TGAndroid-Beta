package defpackage;

import android.graphics.drawable.Drawable;
public final class g63 implements Drawable.Callback {
    public final byte a;
    public final h63 b;

    public g63(h63 h63Var, byte b) {
        this.a = b;
        this.b = h63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        h63 h63Var = this.b;
        switch (b) {
            case 0:
                if (h63Var.c < 1.0f) {
                    h63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (h63Var.c > 0.0f) {
                    h63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
