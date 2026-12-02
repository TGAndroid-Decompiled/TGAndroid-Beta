package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class oy0 extends View implements ptb {
    public final qy0 a;

    public oy0(qy0 qy0Var, Context context) {
        super(context);
        this.a = qy0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.n);
        setTranslationY(ol.n);
    }

    @Override
    public final void updateColors() {
        qy0 qy0Var = this.a;
        Paint paint = qy0Var.d;
        try {
            bz0 bz0Var = qy0Var.a;
            if (bz0Var != null) {
                boolean z = false;
                int e = bz0Var.e(xtb.w0(null, xtb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    ol.p3(qy0Var, e, true, null);
                    if (ol.B(e) >= 0.721f) {
                        z = true;
                    }
                    ol.j3(qy0Var, z);
                }
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
