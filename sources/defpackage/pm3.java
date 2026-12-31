package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class pm3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = ave.v0(null, ave.X5, false);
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
        RectF rectF = pm.P;
        rectF.set(pm.M(12.0f), pm.M(6.0f), getMeasuredWidth() - pm.M(12.0f), getMeasuredHeight() - pm.M(12.0f));
        this.a.addRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), Path.Direction.CW);
    }
}
