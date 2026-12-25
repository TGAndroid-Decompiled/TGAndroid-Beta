package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class l01 extends View implements w6c {
    public final n01 a;

    public l01(n01 n01Var, Context context) {
        super(context);
        this.a = n01Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.n);
        setTranslationY(cn.n);
    }

    @Override
    public final void updateColors() {
        n01 n01Var = this.a;
        Paint paint = n01Var.d;
        try {
            z01 z01Var = n01Var.a;
            if (z01Var != null) {
                boolean z = false;
                int e = z01Var.e(d7c.v0(null, d7c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cn.s3(n01Var, e, true, null);
                    if (cn.B(e) >= 0.721f) {
                        z = true;
                    }
                    cn.m3(n01Var, z);
                }
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
