package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class gz0 extends View implements rle {
    public final iz0 a;

    public gz0(iz0 iz0Var, Context context) {
        super(context);
        this.a = iz0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.n);
        setTranslationY(nm.n);
    }

    @Override
    public final void updateColors() {
        iz0 iz0Var = this.a;
        Paint paint = iz0Var.d;
        try {
            uz0 uz0Var = iz0Var.a;
            if (uz0Var != null) {
                boolean z = false;
                int e = uz0Var.e(yle.v0(null, yle.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    nm.t3(iz0Var, e, true, null);
                    if (nm.B(e) >= 0.721f) {
                        z = true;
                    }
                    nm.n3(iz0Var, z);
                }
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
