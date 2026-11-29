package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class im3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = brb.w0(null, brb.d6, false);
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
        RectF rectF = hm.P;
        rectF.set(hm.L(12.0f), hm.L(6.0f), getMeasuredWidth() - hm.L(12.0f), getMeasuredHeight() - hm.L(12.0f));
        this.a.addRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), Path.Direction.CW);
    }
}
