package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.o;
public final class ow extends View {
    public final RectF a;

    public ow(Activity activity) {
        super(activity);
        this.a = new RectF();
        setImportantForAccessibility(2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 3;
        RectF rectF = this.a;
        rectF.set(measuredWidth, cn.M(8.0f), measuredWidth << 1, cn.M(10.0f));
        canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), o.w1);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(18.0f));
    }
}
