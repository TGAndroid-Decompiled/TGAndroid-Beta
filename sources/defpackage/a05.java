package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class a05 extends kua {
    public final f05 T;

    public a05(f05 f05Var, Context context) {
        super(context, null);
        this.T = f05Var;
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
        f05 f05Var = this.T;
        f05Var.j1.a = f05Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            f05 f05Var = this.T;
            l35 l35Var = f05Var.j1.a;
            if (l35Var instanceof m35) {
                ((m35) l35Var).c(getWidth(), getHeight());
            }
            f05Var.j1.B(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.T.t1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.T.y0();
    }
}
