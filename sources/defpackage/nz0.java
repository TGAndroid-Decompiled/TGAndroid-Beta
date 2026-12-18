package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class nz0 extends View implements c6c {
    public final pz0 a;

    public nz0(pz0 pz0Var, Context context) {
        super(context);
        this.a = pz0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.n);
        setTranslationY(cm.n);
    }

    @Override
    public final void updateColors() {
        pz0 pz0Var = this.a;
        Paint paint = pz0Var.d;
        try {
            a01 a01Var = pz0Var.a;
            if (a01Var != null) {
                boolean z = false;
                int e = a01Var.e(j6c.v0(null, j6c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cm.r3(pz0Var, e, true, null);
                    if (cm.B(e) >= 0.721f) {
                        z = true;
                    }
                    cm.l3(pz0Var, z);
                }
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
