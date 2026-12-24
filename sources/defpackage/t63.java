package defpackage;

import android.graphics.drawable.Drawable;
public final class t63 implements Drawable.Callback {
    public final byte a;
    public final u63 b;

    public t63(u63 u63Var, byte b) {
        this.a = b;
        this.b = u63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        u63 u63Var = this.b;
        switch (b) {
            case 0:
                if (u63Var.c < 1.0f) {
                    u63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (u63Var.c > 0.0f) {
                    u63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
