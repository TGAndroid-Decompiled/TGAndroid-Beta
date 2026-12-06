package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class gib extends fo7 {
    private final Path O;
    public final kjb P;

    public gib(kjb kjbVar, Activity activity, b83 b83Var, wm0 wm0Var) {
        super(activity, b83Var, wm0Var);
        this.P = kjbVar;
        this.O = new Path();
    }

    @Override
    public final void a(an0 an0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        an0Var.b(canvas, true);
        canvas.restore();
    }
}
