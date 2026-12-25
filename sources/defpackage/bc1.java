package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;
public final class bc1 extends TextView {
    public final Paint a;
    public final z6c b;

    public bc1(Context context, z6c z6cVar) {
        super(context);
        this.b = z6cVar;
        this.a = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = d7c.q1(0.8f, d7c.u0(d7c.t6, this.b));
        Paint paint = this.a;
        paint.setColor(q1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - cn.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + cn.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
