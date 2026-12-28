package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class scf extends ry {
    private final Path h;
    public final ucf n;

    public scf(ucf ucfVar, Context context) {
        super(context);
        this.n = ucfVar;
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
        ucf ucfVar = this.n;
        ucf.a(path, rectF, ucfVar.U, 0.6f, ucfVar.n);
    }
}
