package defpackage;

import android.graphics.drawable.Drawable;
public final class o43 implements Drawable.Callback {
    public final byte a;
    public final p43 b;

    public o43(p43 p43Var, byte b) {
        this.a = b;
        this.b = p43Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        p43 p43Var = this.b;
        switch (b) {
            case 0:
                if (p43Var.c < 1.0f) {
                    p43Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (p43Var.c > 0.0f) {
                    p43Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}
