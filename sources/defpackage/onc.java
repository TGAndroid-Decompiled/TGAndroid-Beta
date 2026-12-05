package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class onc extends vx {
    private final Path h;
    public final qnc n;

    public onc(qnc qncVar, Context context) {
        super(context);
        this.n = qncVar;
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
        qnc qncVar = this.n;
        if (qncVar.d) {
            rectF = pl.P;
            rectF.set(0.0f, -qncVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = pl.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + qncVar.N));
        }
        float M = qncVar.N - pl.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
