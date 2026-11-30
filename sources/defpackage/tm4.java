package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class tm4 extends ViewGroup {
    public final um4 a;

    public tm4(um4 um4Var, Activity activity) {
        super(activity);
        this.a = um4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        um4 um4Var = this.a;
        boolean z = um4Var.d;
        if (z && pqb.k3 != null) {
            if (z) {
                i = gl.M(3.0f);
            } else {
                i = 0;
            }
            pqb.k3.setAlpha(255);
            pqb.k3.setBounds(i - gl.M(2.0f), i - gl.M(1.0f), gl.M(2.0f) + (um4Var.A - i), gl.M(2.0f) + (um4Var.B - i));
            pqb.k3.draw(canvas);
            Paint paint = pqb.S1;
            if (paint != null) {
                paint.setColor(pqb.w0(null, pqb.ra, false));
                canvas.drawCircle(um4Var.A / 2.0f, um4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - gl.M(0.5f), pqb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        um4 um4Var = this.a;
        if (um4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(um4Var.A / um4Var.k.getWidth(), um4Var.B / um4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        um4 um4Var = this.a;
        if (um4Var.d) {
            i5 = gl.M(3.0f);
        } else {
            i5 = 0;
        }
        um4Var.k.layout(i5, i5, um4Var.A - i5, um4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        um4 um4Var = this.a;
        if (um4Var.d) {
            i3 = gl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        um4Var.k.measure(View.MeasureSpec.makeMeasureSpec(um4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(um4Var.B - i4, 1073741824));
    }
}
