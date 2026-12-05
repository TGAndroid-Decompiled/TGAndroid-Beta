package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class jr3 extends View {
    public boolean a;
    public final Paint b;
    public final hvb c;

    public jr3(Context context, hvb hvbVar) {
        super(context);
        this.b = new Paint();
        this.c = hvbVar;
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        hvb hvbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(mo2.f(0.2f, -16777216, lvb.v0(lvb.lh, hvbVar)));
        } else {
            paint.setColor(lvb.v0(lvb.d7, hvbVar));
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
