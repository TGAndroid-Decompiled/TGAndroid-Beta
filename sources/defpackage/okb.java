package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class okb extends ir7 {
    private final Path R;
    public final rlb S;

    public okb(rlb rlbVar, Activity activity, y73 y73Var, tn0 tn0Var) {
        super(activity, y73Var, tn0Var);
        this.S = rlbVar;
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
