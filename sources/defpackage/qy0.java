package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class qy0 extends View implements tqb {
    public final sy0 a;

    public qy0(sy0 sy0Var, Context context) {
        super(context);
        this.a = sy0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.n);
        setTranslationY(hm.n);
    }

    @Override
    public final void updateColors() {
        sy0 sy0Var = this.a;
        Paint paint = sy0Var.d;
        try {
            dz0 dz0Var = sy0Var.a;
            if (dz0Var != null) {
                boolean z = false;
                int e = dz0Var.e(brb.w0(null, brb.a7, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    hm.o3(sy0Var, e, true, null);
                    if (hm.B(e) >= 0.721f) {
                        z = true;
                    }
                    hm.i3(sy0Var, z);
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
