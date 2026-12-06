package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class uy0 extends View implements kvb {
    public final wy0 a;

    public uy0(wy0 wy0Var, Context context) {
        super(context);
        this.a = wy0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.n);
        setTranslationY(ul.n);
    }

    @Override
    public final void updateColors() {
        wy0 wy0Var = this.a;
        Paint paint = wy0Var.d;
        try {
            hz0 hz0Var = wy0Var.a;
            if (hz0Var != null) {
                boolean z = false;
                int e = hz0Var.e(svb.x0(null, svb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    ul.q3(wy0Var, e, true, null);
                    if (ul.B(e) >= 0.721f) {
                        z = true;
                    }
                    ul.k3(wy0Var, z);
                }
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
