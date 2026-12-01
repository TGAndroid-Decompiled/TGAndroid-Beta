package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class ry4 extends vra {
    public final wy4 m0;

    public ry4(wy4 wy4Var, Context context) {
        super(context, null);
        this.m0 = wy4Var;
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
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        wy4 wy4Var = this.m0;
        wy4Var.j1.a = wy4Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            wy4 wy4Var = this.m0;
            c25 c25Var = wy4Var.j1.a;
            if (c25Var instanceof d25) {
                ((d25) c25Var).b(getWidth(), getHeight());
            }
            wy4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
