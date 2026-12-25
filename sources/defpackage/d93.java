package defpackage;

import android.graphics.drawable.Drawable;
public final class d93 implements Drawable.Callback {
    public final byte a;
    public final e93 b;

    public d93(e93 e93Var, byte b) {
        this.a = b;
        this.b = e93Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        e93 e93Var = this.b;
        switch (b) {
            case 0:
                if (e93Var.c < 1.0f) {
                    e93Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (e93Var.c > 0.0f) {
                    e93Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
