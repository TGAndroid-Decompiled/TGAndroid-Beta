package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class v15 extends mwa {
    public final a25 U;

    public v15(a25 a25Var, Context context) {
        super(context, null);
        this.U = a25Var;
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
        a25 a25Var = this.U;
        a25Var.j1.a = a25Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            a25 a25Var = this.U;
            d55 d55Var = a25Var.j1.a;
            if (d55Var instanceof h55) {
                h55 h55Var = (h55) d55Var;
                int width = getWidth();
                int height = getHeight();
                h55Var.h = width;
                h55Var.n = height;
            }
            a25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
