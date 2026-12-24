package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class f25 extends oya {
    public final k25 U;

    public f25(k25 k25Var, Context context) {
        super(context, null);
        this.U = k25Var;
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
        k25 k25Var = this.U;
        k25Var.j1.a = k25Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            k25 k25Var = this.U;
            p55 p55Var = k25Var.j1.a;
            if (p55Var instanceof t55) {
                t55 t55Var = (t55) p55Var;
                int width = getWidth();
                int height = getHeight();
                t55Var.h = width;
                t55Var.n = height;
            }
            k25Var.j1.f(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
        this.U.z0();
    }
}
