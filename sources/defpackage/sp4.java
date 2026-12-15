package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class sp4 extends ViewGroup {
    public final tp4 a;

    public sp4(tp4 tp4Var, Activity activity) {
        super(activity);
        this.a = tp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        tp4 tp4Var = this.a;
        boolean z = tp4Var.d;
        if (z && cyb.e3 != null) {
            if (z) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            cyb.e3.setAlpha(255);
            cyb.e3.setBounds(i - bm.M(2.0f), i - bm.M(1.0f), bm.M(2.0f) + (tp4Var.A - i), bm.M(2.0f) + (tp4Var.B - i));
            cyb.e3.draw(canvas);
            Paint paint = cyb.Q1;
            if (paint != null) {
                paint.setColor(cyb.v0(null, cyb.la, false));
                canvas.drawCircle(tp4Var.A / 2.0f, tp4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - bm.M(0.5f), cyb.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        tp4 tp4Var = this.a;
        if (tp4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(tp4Var.A / tp4Var.k.getWidth(), tp4Var.B / tp4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tp4 tp4Var = this.a;
        if (tp4Var.d) {
            i5 = bm.M(3.0f);
        } else {
            i5 = 0;
        }
        tp4Var.k.layout(i5, i5, tp4Var.A - i5, tp4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        tp4 tp4Var = this.a;
        if (tp4Var.d) {
            i3 = bm.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        tp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(tp4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(tp4Var.B - i4, 1073741824));
    }
}
