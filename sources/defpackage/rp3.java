package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class rp3 extends View {
    public boolean a;
    public final Paint b;
    public final kqb c;

    public rp3(Context context, kqb kqbVar) {
        super(context);
        this.b = new Paint();
        this.c = kqbVar;
        setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        kqb kqbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(en2.f(0.2f, -16777216, pqb.v0(pqb.lh, kqbVar)));
        } else {
            paint.setColor(pqb.v0(pqb.d7, kqbVar));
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
