package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class oq3 extends View {
    public boolean a;
    public final Paint b;
    public final ysb c;

    public oq3(Context context, ysb ysbVar) {
        super(context);
        this.b = new Paint();
        this.c = ysbVar;
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        ysb ysbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(yn2.f(0.2f, -16777216, ctb.v0(ctb.lh, ysbVar)));
        } else {
            paint.setColor(ctb.v0(ctb.d7, ysbVar));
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
