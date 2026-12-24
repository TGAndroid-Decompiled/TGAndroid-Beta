package defpackage;

import android.graphics.drawable.Drawable;
public final class f93 implements Drawable.Callback {
    public final byte a;
    public final g93 b;

    public f93(g93 g93Var, byte b) {
        this.a = b;
        this.b = g93Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        g93 g93Var = this.b;
        switch (b) {
            case 0:
                if (g93Var.c < 1.0f) {
                    g93Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (g93Var.c > 0.0f) {
                    g93Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
