package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class nq4 extends ViewGroup {
    public final oq4 a;

    public nq4(oq4 oq4Var, Activity activity) {
        super(activity);
        this.a = oq4Var;
    }

    public final int a() {
        if (this.a.d) {
            return nm.M(3.0f);
        }
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        oq4 oq4Var = this.a;
        if (oq4Var.e && aje.e3 != null) {
            yw9 a0 = oq4Var.b.a0();
            if (a0 != null) {
                int a = a();
                aje.e3.setAlpha(255);
                float f = a;
                aje.e3.a(canvas, a0.d(f, f, oq4Var.B - (a << 1), nm.M(2.0f)));
            }
        } else if (oq4Var.d && aje.e3 != null) {
            int a2 = a();
            aje.e3.setAlpha(255);
            aje.e3.setBounds(a2 - nm.M(2.0f), a2 - nm.M(1.0f), nm.M(2.0f) + (oq4Var.B - a2), nm.M(2.0f) + (oq4Var.C - a2));
            aje.e3.draw(canvas);
            Paint paint = aje.Q1;
            if (paint != null) {
                paint.setColor(aje.v0(null, aje.la, false));
                canvas.drawCircle(oq4Var.B / 2.0f, oq4Var.C / 2.0f, ((i - (a2 << 1)) / 2.0f) - nm.M(0.5f), aje.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        oq4 oq4Var = this.a;
        if (oq4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(oq4Var.B / oq4Var.l.getWidth(), oq4Var.C / oq4Var.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        oq4 oq4Var = this.a;
        oq4Var.l.layout(a, a, oq4Var.B - a, oq4Var.C - a);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        oq4 oq4Var = this.a;
        int i3 = a << 1;
        oq4Var.l.measure(View.MeasureSpec.makeMeasureSpec(oq4Var.B - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(oq4Var.C - i3, 1073741824));
    }
}
