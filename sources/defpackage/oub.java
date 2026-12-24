package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class oub extends lx7 {
    private final Path R;
    public final svb S;

    public oub(svb svbVar, Activity activity, cb3 cb3Var, to0 to0Var) {
        super(activity, cb3Var, to0Var);
        this.S = svbVar;
        this.R = new Path();
    }

    @Override
    public final void a(xo0 xo0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.R.rewind();
        this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.R);
        canvas.translate(0.0f, 0.0f);
        xo0Var.b(canvas, true);
        canvas.restore();
    }
}
