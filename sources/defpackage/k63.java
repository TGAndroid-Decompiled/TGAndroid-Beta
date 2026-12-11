package defpackage;

import android.graphics.drawable.Drawable;
public final class k63 implements Drawable.Callback {
    public final byte a;
    public final l63 b;

    public k63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                if (l63Var.c < 1.0f) {
                    l63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (l63Var.c > 0.0f) {
                    l63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
