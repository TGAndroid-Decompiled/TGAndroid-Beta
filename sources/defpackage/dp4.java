package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class dp4 extends ViewGroup {
    public final ep4 a;

    public dp4(ep4 ep4Var, Activity activity) {
        super(activity);
        this.a = ep4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        ep4 ep4Var = this.a;
        boolean z = ep4Var.d;
        if (z && jwb.k3 != null) {
            if (z) {
                i = am.M(3.0f);
            } else {
                i = 0;
            }
            jwb.k3.setAlpha(255);
            jwb.k3.setBounds(i - am.M(2.0f), i - am.M(1.0f), am.M(2.0f) + (ep4Var.A - i), am.M(2.0f) + (ep4Var.B - i));
            jwb.k3.draw(canvas);
            Paint paint = jwb.S1;
            if (paint != null) {
                paint.setColor(jwb.x0(null, jwb.ra, false));
                canvas.drawCircle(ep4Var.A / 2.0f, ep4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - am.M(0.5f), jwb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        ep4 ep4Var = this.a;
        if (ep4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(ep4Var.A / ep4Var.k.getWidth(), ep4Var.B / ep4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ep4 ep4Var = this.a;
        if (ep4Var.d) {
            i5 = am.M(3.0f);
        } else {
            i5 = 0;
        }
        ep4Var.k.layout(i5, i5, ep4Var.A - i5, ep4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ep4 ep4Var = this.a;
        if (ep4Var.d) {
            i3 = am.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        ep4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ep4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(ep4Var.B - i4, 1073741824));
    }
}
