package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class vnc extends ay {
    private final Path h;
    public final xnc n;

    public vnc(xnc xncVar, Context context) {
        super(context);
        this.n = xncVar;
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
        xnc xncVar = this.n;
        if (xncVar.d) {
            rectF = ul.P;
            rectF.set(0.0f, -xncVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = ul.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + xncVar.N));
        }
        float M = xncVar.N - ul.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
