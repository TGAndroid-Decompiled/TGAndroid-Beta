package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class co4 extends ViewGroup {
    public final do4 a;

    public co4(do4 do4Var, Activity activity) {
        super(activity);
        this.a = do4Var;
    }

    public final int a() {
        if (this.a.d) {
            return pm.M(3.0f);
        }
        return 0;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        do4 do4Var = this.a;
        if (do4Var.e && ave.e3 != null) {
            ts9 p0 = do4Var.b.p0();
            if (p0 != null) {
                int a = a();
                ave.e3.setAlpha(255);
                float f = a;
                ave.e3.a(canvas, p0.d(f, f, do4Var.B - (a << 1), pm.M(2.0f)));
            }
        } else if (do4Var.d && ave.e3 != null) {
            int a2 = a();
            ave.e3.setAlpha(255);
            ave.e3.setBounds(a2 - pm.M(2.0f), a2 - pm.M(1.0f), pm.M(2.0f) + (do4Var.B - a2), pm.M(2.0f) + (do4Var.C - a2));
            ave.e3.draw(canvas);
            Paint paint = ave.Q1;
            if (paint != null) {
                paint.setColor(ave.v0(null, ave.la, false));
                canvas.drawCircle(do4Var.B / 2.0f, do4Var.C / 2.0f, ((i - (a2 << 1)) / 2.0f) - pm.M(0.5f), ave.Q1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        do4 do4Var = this.a;
        if (do4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(do4Var.B / do4Var.l.getWidth(), do4Var.C / do4Var.l.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int a = a();
        do4 do4Var = this.a;
        do4Var.l.layout(a, a, do4Var.B - a, do4Var.C - a);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int a = a();
        do4 do4Var = this.a;
        int i3 = a << 1;
        do4Var.l.measure(View.MeasureSpec.makeMeasureSpec(do4Var.B - i3, 1073741824), View.MeasureSpec.makeMeasureSpec(do4Var.C - i3, 1073741824));
    }
}
