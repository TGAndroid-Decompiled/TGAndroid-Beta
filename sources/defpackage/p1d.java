package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class p1d extends iz {
    private final Path h;
    public final r1d n;

    public p1d(r1d r1dVar, Context context) {
        super(context);
        this.n = r1dVar;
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
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        r1d r1dVar = this.n;
        r1d.a(path, rectF, r1dVar.U, 0.6f, r1dVar.n);
    }
}
