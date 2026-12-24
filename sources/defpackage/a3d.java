package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class a3d extends iz {
    private final Path h;
    public final c3d n;

    public a3d(c3d c3dVar, Context context) {
        super(context);
        this.n = c3dVar;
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
        c3d c3dVar = this.n;
        c3d.a(path, rectF, c3dVar.U, 0.6f, c3dVar.n);
    }
}
