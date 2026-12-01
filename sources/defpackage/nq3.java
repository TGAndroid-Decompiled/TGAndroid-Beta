package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class nq3 extends View {
    public boolean a;
    public final Paint b;
    public final atb c;

    public nq3(Context context, atb atbVar) {
        super(context);
        this.b = new Paint();
        this.c = atbVar;
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        atb atbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(yn2.f(0.2f, -16777216, etb.v0(etb.lh, atbVar)));
        } else {
            paint.setColor(etb.v0(etb.d7, atbVar));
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
