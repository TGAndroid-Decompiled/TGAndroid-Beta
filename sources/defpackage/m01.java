package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class m01 extends View implements e8c {
    public final o01 a;

    public m01(o01 o01Var, Context context) {
        super(context);
        this.a = o01Var;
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
        o01 o01Var = this.a;
        Paint paint = o01Var.d;
        try {
            a11 a11Var = o01Var.a;
            if (a11Var != null) {
                boolean z = false;
                int e = a11Var.e(l8c.v0(null, l8c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    cn.s3(o01Var, e, true, null);
                    if (cn.B(e) >= 0.721f) {
                        z = true;
                    }
                    cn.m3(o01Var, z);
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
