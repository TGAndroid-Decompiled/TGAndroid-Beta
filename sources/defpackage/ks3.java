package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ks3 extends View {
    public boolean a;
    public final Paint b;
    public final k0c c;

    public ks3(Context context, k0c k0cVar) {
        super(context);
        this.b = new Paint();
        this.c = k0cVar;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        k0c k0cVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(fp2.f(0.2f, -16777216, p0c.u0(p0c.dh, k0cVar)));
        } else {
            paint.setColor(p0c.u0(p0c.X6, k0cVar));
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
