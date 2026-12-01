package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class vn4 extends ViewGroup {
    public final wn4 a;

    public vn4(wn4 wn4Var, Activity activity) {
        super(activity);
        this.a = wn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        wn4 wn4Var = this.a;
        boolean z = wn4Var.d;
        if (z && zsb.k3 != null) {
            if (z) {
                i = gl.M(3.0f);
            } else {
                i = 0;
            }
            zsb.k3.setAlpha(255);
            zsb.k3.setBounds(i - gl.M(2.0f), i - gl.M(1.0f), gl.M(2.0f) + (wn4Var.A - i), gl.M(2.0f) + (wn4Var.B - i));
            zsb.k3.draw(canvas);
            Paint paint = zsb.S1;
            if (paint != null) {
                paint.setColor(zsb.w0(null, zsb.ra, false));
                canvas.drawCircle(wn4Var.A / 2.0f, wn4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - gl.M(0.5f), zsb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        wn4 wn4Var = this.a;
        if (wn4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(wn4Var.A / wn4Var.k.getWidth(), wn4Var.B / wn4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        wn4 wn4Var = this.a;
        if (wn4Var.d) {
            i5 = gl.M(3.0f);
        } else {
            i5 = 0;
        }
        wn4Var.k.layout(i5, i5, wn4Var.A - i5, wn4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        wn4 wn4Var = this.a;
        if (wn4Var.d) {
            i3 = gl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        wn4Var.k.measure(View.MeasureSpec.makeMeasureSpec(wn4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(wn4Var.B - i4, 1073741824));
    }
}
