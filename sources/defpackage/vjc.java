package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class vjc extends ix {
    private final Path h;
    public final xjc n;

    public vjc(xjc xjcVar, Context context) {
        super(context);
        this.n = xjcVar;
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
        xjc xjcVar = this.n;
        if (xjcVar.d) {
            rectF = hl.P;
            rectF.set(0.0f, -xjcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = hl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + xjcVar.N));
        }
        float M = xjcVar.N - hl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
