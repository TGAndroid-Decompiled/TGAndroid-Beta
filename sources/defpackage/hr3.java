package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class hr3 extends View {
    public boolean a;
    public final Paint b;
    public final wue c;

    public hr3(Context context, wue wueVar) {
        super(context);
        this.b = new Paint();
        this.c = wueVar;
        setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        wue wueVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(en2.f(0.2f, -16777216, ave.u0(ave.dh, wueVar)));
        } else {
            paint.setColor(ave.u0(ave.X6, wueVar));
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
