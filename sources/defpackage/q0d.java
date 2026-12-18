package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class q0d extends iy {
    private final Path h;
    public final s0d n;

    public q0d(s0d s0dVar, Context context) {
        super(context);
        this.n = s0dVar;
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
        s0d s0dVar = this.n;
        if (s0dVar.d) {
            rectF = cm.P;
            rectF.set(0.0f, -s0dVar.Q, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = cm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + s0dVar.Q));
        }
        float M = s0dVar.Q - cm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
