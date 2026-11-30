package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class meb extends yl7 {
    private final Path O;
    public final qfb P;

    public meb(qfb qfbVar, Activity activity, j63 j63Var, tl0 tl0Var) {
        super(activity, j63Var, tl0Var);
        this.P = qfbVar;
        this.O = new Path();
    }

    @Override
    public final void a(xl0 xl0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        xl0Var.b(canvas, true);
        canvas.restore();
    }
}
