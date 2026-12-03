package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class mz4 extends psa {
    public final rz4 q0;

    public mz4(rz4 rz4Var, Context context) {
        super(context, null);
        this.q0 = rz4Var;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void U(Drawable drawable) {
        rz4 rz4Var = this.q0;
        rz4Var.j1.a = rz4Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            rz4 rz4Var = this.q0;
            x25 x25Var = rz4Var.j1.a;
            if (x25Var instanceof y25) {
                ((y25) x25Var).b(getWidth(), getHeight());
            }
            rz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.q0.t1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q0.y0();
    }
}
