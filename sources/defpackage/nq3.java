package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class nq3 extends View {
    public boolean a;
    public final Paint b;
    public final vsb c;

    public nq3(Context context, vsb vsbVar) {
        super(context);
        this.b = new Paint();
        this.c = vsbVar;
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        vsb vsbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(yn2.f(0.2f, -16777216, zsb.v0(zsb.lh, vsbVar)));
        } else {
            paint.setColor(zsb.v0(zsb.d7, vsbVar));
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
