package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class foc extends fy {
    private final Path h;
    public final hoc n;

    public foc(hoc hocVar, Context context) {
        super(context);
        this.n = hocVar;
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
        hoc hocVar = this.n;
        if (hocVar.d) {
            rectF = am.P;
            rectF.set(0.0f, -hocVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = am.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + hocVar.N));
        }
        float M = hocVar.N - am.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
