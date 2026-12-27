package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class lu4 extends ViewGroup {
    public final mu4 a;

    public lu4(mu4 mu4Var, Activity activity) {
        super(activity);
        this.a = mu4Var;
    }

    public final int a() {
        if (this.a.d) {
            return an.M(3.0f);
        }
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        mu4 mu4Var = this.a;
        if (mu4Var.e && ord.e3 != null) {
            g6a s0 = mu4Var.b.s0();
            if (s0 != null) {
                int a = a();
                ord.e3.setAlpha(255);
                float f = a;
                ord.e3.a(canvas, s0.d(f, f, mu4Var.B - (a << 1), an.M(2.0f)));
            }
        } else if (mu4Var.d && ord.e3 != null) {
            int a2 = a();
            ord.e3.setAlpha(255);
            ord.e3.setBounds(a2 - an.M(2.0f), a2 - an.M(1.0f), an.M(2.0f) + (mu4Var.B - a2), an.M(2.0f) + (mu4Var.C - a2));
            ord.e3.draw(canvas);
            Paint paint = ord.Q1;
            if (paint != null) {
                paint.setColor(ord.v0(null, ord.la, false));
                canvas.drawCircle(mu4Var.B / 2.0f, mu4Var.C / 2.0f, ((i - (a2 << 1)) / 2.0f) - an.M(0.5f), ord.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        mu4 mu4Var = this.a;
        if (mu4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(mu4Var.B / mu4Var.l.getWidth(), mu4Var.C / mu4Var.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        mu4 mu4Var = this.a;
        mu4Var.l.layout(a, a, mu4Var.B - a, mu4Var.C - a);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        mu4 mu4Var = this.a;
        int i3 = a << 1;
        mu4Var.l.measure(View.MeasureSpec.makeMeasureSpec(mu4Var.B - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(mu4Var.C - i3, 1073741824));
    }
}
