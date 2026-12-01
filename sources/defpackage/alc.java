package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class alc extends hx {
    private final Path h;
    public final clc n;

    public alc(clc clcVar, Context context) {
        super(context);
        this.n = clcVar;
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
        clc clcVar = this.n;
        if (clcVar.d) {
            rectF = gl.P;
            rectF.set(0.0f, -clcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = gl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + clcVar.N));
        }
        float M = clcVar.N - gl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
