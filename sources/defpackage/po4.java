package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class po4 extends ViewGroup {
    public final qo4 a;

    public po4(qo4 qo4Var, Activity activity) {
        super(activity);
        this.a = qo4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        qo4 qo4Var = this.a;
        boolean z = qo4Var.d;
        if (z && xtb.k3 != null) {
            if (z) {
                i = ol.M(3.0f);
            } else {
                i = 0;
            }
            xtb.k3.setAlpha(255);
            xtb.k3.setBounds(i - ol.M(2.0f), i - ol.M(1.0f), ol.M(2.0f) + (qo4Var.A - i), ol.M(2.0f) + (qo4Var.B - i));
            xtb.k3.draw(canvas);
            Paint paint = xtb.S1;
            if (paint != null) {
                paint.setColor(xtb.w0(null, xtb.ra, false));
                canvas.drawCircle(qo4Var.A / 2.0f, qo4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - ol.M(0.5f), xtb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        qo4 qo4Var = this.a;
        if (qo4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(qo4Var.A / qo4Var.k.getWidth(), qo4Var.B / qo4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        qo4 qo4Var = this.a;
        if (qo4Var.d) {
            i5 = ol.M(3.0f);
        } else {
            i5 = 0;
        }
        qo4Var.k.layout(i5, i5, qo4Var.A - i5, qo4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        qo4 qo4Var = this.a;
        if (qo4Var.d) {
            i3 = ol.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        qo4Var.k.measure(View.MeasureSpec.makeMeasureSpec(qo4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(qo4Var.B - i4, 1073741824));
    }
}
