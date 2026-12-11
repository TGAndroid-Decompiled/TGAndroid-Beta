package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class qr3 extends View {
    public boolean a;
    public final Paint b;
    public final ez8 c;

    public qr3(Context context, ez8 ez8Var) {
        super(context);
        this.b = new Paint();
        this.c = ez8Var;
        setPadding(0, am.M(8.0f), 0, am.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        ez8 ez8Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(vo2.f(0.2f, -16777216, jwb.w0(jwb.jh, ez8Var)));
        } else {
            paint.setColor(jwb.w0(jwb.d7, ez8Var));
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
