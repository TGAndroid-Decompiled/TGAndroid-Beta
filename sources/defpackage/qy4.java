package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class qy4 extends sra {
    public final vy4 m0;

    public qy4(vy4 vy4Var, Context context) {
        super(context, null);
        this.m0 = vy4Var;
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
        if (drawable instanceof sk7) {
            ((sk7) drawable).o();
        }
        vy4 vy4Var = this.m0;
        vy4Var.j1.a = vy4Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            vy4 vy4Var = this.m0;
            b25 b25Var = vy4Var.j1.a;
            if (b25Var instanceof c25) {
                ((c25) b25Var).b(getWidth(), getHeight());
            }
            vy4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.m0.t1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.m0.y0();
    }
}
