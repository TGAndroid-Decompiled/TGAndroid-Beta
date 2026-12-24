package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class rtc extends gy {
    private final Path h;
    public final ttc n;

    public rtc(ttc ttcVar, Context context) {
        super(context);
        this.n = ttcVar;
        this.h = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        ttc ttcVar = this.n;
        ttc.a(path, rectF, ttcVar.R, 0.6f, ttcVar.n);
    }
}
