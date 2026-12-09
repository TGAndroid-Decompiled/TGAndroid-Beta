package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
public final class cjb extends mp7 {
    private final Path O;
    public final gkb P;

    public cjb(gkb gkbVar, Activity activity, g83 g83Var, bn0 bn0Var) {
        super(activity, g83Var, bn0Var);
        this.P = gkbVar;
        this.O = new Path();
    }

    @Override
    public final void a(fn0 fn0Var, Canvas canvas, RectF rectF, float f) {
        if (!canvas.isHardwareAccelerated()) {
            return;
        }
        canvas.save();
        this.O.rewind();
        this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.O);
        canvas.translate(0.0f, 0.0f);
        fn0Var.b(canvas, true);
        canvas.restore();
    }
}
