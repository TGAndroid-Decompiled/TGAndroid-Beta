package defpackage;

import android.graphics.drawable.Drawable;
public final class m63 implements Drawable.Callback {
    public final byte a;
    public final n63 b;

    public m63(n63 n63Var, byte b) {
        this.a = b;
        this.b = n63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        n63 n63Var = this.b;
        switch (b) {
            case 0:
                if (n63Var.c < 1.0f) {
                    n63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (n63Var.c > 0.0f) {
                    n63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
