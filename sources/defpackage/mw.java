package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.o;
public final class mw extends View {
    public final RectF a;

    public mw(Activity activity) {
        super(activity);
        this.a = new RectF();
        setImportantForAccessibility(2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 3;
        RectF rectF = this.a;
        rectF.set(measuredWidth, an.M(8.0f), measuredWidth << 1, an.M(10.0f));
        canvas.drawRoundRect(rectF, an.M(1.0f), an.M(1.0f), o.w1);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(18.0f));
    }
}
