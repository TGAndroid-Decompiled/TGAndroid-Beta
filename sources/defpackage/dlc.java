package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class dlc extends hx {
    private final Path h;
    public final flc n;

    public dlc(flc flcVar, Context context) {
        super(context);
        this.n = flcVar;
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
        flc flcVar = this.n;
        if (flcVar.d) {
            rectF = gl.P;
            rectF.set(0.0f, -flcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = gl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + flcVar.N));
        }
        float M = flcVar.N - gl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
