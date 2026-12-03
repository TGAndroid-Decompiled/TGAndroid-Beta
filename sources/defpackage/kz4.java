package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class kz4 extends osa {
    public final pz4 q0;

    public kz4(pz4 pz4Var, Context context) {
        super(context, null);
        this.q0 = pz4Var;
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
        pz4 pz4Var = this.q0;
        pz4Var.j1.a = pz4Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            pz4 pz4Var = this.q0;
            v25 v25Var = pz4Var.j1.a;
            if (v25Var instanceof w25) {
                ((w25) v25Var).b(getWidth(), getHeight());
            }
            pz4Var.j1.e(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
