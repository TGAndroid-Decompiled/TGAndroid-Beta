package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class nl3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = xrb.w0(null, xrb.d6, false);
        Paint paint = this.b;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = hl.P;
        rectF.set(hl.M(12.0f), hl.M(6.0f), getMeasuredWidth() - hl.M(12.0f), getMeasuredHeight() - hl.M(12.0f));
        this.a.addRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), Path.Direction.CW);
    }
}
