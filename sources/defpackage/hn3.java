package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class hn3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.d6, false);
        Paint paint = this.b;
        if (paint.getColor() != x0) {
            paint.setColor(x0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = am.P;
        rectF.set(am.M(12.0f), am.M(6.0f), getMeasuredWidth() - am.M(12.0f), getMeasuredHeight() - am.M(12.0f));
        this.a.addRoundRect(rectF, am.M(10.0f), am.M(10.0f), Path.Direction.CW);
    }
}
