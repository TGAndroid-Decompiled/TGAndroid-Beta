package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ir3 extends View {
    public boolean a;
    public final Paint b;
    public final rtb c;

    public ir3(Context context, rtb rtbVar) {
        super(context);
        this.b = new Paint();
        this.c = rtbVar;
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        rtb rtbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(lo2.f(0.2f, -16777216, wtb.v0(wtb.lh, rtbVar)));
        } else {
            paint.setColor(wtb.v0(wtb.d7, rtbVar));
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
