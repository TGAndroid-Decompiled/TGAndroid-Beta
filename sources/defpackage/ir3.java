package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ir3 extends View {
    public boolean a;
    public final Paint b;
    public final stb c;

    public ir3(Context context, stb stbVar) {
        super(context);
        this.b = new Paint();
        this.c = stbVar;
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        stb stbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(lo2.f(0.2f, -16777216, xtb.v0(xtb.lh, stbVar)));
        } else {
            paint.setColor(xtb.v0(xtb.d7, stbVar));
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
