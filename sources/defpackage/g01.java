package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class g01 extends View implements hrd {
    public final i01 a;

    public g01(i01 i01Var, Context context) {
        super(context);
        this.a = i01Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.n);
        setTranslationY(an.n);
    }

    @Override
    public final void updateColors() {
        i01 i01Var = this.a;
        Paint paint = i01Var.d;
        try {
            u01 u01Var = i01Var.a;
            if (u01Var != null) {
                boolean z = false;
                int e = u01Var.e(ord.v0(null, ord.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    an.t3(i01Var, e, true, null);
                    if (an.B(e) >= 0.721f) {
                        z = true;
                    }
                    an.n3(i01Var, z);
                }
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
