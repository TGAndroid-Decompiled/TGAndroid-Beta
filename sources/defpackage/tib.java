package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class tib extends dq7 {
    private final Path R;
    public final xjb S;

    public tib(xjb xjbVar, Activity activity, x73 x73Var, tn0 tn0Var) {
        super(activity, x73Var, tn0Var);
        this.S = xjbVar;
        this.R = new Path();
    }

    @Override
    public final void a(xn0 xn0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R.rewind();
        this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R);
        canvas.translate(0.0f, 0.0f);
        xn0Var.b(canvas, true);
        canvas.restore();
    }
}
