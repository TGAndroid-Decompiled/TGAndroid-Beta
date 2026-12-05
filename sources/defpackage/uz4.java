package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class uz4 extends bua {
    public final zz4 q0;

    public uz4(zz4 zz4Var, Context context) {
        super(context, null);
        this.q0 = zz4Var;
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
        zz4 zz4Var = this.q0;
        zz4Var.j1.a = zz4Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            zz4 zz4Var = this.q0;
            f35 f35Var = zz4Var.j1.a;
            if (f35Var instanceof g35) {
                ((g35) f35Var).b(getWidth(), getHeight());
            }
            zz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
