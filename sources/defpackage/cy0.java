package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class cy0 extends View implements vsb {
    public final ey0 a;

    public cy0(ey0 ey0Var, Context context) {
        super(context);
        this.a = ey0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.n);
        setTranslationY(gl.n);
    }

    @Override
    public final void updateColors() {
        ey0 ey0Var = this.a;
        Paint paint = ey0Var.d;
        try {
            py0 py0Var = ey0Var.a;
            if (py0Var != null) {
                boolean z = false;
                int e = py0Var.e(ctb.w0(null, ctb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    gl.p3(ey0Var, e, true, null);
                    if (gl.B(e) >= 0.721f) {
                        z = true;
                    }
                    gl.j3(ey0Var, z);
                }
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
