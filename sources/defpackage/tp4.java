package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class tp4 extends ViewGroup {
    public final up4 a;

    public tp4(up4 up4Var, Activity activity) {
        super(activity);
        this.a = up4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        up4 up4Var = this.a;
        boolean z = up4Var.d;
        if (z && gyb.e3 != null) {
            if (z) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            gyb.e3.setAlpha(255);
            gyb.e3.setBounds(i - bm.M(2.0f), i - bm.M(1.0f), bm.M(2.0f) + (up4Var.A - i), bm.M(2.0f) + (up4Var.B - i));
            gyb.e3.draw(canvas);
            Paint paint = gyb.Q1;
            if (paint != null) {
                paint.setColor(gyb.v0(null, gyb.la, false));
                canvas.drawCircle(up4Var.A / 2.0f, up4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - bm.M(0.5f), gyb.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        up4 up4Var = this.a;
        if (up4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(up4Var.A / up4Var.k.getWidth(), up4Var.B / up4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        up4 up4Var = this.a;
        if (up4Var.d) {
            i5 = bm.M(3.0f);
        } else {
            i5 = 0;
        }
        up4Var.k.layout(i5, i5, up4Var.A - i5, up4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        up4 up4Var = this.a;
        if (up4Var.d) {
            i3 = bm.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        up4Var.k.measure(View.MeasureSpec.makeMeasureSpec(up4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(up4Var.B - i4, 1073741824));
    }
}
