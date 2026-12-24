package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class tmb extends dr7 {
    private final Path O;
    public final xnb P;

    public tmb(xnb xnbVar, Activity activity, n83 n83Var, an0 an0Var) {
        super(activity, n83Var, an0Var);
        this.P = xnbVar;
        this.O = new Path();
    }

    @Override
    public final void a(en0 en0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        en0Var.b(canvas, true);
        canvas.restore();
    }
}
