package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class mt4 extends ViewGroup {
    public final nt4 a;

    public mt4(nt4 nt4Var, Activity activity) {
        super(activity);
        this.a = nt4Var;
    }

    public final int a() {
        if (this.a.d) {
            return cm.M(3.0f);
        }
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        nt4 nt4Var = this.a;
        if (nt4Var.e && j6c.e3 != null) {
            a5a o0 = nt4Var.b.o0();
            if (o0 != null) {
                int a = a();
                j6c.e3.setAlpha(255);
                float f = a;
                j6c.e3.a(canvas, o0.d(f, f, nt4Var.B - (a << 1), cm.M(2.0f)));
            }
        } else if (nt4Var.d && j6c.e3 != null) {
            int a2 = a();
            j6c.e3.setAlpha(255);
            j6c.e3.setBounds(a2 - cm.M(2.0f), a2 - cm.M(1.0f), cm.M(2.0f) + (nt4Var.B - a2), cm.M(2.0f) + (nt4Var.C - a2));
            j6c.e3.draw(canvas);
            Paint paint = j6c.Q1;
            if (paint != null) {
                paint.setColor(j6c.v0(null, j6c.la, false));
                canvas.drawCircle(nt4Var.B / 2.0f, nt4Var.C / 2.0f, ((i - (a2 << 1)) / 2.0f) - cm.M(0.5f), j6c.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        nt4 nt4Var = this.a;
        if (nt4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(nt4Var.B / nt4Var.l.getWidth(), nt4Var.C / nt4Var.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        nt4 nt4Var = this.a;
        nt4Var.l.layout(a, a, nt4Var.B - a, nt4Var.C - a);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        nt4 nt4Var = this.a;
        int i3 = a << 1;
        nt4Var.l.measure(View.MeasureSpec.makeMeasureSpec(nt4Var.B - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(nt4Var.C - i3, 1073741824));
    }
}
