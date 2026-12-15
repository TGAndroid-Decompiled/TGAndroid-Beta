package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class hs3 extends View {
    public boolean a;
    public final Paint b;
    public final l09 c;

    public hs3(Context context, l09 l09Var) {
        super(context);
        this.b = new Paint();
        this.c = l09Var;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        l09 l09Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(hp2.f(0.2f, -16777216, eyb.u0(eyb.dh, l09Var)));
        } else {
            paint.setColor(eyb.u0(eyb.X6, l09Var));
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
