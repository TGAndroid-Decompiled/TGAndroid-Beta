package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class h75 extends i6b {
    public final m75 a0;

    public h75(m75 m75Var, Context context) {
        super(context, null);
        this.a0 = m75Var;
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
    public final void M(Drawable drawable) {
        m75 m75Var = this.a0;
        m75Var.m1.a = m75Var.l1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            m75 m75Var = this.a0;
            cb5 cb5Var = m75Var.m1.a;
            if (cb5Var instanceof gb5) {
                gb5 gb5Var = (gb5) cb5Var;
                int width = getWidth();
                int height = getHeight();
                gb5Var.h = width;
                gb5Var.n = height;
            }
            m75Var.m1.h(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.a0.w1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.z0();
    }
}
