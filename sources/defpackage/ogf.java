package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class ogf extends ry {
    private final Path h;
    public final qgf n;

    public ogf(qgf qgfVar, Context context) {
        super(context);
        this.n = qgfVar;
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
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        qgf qgfVar = this.n;
        qgf.a(path, rectF, qgfVar.U, 0.6f, qgfVar.n);
    }
}
