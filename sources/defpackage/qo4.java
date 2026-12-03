package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class qo4 extends ViewGroup {
    public final ro4 a;

    public qo4(ro4 ro4Var, Activity activity) {
        super(activity);
        this.a = ro4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        ro4 ro4Var = this.a;
        boolean z = ro4Var.d;
        if (z && wtb.k3 != null) {
            if (z) {
                i = pl.M(3.0f);
            } else {
                i = 0;
            }
            wtb.k3.setAlpha(255);
            wtb.k3.setBounds(i - pl.M(2.0f), i - pl.M(1.0f), pl.M(2.0f) + (ro4Var.A - i), pl.M(2.0f) + (ro4Var.B - i));
            wtb.k3.draw(canvas);
            Paint paint = wtb.S1;
            if (paint != null) {
                paint.setColor(wtb.w0(null, wtb.ra, false));
                canvas.drawCircle(ro4Var.A / 2.0f, ro4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - pl.M(0.5f), wtb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        ro4 ro4Var = this.a;
        if (ro4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(ro4Var.A / ro4Var.k.getWidth(), ro4Var.B / ro4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ro4 ro4Var = this.a;
        if (ro4Var.d) {
            i5 = pl.M(3.0f);
        } else {
            i5 = 0;
        }
        ro4Var.k.layout(i5, i5, ro4Var.A - i5, ro4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ro4 ro4Var = this.a;
        if (ro4Var.d) {
            i3 = pl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        ro4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ro4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(ro4Var.B - i4, 1073741824));
    }
}
