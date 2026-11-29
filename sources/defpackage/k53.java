package defpackage;

import android.graphics.drawable.Drawable;
public final class k53 implements Drawable.Callback {
    public final byte a;
    public final l53 b;

    public k53(l53 l53Var, byte b) {
        this.a = b;
        this.b = l53Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                if (l53Var.c < 1.0f) {
                    l53Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (l53Var.c > 0.0f) {
                    l53Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
