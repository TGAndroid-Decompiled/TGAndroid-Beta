package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class oo4 extends ViewGroup {
    public final po4 a;

    public oo4(po4 po4Var, Activity activity) {
        super(activity);
        this.a = po4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        po4 po4Var = this.a;
        boolean z = po4Var.d;
        if (z && wtb.k3 != null) {
            if (z) {
                i = ol.M(3.0f);
            } else {
                i = 0;
            }
            wtb.k3.setAlpha(255);
            wtb.k3.setBounds(i - ol.M(2.0f), i - ol.M(1.0f), ol.M(2.0f) + (po4Var.A - i), ol.M(2.0f) + (po4Var.B - i));
            wtb.k3.draw(canvas);
            Paint paint = wtb.S1;
            if (paint != null) {
                paint.setColor(wtb.w0(null, wtb.ra, false));
                canvas.drawCircle(po4Var.A / 2.0f, po4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - ol.M(0.5f), wtb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        po4 po4Var = this.a;
        if (po4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(po4Var.A / po4Var.k.getWidth(), po4Var.B / po4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        po4 po4Var = this.a;
        if (po4Var.d) {
            i5 = ol.M(3.0f);
        } else {
            i5 = 0;
        }
        po4Var.k.layout(i5, i5, po4Var.A - i5, po4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        po4 po4Var = this.a;
        if (po4Var.d) {
            i3 = ol.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        po4Var.k.measure(View.MeasureSpec.makeMeasureSpec(po4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(po4Var.B - i4, 1073741824));
    }
}
