package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class py0 extends View implements evb {
    public final ry0 a;

    public py0(ry0 ry0Var, Context context) {
        super(context);
        this.a = ry0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.n);
        setTranslationY(pl.n);
    }

    @Override
    public final void updateColors() {
        ry0 ry0Var = this.a;
        Paint paint = ry0Var.d;
        try {
            cz0 cz0Var = ry0Var.a;
            if (cz0Var != null) {
                boolean z = false;
                int e = cz0Var.e(lvb.w0(null, lvb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    pl.q3(ry0Var, e, true, null);
                    if (pl.B(e) >= 0.721f) {
                        z = true;
                    }
                    pl.k3(ry0Var, z);
                }
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
