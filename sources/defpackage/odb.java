package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class odb extends rl7 {
    private final Path O;
    public final seb P;

    public odb(seb sebVar, Activity activity, f73 f73Var, tm0 tm0Var) {
        super(activity, f73Var, tm0Var);
        this.P = sebVar;
        this.O = new Path();
    }

    @Override
    public final void a(xm0 xm0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        xm0Var.b(canvas, true);
        canvas.restore();
    }
}
