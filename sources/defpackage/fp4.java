package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class fp4 extends ViewGroup {
    public final gp4 a;

    public fp4(gp4 gp4Var, Activity activity) {
        super(activity);
        this.a = gp4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        gp4 gp4Var = this.a;
        boolean z = gp4Var.d;
        if (z && nwb.k3 != null) {
            if (z) {
                i = bm.M(3.0f);
            } else {
                i = 0;
            }
            nwb.k3.setAlpha(255);
            nwb.k3.setBounds(i - bm.M(2.0f), i - bm.M(1.0f), bm.M(2.0f) + (gp4Var.A - i), bm.M(2.0f) + (gp4Var.B - i));
            nwb.k3.draw(canvas);
            Paint paint = nwb.S1;
            if (paint != null) {
                paint.setColor(nwb.x0(null, nwb.ra, false));
                canvas.drawCircle(gp4Var.A / 2.0f, gp4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - bm.M(0.5f), nwb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        gp4 gp4Var = this.a;
        if (gp4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(gp4Var.A / gp4Var.k.getWidth(), gp4Var.B / gp4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        gp4 gp4Var = this.a;
        if (gp4Var.d) {
            i5 = bm.M(3.0f);
        } else {
            i5 = 0;
        }
        gp4Var.k.layout(i5, i5, gp4Var.A - i5, gp4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        gp4 gp4Var = this.a;
        if (gp4Var.d) {
            i3 = bm.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        gp4Var.k.measure(View.MeasureSpec.makeMeasureSpec(gp4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(gp4Var.B - i4, 1073741824));
    }
}
