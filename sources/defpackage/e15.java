package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class e15 extends bva {
    public final j15 T;

    public e15(j15 j15Var, Context context) {
        super(context, null);
        this.T = j15Var;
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
        j15 j15Var = this.T;
        j15Var.j1.a = j15Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            j15 j15Var = this.T;
            q45 q45Var = j15Var.j1.a;
            if (q45Var instanceof r45) {
                ((r45) q45Var).c(getWidth(), getHeight());
            }
            j15Var.j1.P(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
