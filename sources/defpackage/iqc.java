package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class iqc extends gy {
    private final Path h;
    public final kqc n;

    public iqc(kqc kqcVar, Context context) {
        super(context);
        this.n = kqcVar;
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
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        kqc kqcVar = this.n;
        if (kqcVar.d) {
            rectF = bm.P;
            rectF.set(0.0f, -kqcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + kqcVar.N));
        }
        float M = kqcVar.N - bm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
