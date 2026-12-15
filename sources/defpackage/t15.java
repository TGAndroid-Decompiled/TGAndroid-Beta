package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class t15 extends jwa {
    public final y15 U;

    public t15(y15 y15Var, Context context) {
        super(context, null);
        this.U = y15Var;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void N(Drawable drawable) {
        y15 y15Var = this.U;
        y15Var.j1.a = y15Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            y15 y15Var = this.U;
            b55 b55Var = y15Var.j1.a;
            if (b55Var instanceof f55) {
                f55 f55Var = (f55) b55Var;
                int width = getWidth();
                int height = getHeight();
                f55Var.h = width;
                f55Var.n = height;
            }
            y15Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
