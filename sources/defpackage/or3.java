package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class or3 extends View {
    public boolean a;
    public final Paint b;
    public final hy8 c;

    public or3(Context context, hy8 hy8Var) {
        super(context);
        this.b = new Paint();
        this.c = hy8Var;
        setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        hy8 hy8Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(qo2.f(0.2f, -16777216, svb.w0(svb.jh, hy8Var)));
        } else {
            paint.setColor(svb.w0(svb.d7, hy8Var));
        }
        canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), getPaddingBottom() + getPaddingTop() + 1);
    }

    public void setForceDarkTheme(boolean z) {
        this.a = z;
    }
}
