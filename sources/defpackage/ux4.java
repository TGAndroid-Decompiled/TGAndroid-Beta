package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class ux4 extends rqa {
    public final zx4 m0;

    public ux4(zx4 zx4Var, Context context) {
        super(context, null);
        this.m0 = zx4Var;
    }

    @Override
    public final boolean O() {
        return false;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final void T(Drawable drawable) {
        if (drawable instanceof sj7) {
            ((sj7) drawable).o();
        }
        zx4 zx4Var = this.m0;
        zx4Var.n1.a = zx4Var.m1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            zx4 zx4Var = this.m0;
            e15 e15Var = zx4Var.n1.a;
            if (e15Var instanceof f15) {
                ((f15) e15Var).b(getWidth(), getHeight());
            }
            zx4Var.n1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.x1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.E0();
    }
}
