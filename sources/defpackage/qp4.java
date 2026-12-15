package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class qp4 extends ViewGroup {
    public final rp4 a;

    public qp4(rp4 rp4Var, Activity activity) {
        super(activity);
        this.a = rp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        rp4 rp4Var = this.a;
        boolean z = rp4Var.d;
        if (z && vxb.e3 != null) {
            if (z) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            vxb.e3.setAlpha(255);
            vxb.e3.setBounds(i - bm.M(2.0f), i - bm.M(1.0f), bm.M(2.0f) + (rp4Var.A - i), bm.M(2.0f) + (rp4Var.B - i));
            vxb.e3.draw(canvas);
            Paint paint = vxb.Q1;
            if (paint != null) {
                paint.setColor(vxb.v0(null, vxb.la, false));
                canvas.drawCircle(rp4Var.A / 2.0f, rp4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - bm.M(0.5f), vxb.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        rp4 rp4Var = this.a;
        if (rp4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(rp4Var.A / rp4Var.k.getWidth(), rp4Var.B / rp4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        rp4 rp4Var = this.a;
        if (rp4Var.d) {
            i5 = bm.M(3.0f);
        } else {
            i5 = 0;
        }
        rp4Var.k.layout(i5, i5, rp4Var.A - i5, rp4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        rp4 rp4Var = this.a;
        if (rp4Var.d) {
            i3 = bm.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        rp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(rp4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(rp4Var.B - i4, 1073741824));
    }
}
