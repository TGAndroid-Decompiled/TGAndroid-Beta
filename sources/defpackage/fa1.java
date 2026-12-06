package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;
public final class fa1 extends TextView {
    public final Paint a;
    public final nvb b;

    public fa1(Context context, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        this.a = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int r1 = svb.r1(0.8f, svb.w0(svb.z6, this.b));
        Paint paint = this.a;
        paint.setColor(r1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - ul.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + ul.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
