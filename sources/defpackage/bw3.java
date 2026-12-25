package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class bw3 extends View {
    public boolean a;
    public final Paint b;
    public final z6c c;

    public bw3(Context context, z6c z6cVar) {
        super(context);
        this.b = new Paint();
        this.c = z6cVar;
        setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        z6c z6cVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(mr2.f(0.2f, -16777216, d7c.u0(d7c.dh, z6cVar)));
        } else {
            paint.setColor(d7c.u0(d7c.X6, z6cVar));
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
