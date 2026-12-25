package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class lr3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = d7c.v0(null, d7c.X5, false);
        Paint paint = this.b;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = cn.P;
        rectF.set(cn.M(12.0f), cn.M(6.0f), getMeasuredWidth() - cn.M(12.0f), getMeasuredHeight() - cn.M(12.0f));
        this.a.addRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), Path.Direction.CW);
    }
}
